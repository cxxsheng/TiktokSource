package X;

import android.content.Context;
import android.os.Vibrator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0J5I, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J5I implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public boolean b;
    public final Context c;
    public boolean d = true;

    @Override // java.lang.Runnable
    public final void run() {
        Vibrator vibrator;
        this.a = true;
        if (this.d && (vibrator = (Vibrator) this.c.getSystemService("vibrator")) != null && vibrator.hasVibrator()) {
            vibrator.vibrate(10L);
        }
    }

    public C0J5I(Context context) {
        this.c = context;
    }
}
