package com.bytedance.android.format.live.rips.forground.subtitle;

import X.C1681040tjn;
import X.C1E0H;
import X.C1E0T;
import X.C2277201Dxz;
import X.C2277441DyN;
import X.C2277931DzA;
import X.C2278251Dzg;
import X.C2278461E0b;
import X.InterfaceC1162204Zt;
import X.InterfaceC1662260tFV;
import X.InterfaceC2278471E0c;
import Y.AConsumerS136S0100000_49;
import com.bytedance.android.format.live.rips.api.IFormatLiveSubtitleApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveVideoApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.live.rips.video.FormatLiveVideoLogic;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS223S1100000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes46.dex */
public final class FormatLiveSubtitleLogic extends BasicRipsLogic<C1E0T> implements IFormatLiveSubtitleApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2278461E0b Companion;
    public CompositeDisposable cd;
    public C2278251Dzg formatLiveSubtitleManager;
    public final Lazy formatRoomContext$delegate;
    public final ReadOnlyProperty formatVideoApi$delegate;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public boolean subtitleEnable;
    public FormatLiveSubtitleLogic$subtitleManagerListener$1 subtitleManagerListener;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onPause() {
        super.onPause();
        pause();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        resume();
    }

    private final C2277931DzA getFormatRoomContext() {
        return (C2277931DzA) this.formatRoomContext$delegate.getValue();
    }

    public final IFormatLiveVideoApi getFormatVideoApi() {
        return (IFormatLiveVideoApi) this.formatVideoApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveSubtitleApi
    public void resume() {
        C2278251Dzg c2278251Dzg = this.formatLiveSubtitleManager;
        if (c2278251Dzg != null && !c2278251Dzg.LIZJ) {
            c2278251Dzg.LIZJ = true;
            c2278251Dzg.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        CompositeDisposable compositeDisposable = this.cd;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.cd = null;
        C2278251Dzg c2278251Dzg = this.formatLiveSubtitleManager;
        if (c2278251Dzg != null) {
            c2278251Dzg.LIZJ(this.subtitleManagerListener);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveSubtitleApi
    public void pause() {
        C2278251Dzg c2278251Dzg = this.formatLiveSubtitleManager;
        if (c2278251Dzg != null && c2278251Dzg.LIZJ) {
            c2278251Dzg.LIZJ = false;
            PthreadTimer pthreadTimer = c2278251Dzg.LJ;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            c2278251Dzg.LJ = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1E0b] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveSubtitleLogic.class, "formatVideoApi", "getFormatVideoApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveVideoApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveSubtitleLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.1E0b
        };
    }

    private final void createLiveSubtitleManager() {
        String currentPlayerKey;
        C2278251Dzg c2278251Dzg;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        IFormatLiveVideoApi formatVideoApi = getFormatVideoApi();
        if (formatVideoApi == null || (currentPlayerKey = formatVideoApi.getCurrentPlayerKey()) == null) {
            currentPlayerKey = "";
        }
        boolean z = false;
        if (currentPlayerKey.length() == 0) {
            return;
        }
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1162204ZtAl1 = formatRoomContext.Al1()) != null && interfaceC1162204ZtAl1.getValue().intValue() == FormatLiveRoom.PlayType.V1.getType()) {
            z = true;
        }
        C2278251Dzg c2278251DzgLIZ = C1E0H.LIZ(currentPlayerKey);
        this.formatLiveSubtitleManager = c2278251DzgLIZ;
        if (c2278251DzgLIZ != null) {
            c2278251DzgLIZ.LJ(z);
        }
        C2278251Dzg c2278251Dzg2 = this.formatLiveSubtitleManager;
        if (c2278251Dzg2 != null && !c2278251Dzg2.LIZIZ) {
            c2278251Dzg2.LIZIZ = true;
        }
        FormatLiveVideoLogic.Companion.getClass();
        InterfaceC1662260tFV interfaceC1662260tFVLIZIZ = C1681040tjn.LIZIZ(currentPlayerKey);
        if (interfaceC1662260tFVLIZIZ != null && (c2278251Dzg = this.formatLiveSubtitleManager) != null) {
            c2278251Dzg.LJII = interfaceC1662260tFVLIZIZ;
        }
        C2278251Dzg c2278251Dzg3 = this.formatLiveSubtitleManager;
        if (c2278251Dzg3 != null && !c2278251Dzg3.LIZJ) {
            c2278251Dzg3.LIZJ = true;
            c2278251Dzg3.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        boolean zBooleanValue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl12;
        super.onCreate();
        CompositeDisposable compositeDisposable = this.cd;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.cd = new CompositeDisposable();
        createLiveSubtitleManager();
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1162204ZtJl12 = formatRoomContext.Jl1()) != null) {
            zBooleanValue = interfaceC1162204ZtJl12.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.subtitleEnable = zBooleanValue;
        setState(new ALambdaS933S0100000_49(this, 26));
        C2278251Dzg c2278251Dzg = this.formatLiveSubtitleManager;
        if (c2278251Dzg != null) {
            c2278251Dzg.LJ(this.subtitleEnable);
        }
        C2277931DzA formatRoomContext2 = getFormatRoomContext();
        if (formatRoomContext2 != null && (interfaceC1162204ZtJl1 = formatRoomContext2.Jl1()) != null && (observableOnValueChanged = interfaceC1162204ZtJl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 28), 15))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
        }
        C2278251Dzg c2278251Dzg2 = this.formatLiveSubtitleManager;
        if (c2278251Dzg2 != null) {
            FormatLiveSubtitleLogic$subtitleManagerListener$1 listener = this.subtitleManagerListener;
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (!((ArrayList) c2278251Dzg2.LJIIIIZZ).contains(listener)) {
                ((ArrayList) c2278251Dzg2.LJIIIIZZ).add(listener);
            }
        }
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveSubtitleApi
    public void updateSubtitle(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!this.subtitleEnable) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS223S1100000_49(this, content, 3));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.android.format.live.rips.forground.subtitle.FormatLiveSubtitleLogic$subtitleManagerListener$1] */
    public FormatLiveSubtitleLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.formatVideoApi$delegate = getInjectionAware().LJI(this, IFormatLiveVideoApi.class, null);
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.formatRoomContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 39));
        this.subtitleManagerListener = new InterfaceC2278471E0c() { // from class: com.bytedance.android.format.live.rips.forground.subtitle.FormatLiveSubtitleLogic$subtitleManagerListener$1
            @Override // X.InterfaceC2278471E0c
            public final void LIZ(String subtitle) {
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                FormatLiveSubtitleLogic formatLiveSubtitleLogic = this.LIZ;
                if (!formatLiveSubtitleLogic.subtitleEnable) {
                    return;
                }
                IFormatLiveVideoApi formatVideoApi = formatLiveSubtitleLogic.getFormatVideoApi();
                if (formatVideoApi != null && formatVideoApi.isSwitched()) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS223S1100000_49(this.LIZ, subtitle, 2));
            }
        };
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277441DyN event) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        Intrinsics.checkNotNullParameter(event, "event");
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1162204ZtQl1 = formatRoomContext.Ql1()) != null && !interfaceC1162204ZtQl1.getValue().booleanValue()) {
            C2278251Dzg c2278251Dzg = this.formatLiveSubtitleManager;
            if (c2278251Dzg != null) {
                c2278251Dzg.LIZIZ();
            }
            C2278251Dzg c2278251Dzg2 = this.formatLiveSubtitleManager;
            if (c2278251Dzg2 != null) {
                c2278251Dzg2.LIZJ(this.subtitleManagerListener);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277201Dxz event) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        Intrinsics.checkNotNullParameter(event, "event");
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1162204ZtQl1 = formatRoomContext.Ql1()) != null && !interfaceC1162204ZtQl1.getValue().booleanValue()) {
            createLiveSubtitleManager();
            C2278251Dzg c2278251Dzg = this.formatLiveSubtitleManager;
            if (c2278251Dzg != null) {
                TransmitHandler transmitHandler = FormatUtil.LIZ;
                c2278251Dzg.LIZLLL(FormatUtil.LJIIJ(event.LIZ.getPlayTimeLine()));
            }
        }
    }
}
