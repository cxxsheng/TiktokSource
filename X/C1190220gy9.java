package X;

import Y.ACallableS6S0200100_26;
import android.graphics.Bitmap;
import bolts.Task;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gy9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190220gy9 {
    public final int LIZ;
    public Task<byte[]> LIZIZ;
    public long LIZJ;

    public C1190220gy9() {
        this(0, 3);
    }

    public C1190220gy9(int i) {
        this.LIZ = i;
        this.LIZJ = -1L;
    }

    public final void LIZ(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.LIZJ = -1L;
        this.LIZIZ = Task.call(new ACallableS6S0200100_26(bitmap, this, System.currentTimeMillis(), 2), Task.BACKGROUND_EXECUTOR);
    }

    public /* synthetic */ C1190220gy9(int i, int i2) {
        this((i2 & 2) != 0 ? 95 : i);
    }
}
