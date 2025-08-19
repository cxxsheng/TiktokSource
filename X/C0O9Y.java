package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O9Y, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O9Y implements Comparable<C0O9Y> {
    public final View a;
    public final int b;
    public final int c;
    public final boolean d;

    @Override // java.lang.Comparable
    public final int compareTo(C0O9Y c0o9y) {
        C0O9Y other = c0o9y;
        Intrinsics.checkNotNullParameter(other, "other");
        boolean z = this.d;
        if (z != other.d) {
            if (z) {
                return -1;
            }
            return 1;
        }
        return other.c - this.c;
    }

    public C0O9Y(View view, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
