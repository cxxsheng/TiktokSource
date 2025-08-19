package X;

import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import com.GlobalProxyLancet;
import com.bytedance.android.livelinksdk.livertc.RTCEngineProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.utils.LogUtil;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0P2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642770P2y extends PhoneStateListener {
    public final Context LIZ;
    public final C641990Ozy LIZIZ;
    public final RTCEngineProxy LIZJ;
    public boolean LIZLLL;
    public final AtomicInteger LJ = new AtomicInteger(0);

    @Override // android.telephony.PhoneStateListener
    public final void onServiceStateChanged(ServiceState serviceState) {
        Object[] objArr = {serviceState};
        if (!(HeliosOptimize.shouldSkip(100923, this, objArr) | HeliosOptimize.shouldSkip(100923, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/ServiceState;)V");
            extraInfo.setHashTokenValue(1495554363);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100923, "com/bytedance/android/livelinksdk/livertc/RTCPhoneStateListener", "onServiceStateChanged", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        super.onServiceStateChanged(serviceState);
        LogUtil.d("RtcPhoneStateListener", "CustomPhoneStateListener onServiceStateChanged: " + serviceState);
    }

    public C642770P2y(Context context, C641990Ozy c641990Ozy) {
        this.LIZ = context.getApplicationContext();
        this.LIZJ = c641990Ozy.LJIIIIZZ();
        this.LIZIZ = c641990Ozy;
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCallStateChanged(int i, String str) {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper;
        C641990Ozy c641990Ozy;
        boolean zShouldSkip = HeliosOptimize.shouldSkip(104600, this);
        boolean zIsSpeakerphoneOn = false;
        Object[] objArr = {Integer.valueOf(i), str};
        if (!(HeliosOptimize.shouldSkip(104600, this, objArr) | zShouldSkip)) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(ILjava/lang/String;)V");
            extraInfo.setHashTokenValue(-109501911);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(104600, "com/bytedance/android/livelinksdk/livertc/RTCPhoneStateListener", "onCallStateChanged", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        LogUtil.e("RtcPhoneStateListener", "CustomPhoneStateListener state: " + i + " incomingNumber: " + str);
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && this.LJ.getAndIncrement() == 0 && this.LIZJ != null) {
                    LogUtil.d("RtcPhoneStateListener", "CustomPhoneStateListener onCallStateChanged StartCall");
                    C641990Ozy c641990Ozy2 = this.LIZIZ;
                    if (c641990Ozy2 != null) {
                        c641990Ozy2.LIZIZ();
                        return;
                    }
                    return;
                }
                return;
            }
            LogUtil.d("RtcPhoneStateListener", "CustomPhoneStateListener onCallStateChanged RING");
            if (this.LIZJ == null || !this.LJ.compareAndSet(0, 0)) {
                return;
            }
            AudioManager audioManager = (AudioManager) this.LIZ.getSystemService("audio");
            if ((audioManager != null && (audioManager.isBluetoothScoOn() || audioManager.isWiredHeadsetOn())) || (c641990Ozy = this.LIZIZ) == null) {
                return;
            }
            Context context = c641990Ozy.LJIIL;
            if (context != null) {
                zIsSpeakerphoneOn = ((AudioManager) context.getSystemService("audio")).isSpeakerphoneOn();
            }
            this.LIZLLL = zIsSpeakerphoneOn;
            return;
        }
        if (this.LJ.compareAndSet(0, 0) || this.LJ.decrementAndGet() != 0 || this.LIZJ == null) {
            return;
        }
        LogUtil.d("RtcPhoneStateListener", "CustomPhoneStateListener onCallStateChanged END");
        C641990Ozy c641990Ozy3 = this.LIZIZ;
        if (c641990Ozy3 != null) {
            c641990Ozy3.LIZ();
        }
        AudioManager audioManager2 = (AudioManager) this.LIZ.getSystemService("audio");
        if (audioManager2 != null && (audioManager2.isBluetoothScoOn() || audioManager2.isWiredHeadsetOn())) {
            return;
        }
        final boolean z = this.LIZLLL;
        Runnable runnable = new Runnable() { // from class: X.0P2z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    this.b.LIZJ.setAudioRoute(AudioRoute.AUDIO_ROUTE_SPEAKERPHONE);
                } else {
                    this.b.LIZJ.setAudioRoute(AudioRoute.AUDIO_ROUTE_EARPIECE);
                }
            }
        };
        if (Looper.myLooper() != null) {
            looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = Looper.myLooper();
        } else {
            looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = null;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != null) {
            looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        }
        if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper == null) {
            return;
        }
        C0P3K c0p3k = new C0P3K(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        QmiHandler.setName2(c0p3k, "RTCPhoneStateListener_postDelay");
        c0p3k.postDelayed(runnable, 1500);
    }
}
