package com.bytedance.android.live.broadcast.preview.v2.component.comp.noview;

import X.C1441520nVT;
import X.C1448550ngo;
import X.C1448560ngp;
import X.C1772406q7;
import X.C302980BnR;
import X.InterfaceC1162204Zt;
import X.InterfaceC1445080nbD;
import X.InterfaceC1447630nfK;
import Y.AConsumerS117S0100000_30;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.api.model.PreCreateInfoResponse;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.room.service.ExternalFunctionInjectorService;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.room.state.UserState;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class InjectorControlCallWidget extends AbsPreviewWidget {
    public volatile boolean q;
    public boolean r;
    public final String p = "InjectorControlCallWidget";
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 197));

    /* renamed from: t, reason: collision with root package name */
    public final C1448560ngp f5628t = new C1448560ngp();
    public final Lazy u = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 196));

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        super.onStart();
        zh(AFLambdaS388S0000000_30.get$arr$(59));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
        zh(AFLambdaS388S0000000_30.get$arr$(60));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        zh(AFLambdaS388S0000000_30.get$arr$(57));
        this.f5628t.removeListener((C1448550ngo) this.s.getValue());
        zh(AFLambdaS388S0000000_30.get$arr$(58));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1;
        Observable<Boolean> observableOnValueChanged;
        Observable<Boolean> observableStartWith;
        Disposable disposableSubscribe;
        super.onCreate();
        this.q = false;
        IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
        if (iHostCommerceServiceLive != null) {
            iHostCommerceServiceLive.callInjection();
        }
        ExternalFunctionInjectorService.Companion.getClass();
        C1772406q7.LIZ("NewStartLiveFragmentTag");
        if (ServiceManager.getService(IHostLiveAd.class) != null) {
            ((IHostLiveAd) ServiceManager.LJIIJ(IHostLiveAd.class)).callInjectMessage();
        }
        if (ServiceManager.getService(IHostLiveLocalLife.class) != null) {
            ((IHostLiveLocalLife) ServiceManager.LJIIJ(IHostLiveLocalLife.class)).callInjectMessage();
        }
        C1772406q7.LIZLLL(true);
        zh(AFLambdaS388S0000000_30.get$arr$(55));
        PreviewDataContext.c.getClass();
        StartLiveEventViewModel startLiveEventViewModel = (StartLiveEventViewModel) C302980BnR.LIZ(StartLiveEventViewModel.class);
        if (startLiveEventViewModel != null && (interfaceC1162204ZtEl1 = startLiveEventViewModel.el1()) != null && (observableOnValueChanged = interfaceC1162204ZtEl1.onValueChanged()) != null && (observableStartWith = observableOnValueChanged.startWith((Observable<Boolean>) startLiveEventViewModel.el1().getValue())) != null && (disposableSubscribe = observableStartWith.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 239), 131))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
    }

    public final void zh(Function1<? super InterfaceC1447630nfK, Unit> function1) {
        IExternalFunctionInjector iExternalFunctionInjector = (IExternalFunctionInjector) ServiceManager.getService(IExternalFunctionInjector.class);
        if (iExternalFunctionInjector != null) {
            function1.invoke(iExternalFunctionInjector.getStartLivePreviewController());
        }
    }

    public final UserState Ah(IUser iUser) {
        LiveMode liveModeValueOf;
        RoomCreateInfo value;
        PreCreateInfoResponse value2;
        StartLiveScene startLiveScene;
        String idString = iUser.getIdString();
        String secUid = iUser.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (!(interfaceC1445080nbD instanceof StartLiveScene) || (startLiveScene = (StartLiveScene) interfaceC1445080nbD) == null || (liveModeValueOf = startLiveScene.LIZLLL()) == null) {
            try {
                String strLIZ = LivePluginProperties.LIVE_START_LIVE_MODE_NAME.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getValue(...)");
                liveModeValueOf = LiveMode.valueOf(strLIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.corepath.uti.pre69", "gloclivmod1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("PreviewBeautyWidget", "LiveMode.valueOf e " + e);
                liveModeValueOf = LiveMode.VIDEO;
            }
        }
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        Bundle bundle = new Bundle();
        bundle.putBoolean("EXTRA_BOOL_ENABLE_SHOW_COMMERCE_SALE", iUser.isEnableShowCommerceSale());
        boolean z = false;
        if (!C1441520nVT.LJIIIIZZ(false, true) ? (value = Jg().kl1().getValue()) == null || value.C != 1 : (value2 = Jg().jl1().getValue()) == null || value2.g != 1) {
            z = true;
        }
        bundle.putBoolean("EXTRA_BOOL_HAS_LAST_ROOM", z);
        AFLambdaS298S0000000_2 aFLambdaS298S0000000_2 = AFLambdaS298S0000000_2.get$arr$(10);
        iUser.getNickName();
        iUser.getAvatarUrl();
        return new UserState(idString, secUid, aFLambdaS298S0000000_2, liveModeValueOf, mapEmptyMap, bundle);
    }
}
