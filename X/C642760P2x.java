package X;

import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.engine.data.AudioRoute;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642760P2x extends PhoneStateListener {
    public final C0P2O LIZ;

    @Override // android.telephony.PhoneStateListener
    public final void onServiceStateChanged(ServiceState serviceState) {
        Object[] objArr = {serviceState};
        if (!(HeliosOptimize.shouldSkip(100923, this, objArr) | HeliosOptimize.shouldSkip(100923, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/ServiceState;)V");
            extraInfo.setHashTokenValue(-1141456273);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100923, "com/bytedance/live/livelink/kmp/impl/core/audio/RTCPhoneStateListener", "onServiceStateChanged", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        Intrinsics.checkNotNullParameter(serviceState, "serviceState");
        super.onServiceStateChanged(serviceState);
        C0P9S.LIZ("RtcPhoneStateListener", "CustomPhoneStateListener onServiceStateChanged: " + serviceState);
    }

    public C642760P2x(InterfaceC642470P1u linkService, Context context) {
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new C0P2O(linkService, context);
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCallStateChanged(int i, String incomingNumber) {
        AudioManager audioManager;
        AudioManager audioManager2;
        AudioManager audioManager3;
        boolean zShouldSkip = HeliosOptimize.shouldSkip(104600, this);
        Object[] objArr = {Integer.valueOf(i), incomingNumber};
        if (!(HeliosOptimize.shouldSkip(104600, this, objArr) | zShouldSkip)) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(ILjava/lang/String;)V");
            extraInfo.setHashTokenValue(1548454749);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(104600, "com/bytedance/live/livelink/kmp/impl/core/audio/RTCPhoneStateListener", "onCallStateChanged", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        Intrinsics.checkNotNullParameter(incomingNumber, "incomingNumber");
        C0P9S.LIZIZ("RtcPhoneStateListener", "CustomPhoneStateListener state: " + i + " incomingNumber: " + incomingNumber);
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C0P2O c0p2o = this.LIZ;
                    if (c0p2o.LIZLLL.getAndIncrement() == 0) {
                        C0P9S.LIZ(c0p2o.LIZIZ, "CustomPhoneStateListener onCallStateChanged StartCall");
                        InterfaceC642480P1v interfaceC642480P1vLJIIJ = c0p2o.LIZ.LJIIJ();
                        if (interfaceC642480P1vLJIIJ != null) {
                            interfaceC642480P1vLJIIJ.LJ(c0p2o.LIZ(), true);
                        }
                        InterfaceC642480P1v interfaceC642480P1vLJIIJ2 = c0p2o.LIZ.LJIIJ();
                        if (interfaceC642480P1vLJIIJ2 != null) {
                            interfaceC642480P1vLJIIJ2.LJI(c0p2o.LIZ(), "", true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            C0P2O c0p2o2 = this.LIZ;
            c0p2o2.getClass();
            C0P9S.LIZ(c0p2o2.LIZIZ, "CustomPhoneStateListener onCallStateChanged RING");
            if (!c0p2o2.LIZLLL.compareAndSet(0, 0)) {
                return;
            }
            Object systemService = c0p2o2.LIZJ.getSystemService("audio");
            if ((systemService instanceof AudioManager) && (audioManager3 = (AudioManager) systemService) != null && (audioManager3.isBluetoothScoOn() || audioManager3.isWiredHeadsetOn())) {
                return;
            }
            Object systemService2 = c0p2o2.LIZJ.getSystemService("audio");
            if (!(systemService2 instanceof AudioManager) || (audioManager2 = (AudioManager) systemService2) == null) {
                return;
            }
            audioManager2.isSpeakerphoneOn();
            return;
        }
        final C0P2O c0p2o3 = this.LIZ;
        if (c0p2o3.LIZLLL.compareAndSet(0, 0) || c0p2o3.LIZLLL.decrementAndGet() != 0) {
            return;
        }
        C0P9S.LIZ(c0p2o3.LIZIZ, "CustomPhoneStateListener onCallStateChanged END");
        InterfaceC642480P1v interfaceC642480P1vLJIIJ3 = c0p2o3.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ3 != null) {
            interfaceC642480P1vLJIIJ3.LJ(c0p2o3.LIZ(), false);
        }
        InterfaceC642480P1v interfaceC642480P1vLJIIJ4 = c0p2o3.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ4 != null) {
            interfaceC642480P1vLJIIJ4.LJI(c0p2o3.LIZ(), "", false);
        }
        Object systemService3 = c0p2o3.LIZJ.getSystemService("audio");
        if ((systemService3 instanceof AudioManager) && (audioManager = (AudioManager) systemService3) != null && (audioManager.isBluetoothScoOn() || audioManager.isWiredHeadsetOn())) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.0P2w
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean a = false;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC642410P1o interfaceC642410P1oLIZ;
                InterfaceC642410P1o interfaceC642410P1oLIZ2;
                if (this.a) {
                    InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = c0p2o3.LIZ.LJIIZILJ();
                    if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ2 = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
                        interfaceC642410P1oLIZ2.LJIJJLI(AudioRoute.AUDIO_ROUTE_SPEAKERPHONE);
                        return;
                    }
                    return;
                }
                InterfaceC642090P0i interfaceC642090P0iLJIIZILJ2 = c0p2o3.LIZ.LJIIZILJ();
                if (interfaceC642090P0iLJIIZILJ2 == null || (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ2.LIZ()) == null) {
                    return;
                }
                interfaceC642410P1oLIZ.LJIJJLI(AudioRoute.AUDIO_ROUTE_EARPIECE);
            }
        };
        if (Looper.myLooper() != null) {
            looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = Looper.myLooper();
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != null) {
            looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        }
        if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper == null) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0P3O
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                Intrinsics.checkNotNullParameter(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "looper");
            }
        };
        QmiHandler.setName2(transmitHandler, "RtcPhoneStateHelper$Companion_postDelay");
        transmitHandler.postDelayed(runnable, 1500);
    }
}
