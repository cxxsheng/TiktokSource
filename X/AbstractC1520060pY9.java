package X;

import android.view.View;

/* renamed from: X.0pY9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1520060pY9 {
    public volatile boolean LIZ;
    public volatile View LIZIZ;

    public abstract View LIZIZ();

    public final View LIZ() {
        if (!this.LIZ) {
            synchronized (this) {
                if (!this.LIZ) {
                    this.LIZ = true;
                    this.LIZIZ = LIZIZ();
                }
            }
        }
        return this.LIZIZ;
    }
}
