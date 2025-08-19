package com.bytedance.android.live.platformplayer.playback;

import X.AbstractC1419370mvk;
import X.C06YA;
import X.C06YO;
import X.C1621630sBy;
import X.C1718006hL;
import X.C1756906nc;
import X.C1827406yz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1608306Bi;
import X.InterfaceC1716006h1;
import X.InterfaceC1716106h2;
import X.InterfaceC1831906zi;
import X.InterfaceC945780abt;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.room.api.IVisibilityControlBrickService;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.live.room.api.visibilitycontrol.LiveVisibilityControl;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService;
import com.bytedance.android.livesdk.chatroom.progressbar.ui.PlayerSeekBar;
import com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget;
import com.bytedance.android.livesdk.config.LIVE_REAL_TIME_PLAYBACK_SEEK_MIN_LIMIT;
import com.bytedance.android.livesdk.config.RealTimePlaybackConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.RoomExtra;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

@LiveVisibilityControl(key = LiveVisibilityControl.KEY.LiveProgressBar, needDynamicControl = true, type = LiveVisibilityControl.Type.BOTTOM)
/* loaded from: classes34.dex */
public final class LiveProgressBarWidget extends PlayerProgressBarWidget implements C06YO {
    public final long C = 5;
    public final Lazy D = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(43));
    public final LiveProgressBarWidget$seekMethodFactory$1 E = new AbstractC1419370mvk() { // from class: com.bytedance.android.live.platformplayer.playback.LiveProgressBarWidget$seekMethodFactory$1
        @Override // X.AbstractC1419370mvk
        public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            final BaseStatefulMethod baseStatefulMethod = (BaseStatefulMethod) LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS834S0100000_3(this.LIZ, 48)).getValue();
            if (baseStatefulMethod != null) {
                if (this.LIZ.context != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("vsSeekHighLight", new BaseStatefulMethod.Provider() { // from class: X.06gj
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod<?, ?> provideMethod() {
                            return baseStatefulMethod;
                        }
                    }));
                }
                ALogger.e("VSProgressBarWidget", "provideStatelessMethods: null context");
                return MapsKt__MapsKt.emptyMap();
            }
            return MapsKt__MapsKt.emptyMap();
        }
    };

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final boolean Jg() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Jh() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Kh() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final InterfaceC1716006h1 Lg(ConstraintLayout constraintLayout, View vsSeekToNow, PlayerSeekBar vsProgressSeekBar, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(vsSeekToNow, "vsSeekToNow");
        Intrinsics.checkNotNullParameter(vsProgressSeekBar, "vsProgressSeekBar");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Mh() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final boolean Qh() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final boolean Uh() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f38;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Fh() {
        Ch(null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        this.z = true;
        super.onResume();
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final IProgressCastService Kg() {
        return (IProgressCastService) ServiceManager.getService(IProgressCastService.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final String vh() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a5c5);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Sh() {
        LiveProgressBarWidget$seekMethodFactory$1 liveProgressBarWidget$seekMethodFactory$1 = this.E;
        if (liveProgressBarWidget$seekMethodFactory$1 != null) {
            Disposable disposableSubscribe = ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).registerExternalMethodFactory(liveProgressBarWidget$seekMethodFactory$1).subscribe();
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            bind(disposableSubscribe);
            ALogger.i("VSProgressBarWidget", "seekMethodFactory register");
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Vh() {
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService;
        C06YA c06yaProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        IVisibilityControlBrickService iVisibilityControlBrickService = (IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class);
        if (iVisibilityControlBrickService != null && (iVisibilityControlServiceProvideVisibilityControlService = iVisibilityControlBrickService.provideVisibilityControlService(this.dataCenter)) != null && (c06yaProvideContext = iVisibilityControlServiceProvideVisibilityControlService.provideContext()) != null && (interfaceC1162204ZtCl1 = c06yaProvideContext.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) {
            UIToastUtil.showTextToast$default(UIToastUtil.LIZ, this.context, vh(), 0, true, false, 20, (Object) null);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Wh() {
        Observable<Long> observableObserveOn;
        Disposable disposable = this.a;
        Disposable disposableSubscribe = null;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        Observable<Long> observableTimer = Observable.timer(this.C, TimeUnit.SECONDS);
        if (observableTimer != null && (observableObserveOn = observableTimer.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 97), 45));
        }
        this.a = disposableSubscribe;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final long th() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        RoomExtra roomExtraExtra;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null && (roomExtraExtra = value.extra()) != null) {
            return roomExtraExtra.getRealTimePlaybackShiftStart() * 1000;
        }
        Object value2 = this.D.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        return ((Number) value2).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Oh(C1827406yz c1827406yz) {
        super.Oh(c1827406yz);
        zh().setAlpha(1.0f);
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        ALogger.d("LiveProgressBarTetris", "LiveProgressBarWidget load !!!!!!");
        super.onLoad(objArr);
        this.z = true;
    }

    @Override // X.C06YO
    public final boolean g4(LiveVisibilityControl.KEY key) {
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService;
        C06YA c06yaProvideContext;
        Intrinsics.checkNotNullParameter(key, "key");
        IVisibilityControlBrickService iVisibilityControlBrickService = (IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class);
        if (iVisibilityControlBrickService != null && (iVisibilityControlServiceProvideVisibilityControlService = iVisibilityControlBrickService.provideVisibilityControlService(this.dataCenter)) != null && (c06yaProvideContext = iVisibilityControlServiceProvideVisibilityControlService.provideContext()) != null) {
            return c06yaProvideContext.al1();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.06gq] */
    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final InterfaceC1716106h2 uh(final C1718006hL c1718006hL, final DataCenter dataCenter, long j, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(owner, "owner");
        ?? r6 = new InterfaceC1831906zi() { // from class: X.06gq
            @Override // X.InterfaceC1831906zi
            public final IQuality LIZIZ() {
                List<IQuality> realTimePlaybackQualities;
                RoomExtra roomExtraExtra = DataCenterMiddlewareExKt.middlewareRoom(dataCenter).extra();
                if (roomExtraExtra != null && (realTimePlaybackQualities = roomExtraExtra.getRealTimePlaybackQualities()) != null) {
                    return (IQuality) CollectionsKt___CollectionsKt.getOrNull(realTimePlaybackQualities, 0);
                }
                return null;
            }

            @Override // X.InterfaceC1831906zi
            public final boolean LIZ() {
                C1718006hL c1718006hL2;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
                if (!new SSettingKey<RealTimePlaybackConfig>() { // from class: X.06gr
                    {
                        new RealTimePlaybackConfig();
                        new RealTimePlaybackConfig();
                    }
                }.getValue().getEnableForceSeekResolution() || (c1718006hL2 = c1718006hL) == null || (interfaceC1162204ZtZk1 = c1718006hL2.Zk1()) == null || interfaceC1162204ZtZk1.getValue().booleanValue()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1831906zi
            public final long LIZJ() {
                RoomExtra roomExtraExtra = DataCenterMiddlewareExKt.middlewareRoom(dataCenter).extra();
                if (roomExtraExtra != null) {
                    return roomExtraExtra.getRealTimePlaybackShift();
                }
                Long value = LIVE_REAL_TIME_PLAYBACK_SEEK_MIN_LIMIT.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value.longValue();
            }
        };
        InterfaceC1608306Bi interfaceC1608306BiLJIILL = C1756906nc.LJIILL();
        if (interfaceC1608306BiLJIILL != 0) {
            return interfaceC1608306BiLJIILL.LJIIJ(c1718006hL, j, dataCenter, owner, r6);
        }
        return null;
    }
}
