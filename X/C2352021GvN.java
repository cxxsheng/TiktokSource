package X;

import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.player.EPPlayController;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2352021GvN implements AudioManager.OnAudioFocusChangeListener {
    public static final /* synthetic */ int i = 0;
    public AsyncContext _async_context;
    public final TransmitHandler a;
    public final AudioManager b;
    public final WeakReference<InterfaceC2352071GvS> c;
    public boolean d;
    public int e;
    public boolean f;
    public final RunnableC2352061GvR g;
    public final RunnableC2352031GvO h;

    public final void LIZ(int i2) {
        InterfaceC2352071GvS interfaceC2352071GvS = this.c.get();
        if (interfaceC2352071GvS == null) {
            C2352041GvP.LIZ(this.b, this);
            QmiHandler.removeCallbacksAndMessages2(this.a, null);
        } else {
            if (i2 != -2) {
                if (i2 != -1) {
                    if (i2 == 1) {
                        interfaceC2352071GvS.onAudioFocusGain(true);
                        return;
                    }
                    return;
                }
                interfaceC2352071GvS.onAudioFocusLoss(true);
                return;
            }
            interfaceC2352071GvS.onAudioFocusLoss(true);
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(final int i2) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                this.a.post(new Runnable() { // from class: X.1GvQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ(i2);
                    }
                });
            } else {
                LIZ(i2);
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static void LIZIZ(C2352021GvN c2352021GvN) {
        int i2 = c2352021GvN.e;
        if (c2352021GvN.f) {
            QmiHandler.removeCallbacks2(c2352021GvN.a, c2352021GvN.h);
            c2352021GvN.f = false;
            return;
        }
        InterfaceC2352071GvS interfaceC2352071GvS = c2352021GvN.c.get();
        if (interfaceC2352071GvS == null) {
            return;
        }
        c2352021GvN.e = i2;
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(c2352021GvN.b, c2352021GvN, 3, i2) == 1) {
                c2352021GvN.d = true;
                QmiHandler.removeCallbacksAndMessages2(c2352021GvN.a, c2352021GvN.g);
                interfaceC2352071GvS.onAudioFocusGain(false);
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.pl.ut.epa1", "gaifoc", "java/lang/Exception", ProfileManager.VERSION);
            C844080Wx9.LIZ("VideoAudioFocusController", "gainFocus error");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (c2352021GvN.d) {
            c2352021GvN.d = false;
            QmiHandler.removeCallbacksAndMessages2(c2352021GvN.a, c2352021GvN.g);
            c2352021GvN.a.postDelayed(c2352021GvN.g, 1000L);
            return;
        }
        interfaceC2352071GvS.onAudioFocusLoss(false);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1GvR] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1GvO] */
    public C2352021GvN(Context context, EPPlayController listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EPAudioFocusController_<init>_mHandler");
        this.a = transmitHandler;
        this.d = true;
        this.e = 1;
        this.g = new Runnable() { // from class: X.1GvR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2352021GvN.LIZIZ(this.a);
            }
        };
        this.h = new Runnable() { // from class: X.1GvO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2352021GvN c2352021GvN = this.a;
                c2352021GvN.f = false;
                if (c2352021GvN.c.get() != null) {
                    C2352041GvP.LIZ(c2352021GvN.b, c2352021GvN);
                    c2352021GvN.d = true;
                    QmiHandler.removeCallbacksAndMessages2(c2352021GvN.a, null);
                }
            }
        };
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Object systemService = applicationContext.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.b = (AudioManager) systemService;
        this.c = new WeakReference<>(listener);
    }
}
