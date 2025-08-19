package androidx.asynclayoutinflater.view;

import X.C2283261EIn;
import X.C2283311EIs;
import X.C2283331EIu;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes46.dex */
public final class AsyncLayoutInflater {
    public final C2283261EIn LIZ;
    public final TransmitHandler LIZIZ;
    public final C2283311EIs LIZJ;

    public interface OnInflateFinishedListener {

        /* renamed from: androidx.asynclayoutinflater.view.AsyncLayoutInflater$OnInflateFinishedListener$-CC, reason: invalid class name */
        /* loaded from: classes4.dex */
        public final /* synthetic */ class CC {
            public static void $default$onCancel(OnInflateFinishedListener onInflateFinishedListener, int i) {
            }
        }

        void onCancel(int i);

        void onInflateFinished(View view, int i, ViewGroup viewGroup);
    }

    public AsyncLayoutInflater(Context context) {
        Handler.Callback callback = new Handler.Callback() { // from class: X.1EIt
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LIZ(message);
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }

            public final void LIZ(Message message) {
                C2283331EIu c2283331EIu = (C2283331EIu) message.obj;
                if (c2283331EIu.LIZLLL == null) {
                    c2283331EIu.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a.LIZ, c2283331EIu.LIZJ, c2283331EIu.LIZIZ, false);
                }
                c2283331EIu.LJ.onInflateFinished(c2283331EIu.LIZLLL, c2283331EIu.LIZJ, c2283331EIu.LIZIZ);
                C2283311EIs c2283311EIs = this.a.LIZJ;
                c2283311EIs.getClass();
                c2283331EIu.LJ = null;
                c2283331EIu.LIZ = null;
                c2283331EIu.LIZIZ = null;
                c2283331EIu.LIZJ = 0;
                c2283331EIu.LIZLLL = null;
                try {
                    c2283311EIs.v.release(c2283331EIu);
                } catch (IllegalStateException unused) {
                }
            }
        };
        this.LIZ = new C2283261EIn(context);
        TransmitHandler transmitHandler = new TransmitHandler(callback);
        QmiHandler.setName2(transmitHandler, "AsyncLayoutInflater_<init>_mHandler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = C2283311EIs.w;
    }

    public final void LIZ(int i, ViewGroup viewGroup, OnInflateFinishedListener onInflateFinishedListener) throws InterruptedException {
        if (onInflateFinishedListener != null) {
            C2283331EIu c2283331EIuAcquire = this.LIZJ.v.acquire();
            if (c2283331EIuAcquire == null) {
                c2283331EIuAcquire = new C2283331EIu();
            }
            c2283331EIuAcquire.LIZ = this;
            c2283331EIuAcquire.LIZJ = i;
            c2283331EIuAcquire.LIZIZ = viewGroup;
            c2283331EIuAcquire.LJ = onInflateFinishedListener;
            C2283311EIs c2283311EIs = this.LIZJ;
            c2283311EIs.getClass();
            try {
                c2283311EIs.u.put(c2283331EIuAcquire);
                return;
            } catch (InterruptedException e) {
                throw new RuntimeException("Failed to enqueue async inflate request", e);
            }
        }
        throw new NullPointerException("callback argument may not be null!");
    }
}
