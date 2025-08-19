package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0umb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721220umb extends AbstractC1721230umc {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public C1721220umb() {
        this(false, 3);
    }

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1721220umb) {
            return CheckNpe.checkEqual(((C1721220umb) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TitleScene$Normal:%s,%s", LIZLLL());
    }

    public /* synthetic */ C1721220umb(boolean z, int i) {
        this((i & 1) != 0 ? false : z, false);
    }

    public C1721220umb(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
