package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UYW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UYW {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public C0UYW() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UYW) {
            return CheckNpe.checkEqual(((C0UYW) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClassroomFeedbackState:%s,%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C0UYW(int i) {
        this("", "", false, false, false);
    }

    public C0UYW(String normalUrl, String bannedUrl, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(normalUrl, "normalUrl");
        Intrinsics.checkNotNullParameter(bannedUrl, "bannedUrl");
        this.LIZ = normalUrl;
        this.LIZIZ = bannedUrl;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
    }

    public static C0UYW LIZ(C0UYW c0uyw, String str, String str2, boolean z, boolean z2, boolean z3, int i) {
        boolean z4 = z3;
        boolean z5 = z2;
        boolean z6 = z;
        String bannedUrl = str2;
        String normalUrl = str;
        if ((i & 1) != 0) {
            normalUrl = c0uyw.LIZ;
        }
        if ((i & 2) != 0) {
            bannedUrl = c0uyw.LIZIZ;
        }
        if ((i & 4) != 0) {
            z6 = c0uyw.LIZJ;
        }
        if ((i & 8) != 0) {
            z5 = c0uyw.LIZLLL;
        }
        if ((i & 16) != 0) {
            z4 = c0uyw.LJ;
        }
        c0uyw.getClass();
        Intrinsics.checkNotNullParameter(normalUrl, "normalUrl");
        Intrinsics.checkNotNullParameter(bannedUrl, "bannedUrl");
        return new C0UYW(normalUrl, bannedUrl, z6, z5, z4);
    }
}
