package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ckp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243561Ckp {
    public final View LIZ;
    public boolean LIZIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C2243561Ckp) && Intrinsics.areEqual(this.LIZ, ((C2243561Ckp) obj).LIZ)) {
            return true;
        }
        return false;
    }

    public C2243561Ckp(int i, View mItemView) {
        Intrinsics.checkNotNullParameter(mItemView, "mItemView");
        this.LIZ = mItemView;
    }
}
