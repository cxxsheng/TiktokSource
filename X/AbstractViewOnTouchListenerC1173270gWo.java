package X;

import android.view.View;

/* renamed from: X.0gWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractViewOnTouchListenerC1173270gWo implements View.OnTouchListener {
    public long b;
    public boolean d;
    public float f;
    public float g;
    public long h;
    public final long a = 500;
    public boolean c = true;
    public boolean e = true;

    public final boolean LIZ() {
        boolean z;
        if (Math.abs(System.currentTimeMillis() - this.b) > this.a) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        return z;
    }
}
