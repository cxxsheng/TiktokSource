package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2326791Fvm extends C2326621FvV {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZJ, Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2326791Fvm) {
            return CheckNpe.checkEqual(((C2326791Fvm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextStyleInLine:%s,%s,%s", LIZ());
    }

    public C2326791Fvm() {
        this("#161823", 14, false);
    }

    public C2326791Fvm(String fontColor, int i, boolean z) {
        Intrinsics.checkNotNullParameter(fontColor, "fontColor");
        this.LIZJ = fontColor;
        this.LIZLLL = i;
        this.LJ = z;
    }
}
