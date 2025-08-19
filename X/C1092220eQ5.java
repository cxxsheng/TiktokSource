package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eQ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092220eQ5 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1092220eQ5) {
            return CheckNpe.checkEqual(((C1092220eQ5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OptionDescVO:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1092220eQ5(int i, int i2, String str) {
        this(i, i2, 0, -1, str);
    }

    public C1092220eQ5(int i, int i2, int i3, int i4) {
        this(i, i2, i3, i4, "");
    }

    public /* synthetic */ C1092220eQ5(int i, int i2, int i3, int i4, int i5) {
        this(i, i2, 0, (i4 & 8) != 0 ? -1 : i3);
    }

    public C1092220eQ5(int i, int i2, int i3, int i4, String configurableText) {
        Intrinsics.checkNotNullParameter(configurableText, "configurableText");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = configurableText;
    }
}
