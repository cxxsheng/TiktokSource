package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0dC1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045060dC1 extends AbstractC1045070dC2 {
    public final int LIZIZ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1045060dC1) {
            return CheckNpe.checkEqual(((C1045060dC1) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentChangeEvent$RemoveFirstItemByType:%s", LIZLLL());
    }

    public C1045060dC1(int i) {
        this.LIZIZ = i;
    }
}
