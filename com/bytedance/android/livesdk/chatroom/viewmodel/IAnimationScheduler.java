package com.bytedance.android.livesdk.chatroom.viewmodel;

import X.C1906107Rw;
import X.C1935007bF;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC1940407c7;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.config.LIVE_ANIMATION_CENTER_CONTROLLER;
import com.bytedance.android.livesdk.config.LIVE_USE_NEW_TOOLBAR_ANIMATION;
import com.bytedance.android.livesdk.config.LiveAnimationRuleConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface IAnimationScheduler {
    public static final Companion LLJILJIL = Companion.LIZ;

    void F11(InterfaceC1940407c7 interfaceC1940407c7);

    void Fk0(C1935007bF c1935007bF);

    void Jk0();

    void Yj(InterfaceC1940407c7 interfaceC1940407c7);

    void pg1(boolean z);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public static boolean LIZIZ() {
            Integer value = LIVE_USE_NEW_TOOLBAR_ANIMATION.INSTANCE.getValue();
            if (value == null || value.intValue() <= 0) {
                return false;
            }
            return true;
        }

        public static boolean LIZJ() {
            int iIntValue;
            boolean z;
            boolean z2;
            LiveAnimationRuleConfig value;
            Integer value2 = LIVE_USE_NEW_TOOLBAR_ANIMATION.INSTANCE.getValue();
            if (value2 != null) {
                iIntValue = value2.intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue > 0) {
                z = true;
            } else {
                z = false;
            }
            try {
                value = LIVE_ANIMATION_CENTER_CONTROLLER.INSTANCE.getValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie1.ian", "isaniceop", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, "live animation center setting error.");
            }
            if (value != null) {
                if (value.enable) {
                    z2 = true;
                    if (z && !z2) {
                        return false;
                    }
                    return true;
                }
            }
            z2 = false;
            if (z) {
            }
            return true;
        }

        public static IAnimationScheduler LIZ(DataCenter dataCenter) {
            ViewModel value;
            InterfaceC1591810rPs roomDataContext;
            InterfaceC1702406ep<ViewModel> interfaceC1702406epIb;
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L)) != null && (interfaceC1702406epIb = roomDataContext.Ib()) != null) {
                value = interfaceC1702406epIb.getValue();
            } else {
                value = null;
            }
            if (!(value instanceof IAnimationScheduler)) {
                return null;
            }
            return (IAnimationScheduler) value;
        }

        public static void LIZLLL(DataCenter dataCenter, Function1 callback) {
            InterfaceC1591810rPs roomDataContext;
            InterfaceC1702406ep<ViewModel> interfaceC1702406epIb;
            Intrinsics.checkNotNullParameter(callback, "callback");
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L)) != null && (interfaceC1702406epIb = roomDataContext.Ib()) != null) {
                interfaceC1702406epIb.LIZ(new ALambdaS887S0100000_3(callback, (Function1<? super C1906107Rw, Unit>) 544));
            }
        }
    }
}
