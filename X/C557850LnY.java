package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557850LnY {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C557850LnY) {
            return CheckNpe.checkEqual(((C557850LnY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShootCardDetailDialogText:%s,%s,%s,%s", LIZ());
    }

    public C557850LnY() {
        this("", "", "", "");
    }

    public C557850LnY(String title, String desc, String btnText, String linkText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        this.LIZ = title;
        this.LIZIZ = desc;
        this.LIZJ = btnText;
        this.LIZLLL = linkText;
    }
}
