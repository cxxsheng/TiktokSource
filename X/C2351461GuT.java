package X;

import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;

/* renamed from: X.1GuT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2351461GuT implements AudioManager.OnAudioFocusChangeListener {
    public AsyncContext _async_context;
    public final TransmitHandler a;
    public final AudioManager b;
    public final WeakReference<InterfaceC2351491GuW> c;
    public boolean d;
    public int e;
    public boolean f;
    public final RunnableC2351471GuU g;

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(final int i) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("change audio:");
            sb.append(i);
            StringBuilderCache.release(sb);
            if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                this.a.post(new Runnable() { // from class: X.1GuV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LIZ(i);
                    }
                });
            } else {
                LIZ(i);
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final void LIZ(int i) {
        InterfaceC2351491GuW interfaceC2351491GuW = this.c.get();
        if (interfaceC2351491GuW == null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(this.b, this);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.kits.autopause.VideoAudioFocusController", "ret1foc", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            QmiHandler.removeCallbacksAndMessages2(this.a, null);
            return;
        }
        if (i == -2) {
            this.f = false;
            interfaceC2351491GuW.onAudioFocusLoss(true);
        } else if (i == 1) {
            this.f = true;
            interfaceC2351491GuW.onAudioFocusGain(true);
        } else {
            if (i != -1) {
                return;
            }
            this.f = false;
            interfaceC2351491GuW.onAudioFocusLoss(true);
        }
    }

    public final void LIZIZ(int i) {
        InterfaceC2351491GuW interfaceC2351491GuW = this.c.get();
        if (interfaceC2351491GuW == null) {
            return;
        }
        this.e = i;
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(this.b, this, 3, i) == 1) {
                this.d = true;
                QmiHandler.removeCallbacksAndMessages2(this.a, this.g);
                this.f = true;
                interfaceC2351491GuW.onAudioFocusGain(false);
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.kits.autopause.VideoAudioFocusController", "gaifoc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (this.d) {
            this.d = false;
            QmiHandler.removeCallbacksAndMessages2(this.a, this.g);
            this.a.postDelayed(this.g, 1000L);
        } else {
            this.f = false;
            interfaceC2351491GuW.onAudioFocusLoss(false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1GuU] */
    public C2351461GuT(Context context, InterfaceC2351491GuW interfaceC2351491GuW) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VideoAudioFocusController_<init>_mHandler");
        this.a = transmitHandler;
        this.d = true;
        this.e = 1;
        this.f = false;
        this.g = new Runnable() { // from class: X.1GuU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2351461GuT c2351461GuT = this.a;
                c2351461GuT.LIZIZ(c2351461GuT.e);
            }
        };
        this.b = (AudioManager) context.getApplicationContext().getSystemService("audio");
        this.c = new WeakReference<>(interfaceC2351491GuW);
    }
}
