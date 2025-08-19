package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import O.O;
import X.C04L5;
import X.C0WOM;
import X.C1478810oTc;
import X.C1527805rl;
import X.C1530605sD;
import X.C1550605vR;
import X.C1552705vm;
import X.C1552805vn;
import X.C1572805z1;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C647340PKn;
import X.InterfaceC1540405tn;
import X.InterfaceC1549905vK;
import X.InterfaceC1572905z2;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DeviceCompositeWidget extends MiddlewareRoomWidget implements InterfaceC1549905vK {
    public InterfaceC1540405tn a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(181));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(180));
    public final PropertyOwner<Optional<C1550605vR>> d;
    public final C0WOM e;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1549905vK
    public final PropertyOwner Fy0() {
        return this.d;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZIZ(InterfaceC1549905vK.class);
        }
        this.a = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        if (getContext() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(getContext(), this.e);
        }
    }

    public DeviceCompositeWidget() {
        Optional<?> optional = Optional.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(optional, "empty(...)");
        this.d = new PropertyOwner<>(optional);
        this.e = new C0WOM();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        LiveNtpUtil.ensureInitialized(getContext());
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1530605sD.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 265));
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZ(InterfaceC1549905vK.class, this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        if (getContext() != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            intentFilter.addAction("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.a2dp.profile.action.ACTIVE_DEVICE_CHANGED");
            intentFilter.addAction("android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED");
            try {
                if (Build.VERSION.SDK_INT >= 34) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(getContext(), this.e, intentFilter, 2);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(getContext(), this.e, intentFilter);
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.DeviceCompositeWidget", "registerHeadsetListener", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                ALogger.e("DeviceCompositeWidget", O.C("registerReceiver ", e.getMessage()));
            }
        }
        C647340PKn.LJI();
    }

    public final void onEvent(C1530605sD c1530605sD) {
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0()) {
            return;
        }
        c1530605sD.getClass();
        C1478810oTc.LIZ(getContext(), R.string.__res_0x7f11a314);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        Integer value;
        IScreenRotateService iScreenRotateService;
        C04L5 c04l5ConfigHandler;
        DataCenter dataCenter;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (C1527805rl.LIZ.getValue().booleanValue() && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("cmd_anchor_audio_fold_screen", Boolean.TRUE);
        }
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.LP0() && (value = C1552705vm.LIZ.getValue()) != null && value.intValue() == 2 && (iScreenRotateService = (IScreenRotateService) ServiceManager.getService(IScreenRotateService.class)) != null && (c04l5ConfigHandler = iScreenRotateService.configHandler()) != null) {
            c04l5ConfigHandler.LIZ(this.dataCenter, newConfig);
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        if (interfaceC1540405tn2 != null && interfaceC1540405tn2.isAudiencePortrait()) {
            if (((Boolean) this.b.getValue()).booleanValue() || (((Boolean) this.c.getValue()).booleanValue() && C1552805vn.LIZ.getValue().booleanValue())) {
                PropertyOwner<Optional<C1550605vR>> propertyOwner = this.d;
                boolean zBooleanValue = ((Boolean) this.b.getValue()).booleanValue();
                ((Boolean) this.c.getValue()).booleanValue();
                Optional<C1550605vR> optionalOf = Optional.of(new C1550605vR(newConfig, zBooleanValue));
                Intrinsics.checkNotNullExpressionValue(optionalOf, "of(...)");
                propertyOwner.LIZJ(optionalOf);
            }
        }
    }
}
