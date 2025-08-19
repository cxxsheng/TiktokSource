package X;

import android.graphics.Typeface;
import android.os.Handler;
import androidx.core.provider.FontsContractCompat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1A1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2176941A1p {
    public final FontsContractCompat.FontRequestCallback LIZ;
    public final Handler LIZIZ;

    public C2176941A1p(FontsContractCompat.FontRequestCallback fontRequestCallback) {
        this.LIZ = fontRequestCallback;
        this.LIZIZ = C658202an.LIZ();
    }

    public final void LIZ(C2176971A1s c2176971A1s) {
        final int i = c2176971A1s.LIZIZ;
        if (i == 0) {
            final Typeface typeface = c2176971A1s.LIZ;
            final FontsContractCompat.FontRequestCallback fontRequestCallback = this.LIZ;
            this.LIZIZ.post(new Runnable() { // from class: X.1A1u
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    fontRequestCallback.onTypefaceRetrieved(typeface);
                }
            });
        } else {
            final FontsContractCompat.FontRequestCallback fontRequestCallback2 = this.LIZ;
            this.LIZIZ.post(new Runnable() { // from class: X.1A1v
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    fontRequestCallback2.onTypefaceRequestFailed(i);
                }
            });
        }
    }

    public C2176941A1p(FontsContractCompat.FontRequestCallback fontRequestCallback, Handler handler) {
        this.LIZ = fontRequestCallback;
        this.LIZIZ = handler;
    }
}
