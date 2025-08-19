package X;

import android.animation.AnimatorSet;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758650vky {
    public AnimatorSet LIZ;
    public int LIZIZ;
    public int LIZJ = -2;
    public final String LIZLLL;
    public final View LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1758650vky)) {
            return false;
        }
        C1758650vky c1758650vky = (C1758650vky) obj;
        return Intrinsics.areEqual(this.LIZLLL, c1758650vky.LIZLLL) && Intrinsics.areEqual(this.LJ, c1758650vky.LJ);
    }

    public final int hashCode() {
        String str = this.LIZLLL;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        View view = this.LJ;
        return iHashCode + (view != null ? view.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddPendingInfo(nodeKey=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1758650vky(String str, View view) {
        this.LIZLLL = str;
        this.LJ = view;
    }
}
