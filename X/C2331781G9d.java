package X;

import android.graphics.Bitmap;

/* renamed from: X.1G9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331781G9d implements Comparable<C2331781G9d> {
    public final Bitmap a;
    public final int b;

    @Override // java.lang.Comparable
    public final int compareTo(C2331781G9d c2331781G9d) {
        return this.b - c2331781G9d.b;
    }

    public C2331781G9d(Bitmap bitmap, int i) {
        this.a = bitmap;
        this.b = i;
    }
}
