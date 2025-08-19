package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RHY, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RHY extends C0RQ2 implements C0ROB, ByteXGenericLifecycleObserver {
    public final C0RHZ b;
    public Effect c;
    public int d;
    public volatile boolean e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroyed();
        }
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.c = null;
        if (this.e) {
            this.b.LIZ(false);
            this.b.LIZIZ(null);
            this.e = false;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroyed() {
        if (C0RQX.LJJIFFI(this.c) && this.e) {
            this.b.LIZ(false);
            this.b.LIZIZ(null);
            this.e = false;
        }
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return C0RQX.LJJIFFI(this.c);
    }

    public C0RHY(LifecycleOwner lifecycleOwner, C699390ROs effectController) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(effectController, "effectController");
        this.b = effectController;
        this.d = 2;
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0RHa] */
    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        this.c = session.LIZ;
        this.e = true;
        this.d = 2;
        this.b.LIZ(true);
        this.b.LIZIZ(new InterfaceC697410RHc() { // from class: X.0RHa
            @Override // X.InterfaceC697410RHc
            public final void LIZ() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "StickerVideoStatusHandler$useSticker$1_onEOF");
                final C0RHY c0rhy = this.LIZ;
                transmitHandler.postDelayed(new Runnable() { // from class: X.0RHb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c0rhy.getClass();
                    }
                }, 100L);
            }
        });
    }

    @Override // X.C0ROB
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        if (C0RQX.LJJIFFI(this.c) && i == 52) {
            this.d = i2;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        this.b.start();
                        return;
                    }
                    return;
                }
                this.b.pause();
                return;
            }
            this.b.start();
        }
    }
}
