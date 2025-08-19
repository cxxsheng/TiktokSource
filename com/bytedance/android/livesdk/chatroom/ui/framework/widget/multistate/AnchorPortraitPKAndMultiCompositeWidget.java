package com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate;

import X.C1543505uI;
import X.C1567405y9;
import X.C1593530rSe;
import X.C1621630sBy;
import X.C1808606vx;
import X.C289910BHu;
import X.C672110QHu;
import X.InterfaceC1554905w8;
import X.InterfaceC1558805wl;
import X.InterfaceC1702406ep;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.setting.LIVE_INTERACT_AUDIO_CAPTURE_BACKGROUND_ANCHOR;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.event.VideoTalkRoomEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.notification.AudioLiveNotificationManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.focus.IFocusContext;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AnchorPortraitPKAndMultiCompositeWidget extends PKAndMultiCompositeWidget {
    public boolean g;
    public int h;

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final boolean th() {
        return DigHoleScreenUtil.LIZIZ(getContext(), true, true);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        PropertyOwner loadState;
        Disposable disposableLIZIZ;
        super.onCreate();
        InterfaceC1554905w8 interfaceC1554905w8 = this.c;
        if (interfaceC1554905w8 != null && (loadState = interfaceC1554905w8.getLoadState()) != null && (disposableLIZIZ = IComponentAbilityKt.LIZIZ(loadState, new ALambdaS834S0100000_3(this, ReportExperiment.MASK_REPORT))) != null) {
            RxUtilKt.LIZIZ(disposableLIZIZ, this.f);
        }
    }

    public final void Fh() {
        if (Lg() && Kg() != null && isAudioLiveMode() && this.e) {
            this.dataCenter.lambda$put$1("data_is_score_open_targety", Float.valueOf(this.d));
            C1543505uI.LIZ(this.dataCenter, "AudioKtv");
        }
    }

    public final int Hh() {
        int i;
        if (Kg() == null) {
            return this.h;
        }
        int iJv0 = jv0();
        if (((Boolean) this.dataCenter.get("data_is_score_open", (String) Boolean.FALSE)).booleanValue()) {
            i = R.dimen.__res_0x7f070c51;
        } else {
            i = R.dimen.__res_0x7f070c50;
        }
        int iLJIIIIZZ = ((int) this.d) + C1621630sBy.LJIIIIZZ(i);
        int iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(C1808606vx.LIZ(Boolean.TRUE));
        int i2 = this.h;
        if (iJv0 < iLJIIIIZZ + i2 + iLJIIIIZZ2) {
            return Math.max((iJv0 - iLJIIIIZZ) - iLJIIIIZZ2, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070db0));
        }
        return i2;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void Ch(RevPkState pkState) {
        IPerformanceManager iPerformanceManager;
        Intrinsics.checkNotNullParameter(pkState, "pkState");
        if (pkState == RevPkState.PK && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
            iPerformanceManager.monitorPerformance("live_pk");
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void uh(boolean z) {
        Float fValueOf;
        if (z == this.g) {
            return;
        }
        if (!z) {
            Fh();
        } else {
            DataCenter dataCenter = this.dataCenter;
            Boolean bool = Boolean.FALSE;
            dataCenter.lambda$put$1("data_is_ktv_move", bool);
            float f = this.d;
            View viewKg = Kg();
            if (viewKg != null) {
                fValueOf = Float.valueOf(viewKg.getY());
            } else {
                fValueOf = null;
            }
            Intrinsics.areEqual(f, fValueOf);
            if (!((Boolean) this.dataCenter.get("data_is_ktv_move", (String) bool)).booleanValue()) {
                Fh();
            }
        }
        this.g = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void vh(boolean z) {
        if (!((Boolean) this.dataCenter.get("data_is_ktv_move", (String) Boolean.FALSE)).booleanValue()) {
            Fh();
        }
        if (this.e && z && Hh() != this.h) {
            this.d = C1621630sBy.LIZJ(186.0f);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void zh(C672110QHu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.zh(event);
        if (Kg() != null && event.LJ == 1) {
            this.d = (event.LJFF - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c50)) - C1621630sBy.LIZJ(8.0f);
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null) {
                iKtvService.ktvContainerPositionUpdate(Float.valueOf(this.d), null);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void Ig(boolean z) {
        int iLIZJ;
        if (Lg() && Kg() != null && isAudioLiveMode()) {
            if (z) {
                if (th()) {
                    iLIZJ = C1621630sBy.LIZJ(423.0f);
                } else {
                    iLIZJ = (C1621630sBy.LIZJ(122.0f) + (C1621630sBy.LJIL() / 2)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c50);
                }
                this.d = iLIZJ;
            }
            this.dataCenter.lambda$put$1("data_is_ktv_move", Boolean.FALSE);
            if (this.g) {
                Fh();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void wh(int i) {
        String strChangeMode2String;
        RoomContext roomContext;
        InterfaceC1702406ep<IFocusContext> interfaceC1702406epGo1;
        IFocusContext value;
        boolean z;
        MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
        if ((middlewareRoomContext instanceof RoomContext) && (roomContext = (RoomContext) middlewareRoomContext) != null && (interfaceC1702406epGo1 = roomContext.go1()) != null && (value = interfaceC1702406epGo1.getValue()) != null) {
            if (i <= 2) {
                z = true;
            } else {
                z = false;
            }
            value.setEnable(z);
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            strChangeMode2String = iInteractService.changeMode2String(i);
        } else {
            strChangeMode2String = "";
        }
        PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_LAST_START_LIVE_SCENE;
        if (!StringUtils.equal(strChangeMode2String, pluginProperty.LIZ())) {
            C289910BHu.LJ(pluginProperty, strChangeMode2String);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void Eh(VideoTalkRoomEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        View viewKg = Kg();
        if (viewKg == null) {
            return;
        }
        int i = event.what;
        if (i != 0 && i != 3) {
            if (i == 1) {
                if (viewKg.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                    ViewGroup.LayoutParams layoutParams = viewKg.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                    layoutParams2.rightMargin = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewKg, layoutParams2);
                    return;
                }
                return;
            }
            if (i != 6) {
                return;
            }
            if (viewKg.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                ViewGroup.LayoutParams layoutParams3 = viewKg.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                layoutParams4.rightMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewKg, layoutParams4);
            }
            this.d = jv0() - event.ktvBottomMargin;
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService == null) {
                return;
            }
            iKtvService.ktvContainerPositionUpdate(Float.valueOf(this.d), 0);
            return;
        }
        int i2 = event.ktvBottomMargin;
        int i3 = event.ktvRightMargin;
        int i4 = event.LIZ;
        if (viewKg.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            ViewGroup.LayoutParams layoutParams5 = viewKg.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
            layoutParams6.rightMargin = C1621630sBy.LIZJ(i3);
            layoutParams6.leftMargin = C1621630sBy.LIZJ(i4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewKg, layoutParams6);
        }
        this.d = jv0() - C1621630sBy.LIZJ(i2);
        IKtvService iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService2 == null) {
            return;
        }
        iKtvService2.ktvContainerPositionUpdate(Float.valueOf(this.d), Integer.valueOf(i3));
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void onPkStateChanged(LinkCrossRoomEvent event) {
        C1593530rSe c1593530rSeUa1;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Qj0()) {
            return;
        }
        super.onPkStateChanged(event);
        InterfaceC1558805wl interfaceC1558805wl = this.b;
        if (interfaceC1558805wl != null) {
            c1593530rSeUa1 = interfaceC1558805wl.ua1();
        } else {
            c1593530rSeUa1 = null;
        }
        if (Kg() != null && c1593530rSeUa1 != null) {
            int i = event.LIZ;
            if (i == 0) {
                this.e = true;
                this.h = c1593530rSeUa1.hl1().getValue().intValue();
                if (!th()) {
                    this.d = C1621630sBy.LIZJ(186.0f);
                } else if (event.LIZIZ instanceof Integer) {
                    int iLIZJ = C1621630sBy.LIZJ(10.0f) + (-C1621630sBy.LIZJ(4.0f));
                    Intrinsics.checkNotNull(event.LIZIZ, "null cannot be cast to non-null type kotlin.Int");
                    this.d = ((Integer) r1).intValue() - iLIZJ;
                }
                if (Hh() != this.h) {
                    this.d = C1621630sBy.LIZJ(186.0f);
                }
                IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                if (iKtvService != null) {
                    iKtvService.ktvContainerPositionUpdate(Float.valueOf(this.d), null);
                    return;
                }
                return;
            }
            if (i != 1) {
                return;
            }
            this.e = false;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void Dh(boolean z, boolean z2) {
        if (LIVE_INTERACT_AUDIO_CAPTURE_BACKGROUND_ANCHOR.INSTANCE.getValue().booleanValue()) {
            if (z2) {
                if (z) {
                    Lazy<AudioLiveNotificationManager> lazy = AudioLiveNotificationManager.LJFF;
                    C1567405y9.LIZ().LJII();
                    return;
                } else {
                    Lazy<AudioLiveNotificationManager> lazy2 = AudioLiveNotificationManager.LJFF;
                    C1567405y9.LIZ().getClass();
                    AudioLiveNotificationManager.LIZIZ();
                    return;
                }
            }
            if (z) {
                Lazy<AudioLiveNotificationManager> lazy3 = AudioLiveNotificationManager.LJFF;
                C1567405y9.LIZ().LJI();
            } else {
                Lazy<AudioLiveNotificationManager> lazy4 = AudioLiveNotificationManager.LJFF;
                C1567405y9.LIZ().LIZ();
            }
        }
    }
}
