package com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate;

import X.C1543505uI;
import X.C1558305wg;
import X.C1567405y9;
import X.C1621630sBy;
import X.C1808606vx;
import X.C270180Abd;
import X.C670270QAs;
import X.C672110QHu;
import X.InterfaceC1554905w8;
import X.InterfaceC1560705x4;
import X.InterfaceC1572905z2;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.setting.LIVE_INTERACT_AUDIO_CAPTURE_BACKGROUND_GUEST;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.event.VideoTalkRoomEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.config.LIVE_KTV_OLD_CHALLENGE_DELAY_LOAD_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_PLAYER_SMOOTH_ENTER_ROOM;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.notification.AudioLiveNotificationManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AudiencePortraitPKAndMultiCompositeWidget extends PKAndMultiCompositeWidget {
    public boolean g;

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
        return DigHoleScreenUtil.LIZIZ(getContext(), true, false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void Ah() {
        View viewCz0;
        Room room = getRoom();
        if (room != null && room.isLiveTypeAudio() && (viewCz0 = Cz0()) != null) {
            viewCz0.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void xh() {
        View viewCz0;
        Room room = getRoom();
        if (room != null && room.isLiveTypeAudio() && (viewCz0 = Cz0()) != null) {
            viewCz0.setVisibility(0);
        }
    }

    public final boolean Hh() {
        int i;
        C1558305wg c1558305wg = (C1558305wg) this.dataCenter.get("cmd_data_interact_public_screen_height_change", (String) null);
        if (c1558305wg == null || Kg() == null) {
            return false;
        }
        int iJv0 = jv0();
        DataCenter dataCenter = this.dataCenter;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) dataCenter.get("data_is_score_open", (String) bool)).booleanValue()) {
            i = R.dimen.__res_0x7f070c51;
        } else {
            i = R.dimen.__res_0x7f070c50;
        }
        int iLJIIIIZZ = ((int) this.d) + C1621630sBy.LJIIIIZZ(i);
        if (iJv0 >= iLJIIIIZZ + c1558305wg.LIZ + C1621630sBy.LJIIIIZZ(C1808606vx.LIZ(bool))) {
            return false;
        }
        return true;
    }

    public final void Ih() {
        int iLJIIIIZZ;
        View viewKg = Kg();
        if (viewKg == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewKg.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(3, 0);
        layoutParams2.setMargins(0, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewKg, layoutParams2);
        viewKg.setTop(0);
        if (isAudioLiveMode()) {
            iLJIIIIZZ = C1621630sBy.LIZJ(316.0f);
        } else {
            iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c39);
        }
        this.d = iLJIIIIZZ;
        View viewKg2 = Kg();
        if (viewKg2 != null) {
            viewKg2.setY(this.d);
        }
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            iKtvService.ktvContainerPositionUpdate(Float.valueOf(this.d), null);
        }
        viewKg.bringToFront();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1554905w8 interfaceC1554905w8;
        PropertyOwner loadState;
        Disposable disposableLIZIZ;
        InterfaceC1554905w8 interfaceC1554905w82;
        PropertyOwner loadState2;
        Disposable disposableLIZJ;
        super.onCreate();
        Jh(false);
        LIVE_KTV_OLD_CHALLENGE_DELAY_LOAD_ENABLE live_ktv_old_challenge_delay_load_enable = LIVE_KTV_OLD_CHALLENGE_DELAY_LOAD_ENABLE.INSTANCE;
        if (live_ktv_old_challenge_delay_load_enable.getValue().booleanValue() && (interfaceC1554905w82 = this.c) != null && (loadState2 = interfaceC1554905w82.getLoadState()) != null && (disposableLIZJ = IComponentAbilityKt.LIZJ(loadState2, new ALambdaS834S0100000_3(this, 241))) != null) {
            RxUtilKt.LIZIZ(disposableLIZJ, this.f);
        }
        if (!live_ktv_old_challenge_delay_load_enable.getValue().booleanValue() && (interfaceC1554905w8 = this.c) != null && (loadState = interfaceC1554905w8.getLoadState()) != null && (disposableLIZIZ = IComponentAbilityKt.LIZIZ(loadState, new ALambdaS834S0100000_3(this, 242))) != null) {
            RxUtilKt.LIZIZ(disposableLIZIZ, this.f);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void Bh(int i) {
        if (!C270180Abd.LIZ(i, 32)) {
            Jh(true);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void Ch(RevPkState pkState) {
        IPerformanceManager iPerformanceManager;
        Intrinsics.checkNotNullParameter(pkState, "pkState");
        if (pkState == RevPkState.PK && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
            iPerformanceManager.monitorPerformance("live_pk");
        }
    }

    public final void Fh(boolean z) {
        if (Lg() && Kg() != null && isAudioLiveMode() && this.e) {
            if (z) {
                this.dataCenter.lambda$put$1("data_is_score_open_targety", Float.valueOf(this.d));
            }
            C1543505uI.LIZ(this.dataCenter, "AudioKtv");
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void uh(boolean z) {
        Float fValueOf;
        if (z == this.g) {
            return;
        }
        if (!z) {
            Fh(false);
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
                Fh(true);
            }
        }
        this.g = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void vh(boolean z) {
        if (!((Boolean) this.dataCenter.get("data_is_ktv_move", (String) Boolean.FALSE)).booleanValue()) {
            Fh(true);
        }
        if (this.e && z && Hh()) {
            this.d = C1621630sBy.LIZJ(186.0f);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void zh(C672110QHu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.zh(event);
        if (Kg() != null && event.LJ == 1) {
            this.d = (event.LJFF - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c50)) - C1621630sBy.LIZJ(8.0f);
            IService service = ServiceManager.getService(IKtvService.class);
            Intrinsics.checkNotNull(service);
            ((IKtvService) service).ktvContainerPositionUpdate(Float.valueOf(this.d), null);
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
                Fh(true);
            }
        }
    }

    public final void Jh(boolean z) {
        View viewKg = Kg();
        if (viewKg != null && C670270QAs.LIZ()) {
            if (z) {
                viewKg.setAlpha(1.0f);
                return;
            }
            viewKg.setAlpha(0.0f);
            this.f.add(Observable.interval(LIVE_PLAYER_SMOOTH_ENTER_ROOM.INSTANCE.getValue().LIZJ(), TimeUnit.SECONDS).take(1L).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(viewKg, 525), 307)));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void onPkStateChanged(LinkCrossRoomEvent event) {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1560705x4 interfaceC1560705x4;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Qj0()) {
            return;
        }
        super.onPkStateChanged(event);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null && (interfaceC1560705x4 = (InterfaceC1560705x4) interfaceC1572905z2LIZ.getAbility(InterfaceC1560705x4.class)) != null) {
            interfaceC1560705x4.Mi0(event);
        }
        if (Kg() == null) {
            return;
        }
        int i = event.LIZ;
        if (i == 0) {
            this.e = true;
            if (!th()) {
                this.d = C1621630sBy.LIZJ(186.0f);
            } else if (event.LIZIZ instanceof Integer) {
                int iLIZJ = C1621630sBy.LIZJ(10.0f) + (-C1621630sBy.LIZJ(4.0f));
                Intrinsics.checkNotNull(event.LIZIZ, "null cannot be cast to non-null type kotlin.Int");
                this.d = ((Integer) r1).intValue() - iLIZJ;
            }
            if (Hh()) {
                this.d = C1621630sBy.LIZJ(186.0f);
                return;
            }
            return;
        }
        if (i != 1) {
            return;
        }
        this.e = false;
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
                }
                IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                if (iKtvService != null) {
                    iKtvService.ktvContainerPositionUpdate(null, 0);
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
            this.d = jv0() - C1621630sBy.LIZJ(event.ktvBottomMargin);
            IKtvService iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService2 != null) {
                iKtvService2.ktvContainerPositionUpdate(Float.valueOf(this.d), 0);
            }
            Jh(true);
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
        IKtvService iKtvService3 = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService3 != null) {
            iKtvService3.ktvContainerPositionUpdate(Float.valueOf(this.d), Integer.valueOf(i3));
        }
        Jh(true);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
    public final void Dh(boolean z, boolean z2) {
        if (LIVE_INTERACT_AUDIO_CAPTURE_BACKGROUND_GUEST.INSTANCE.getValue().booleanValue()) {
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
