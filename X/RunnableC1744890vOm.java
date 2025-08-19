package X;

import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0vOm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class RunnableC1744890vOm implements Runnable {
    public CallbackRunnable _d_p;
    public String a;
    public Map<String, RunnableC1744890vOm> b;
    public boolean c;
    public boolean d;

    public void LJIIIIZZ() {
        this.c = true;
    }

    @Override // java.lang.Runnable
    public void run() {
    }

    public final void LJIILIIL() {
        if (this.b != null && !TextUtils.isEmpty(this.a)) {
            this.b.remove(this.a);
        }
    }
}
