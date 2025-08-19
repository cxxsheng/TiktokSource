package com.bytedance.android.livesdk.chatroom.progressbar.widget;

import X.AnonymousClass0701;
import X.C06XK;
import X.C06YQ;
import X.C06ZA;
import X.C07JV;
import X.C07NN;
import X.C1718006hL;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC1668106Yi;
import X.InterfaceC1733006jl;
import Y.AConsumerS91S0100000_3;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.chatroom.widget.PlayerControlWidget;
import com.bytedance.android.livesdk.event.ConfigurationChangedEvent;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSPlayerControlWidget extends PlayerControlWidget implements InterfaceC1668106Yi {
    @Override // com.bytedance.android.livesdk.chatroom.widget.PlayerControlWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.PlayerControlWidget
    public final C06ZA Kg() {
        return new C06ZA() { // from class: X.06aQ
            @Override // X.C06ZA
            public final IProgressCastService LJFF() {
                return new C1715106gs();
            }

            @Override // X.C06ZA
            public final ILivePlayerClient getLivePlayerClient() {
                return AnonymousClass0701.LJIILL().currentClient();
            }

            @Override // X.C06ZA
            public final String LIZ(DataCenter dataCenter) {
                return C07NN.LIZLLL(dataCenter).LIZJ().LIZ(dataCenter);
            }

            @Override // X.C06ZA
            public final boolean LIZLLL(DataCenter dataCenter) {
                return C07NN.LIZLLL(dataCenter).LIZJ().LIZLLL(dataCenter);
            }

            @Override // X.C06ZA
            public final boolean LJII(DataCenter dataCenter) {
                if (!C07NN.LIZLLL(dataCenter).hg(PaidInteractEntry.CONTROL_ENTRY_PLAYPAUSE)) {
                    return true;
                }
                return false;
            }

            @Override // X.C06ZA
            public final boolean LJIIIIZZ(DataCenter dataCenter) {
                return C07NN.LIZLLL(dataCenter).Hg(PaidSceneEnum.ALL);
            }

            @Override // X.C06ZA
            public final NextLiveData<Boolean> LJ(DataCenter dataCenter) {
                Object objProvideService = VSScopeUtil.INSTANCE.provideService(InterfaceC1675206aR.class);
                Intrinsics.checkNotNull(objProvideService);
                return ((InterfaceC1675206aR) objProvideService).LIZ(dataCenter);
            }

            @Override // X.C06ZA
            public final NextLiveData<Boolean> LJI(DataCenter dataCenter) {
                Object objProvideService = VSScopeUtil.INSTANCE.provideService(InterfaceC1675206aR.class);
                Intrinsics.checkNotNull(objProvideService);
                return ((InterfaceC1675206aR) objProvideService).LIZJ(dataCenter);
            }

            @Override // X.C06ZA
            public final void LJIIIZ(DataCenter dataCenter) {
                C06XK c06xkProvideVSPlayerViewControlService;
                IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(dataCenter)) != null) {
                    c06xkProvideVSPlayerViewControlService.resetHideTask();
                }
            }

            @Override // X.C06ZA
            public final void LIZIZ(ILivePlayerClient iLivePlayerClient, String str, NextLiveData<Boolean> nextLiveData, Map<String, String> map, DataCenter dataCenter) {
                C07NN.LIZLLL(dataCenter).LIZJ().LIZIZ(iLivePlayerClient, str, nextLiveData, map, dataCenter);
            }
        };
    }

    public final void xh() {
        IRoom iRoomLJ;
        C06XK c06xkProvideVSPlayerViewControlService;
        boolean z = false;
        if (C07NN.LIZLLL(this.dataCenter).ug() && (c06xkProvideVSPlayerViewControlService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06xkProvideVSPlayerViewControlService.LIZJ(PlayerViewControl.KEY.LivePlayControl, false);
        }
        LottieAnimationView lottieAnimationView = null;
        if (isScreenLandscape()) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                IRoom iRoom = DataCenterExtensionsKt.LIZ;
                Boolean bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
                if (bool != null && bool.booleanValue()) {
                    z = true;
                }
            }
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter2);
            } else {
                iRoomLJ = null;
            }
            if (LandscapePublicScreenUtils.isSpiltMode(z, iRoomLJ)) {
                LottieAnimationView lottieAnimationView2 = this.b;
                if (lottieAnimationView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivLandscapeBlock");
                    lottieAnimationView2 = null;
                }
                UtilityKotlinExtentionsKt.LJIL(lottieAnimationView2);
                InterfaceC1733006jl interfaceC1733006jlLIZ = AnonymousClass0701.LIZ();
                LottieAnimationView lottieAnimationView3 = this.b;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView = lottieAnimationView3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("ivLandscapeBlock");
                }
                interfaceC1733006jlLIZ.LIZLLL(lottieAnimationView);
                return;
            }
        }
        LottieAnimationView lottieAnimationView4 = this.b;
        if (lottieAnimationView4 != null) {
            lottieAnimationView = lottieAnimationView4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("ivLandscapeBlock");
        }
        UtilityKotlinExtentionsKt.LJIJI(lottieAnimationView);
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || !DataCenterExtensionsKt.LIZJ(dataCenter) || !C07NN.LIZLLL(this.dataCenter).ug()) {
            return true;
        }
        C06XK c06xkProvideVSPlayerViewControlService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerViewControlService(this.dataCenter);
        if (c06xkProvideVSPlayerViewControlService != null) {
            boolValueOf = Boolean.valueOf(c06xkProvideVSPlayerViewControlService.getVisibilityStatus());
        } else {
            boolValueOf = null;
        }
        return !Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
    }

    public final void wh(PadOrientation padOrientation) {
        PadOrientation padOrientation2;
        C06XK c06xkProvideVSPlayerViewControlService;
        PlayerViewControl.Type type;
        ViewGroup viewGroup;
        C07JV c07jvLJIJI;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIL;
        if (this.containerView == null) {
            return;
        }
        if (OrientationUtils.LJIIL()) {
            padOrientation2 = PadOrientation.LANDSCAPE;
        } else {
            padOrientation2 = PadOrientation.PORTRAIT;
        }
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null) {
            c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter);
        } else {
            c06xkProvideVSPlayerViewControlService = null;
        }
        PlayerViewControl.KEY key = PlayerViewControl.KEY.LivePlayControl;
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        if (padOrientation2 == PadOrientation.LANDSCAPE || ((c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null)) != null && (interfaceC1162204ZtLJJIL = c07jvLJIJI.LJJIL()) != null && interfaceC1162204ZtLJJIL.getValue().booleanValue())) {
            type = PlayerViewControl.Type.ALPHA;
        } else {
            type = PlayerViewControl.Type.BOTTOM;
        }
        C06YQ c06yq = new C06YQ(0.0f, containerView, this, key, PlayerViewControl.Style.HIDE, type, true, false, false);
        if (c06xkProvideVSPlayerViewControlService != null) {
            c06xkProvideVSPlayerViewControlService.LJ(key);
            c06xkProvideVSPlayerViewControlService.LIZIZ(c06yq);
        }
        if (padOrientation2 == PadOrientation.PORTRAIT && (viewGroup = this.containerView) != null) {
            UtilityKotlinExtentionsKt.LJIL(viewGroup);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.PlayerControlWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4ALJJJJZ;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        Disposable disposableLIZ;
        C06XK c06xkProvideVSPlayerViewControlService;
        super.onLoad(objArr);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && DataCenterExtensionsKt.LIZJ(dataCenter)) {
            if (!isScreenPortrait() && !PadConfigUtils.LIZJ()) {
                if (this.containerView != null) {
                    IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                    if (iVSPlayerService != null) {
                        c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter);
                    } else {
                        c06xkProvideVSPlayerViewControlService = null;
                    }
                    PlayerViewControl.KEY key = PlayerViewControl.KEY.LivePlayControl;
                    ViewGroup containerView = this.containerView;
                    Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
                    C06YQ c06yq = new C06YQ(0.0f, containerView, this, key, PlayerViewControl.Style.HIDE, PlayerViewControl.Type.BOTTOM, true, false, false);
                    if (c06xkProvideVSPlayerViewControlService != null) {
                        c06xkProvideVSPlayerViewControlService.LJ(key);
                        c06xkProvideVSPlayerViewControlService.LIZIZ(c06yq);
                    }
                }
                IVSPlayerService iVSPlayerService2 = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                if (iVSPlayerService2 != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService2.provideVSProgressService(this.dataCenter)) != null) {
                    DataCenter dataCenter2 = this.dataCenter;
                    Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                    C1718006hL c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter2);
                    if (c1718006hLProvideContext != null && (interfaceC1162204ZtQl1 = c1718006hLProvideContext.ql1()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(interfaceC1162204ZtQl1, new ALambdaS887S0100000_3(this, 247))) != null) {
                        RxUtilKt.LIZIZ(disposableLIZ, this.i);
                    }
                }
            }
            if (PadConfigUtils.LIZJ()) {
                wh(null);
                RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(ConfigurationChangedEvent.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 248), 139)), this.i);
            }
            xh();
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null);
            if (c07jvLJIJI != null && (interfaceC1616790s4ALJJJJZ = c07jvLJIJI.LJJJJZ()) != null && (publishSubjectOnEvent = interfaceC1616790s4ALJJJJZ.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 249), 139))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.i);
            }
        }
    }
}
