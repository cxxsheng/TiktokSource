package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dH5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048200dH5 implements InterfaceC374110Ees {
    public final String LIZ;
    public final int LIZIZ;
    public final C1048250dHA LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1048200dH5) {
            return CheckNpe.checkEqual(((C1048200dH5) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentTitleState:%s,%s,%s", LIZIZ());
    }

    public C1048200dH5(String text, int i, C1048250dHA margins) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(margins, "margins");
        this.LIZ = text;
        this.LIZIZ = i;
        this.LIZJ = margins;
    }

    public static C1048200dH5 LIZ(C1048200dH5 c1048200dH5, String text, int i, C1048250dHA margins, int i2) {
        if ((i2 & 1) != 0) {
            text = c1048200dH5.LIZ;
        }
        if ((i2 & 2) != 0) {
            i = c1048200dH5.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            margins = c1048200dH5.LIZJ;
        }
        c1048200dH5.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(margins, "margins");
        return new C1048200dH5(text, i, margins);
    }
}
