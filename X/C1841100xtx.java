package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xtx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841100xtx {
    public final View LIZ;
    public boolean LIZIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C1841100xtx) && Intrinsics.areEqual(this.LIZ, ((C1841100xtx) obj).LIZ)) {
            return true;
        }
        return false;
    }

    public C1841100xtx(int i, View mItemView) {
        Intrinsics.checkNotNullParameter(mItemView, "mItemView");
        this.LIZ = mItemView;
    }
}
