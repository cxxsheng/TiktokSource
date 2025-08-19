package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16A6, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16A6 implements AnonymousClass1688 {
    public static final C16A6 LJ;
    public final C16AJ LIZ;
    public final C16A4 LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16A6) {
            return CheckNpe.checkEqual(((C16A6) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CategoryViewState:%s,%s,%s,%s", LIZIZ());
    }

    static {
        C16AJ c16ajLIZ = C16AJ.LIZ(C16AJ.LJI, null, 63);
        C16A4 c16a4 = C16A4.LJFF;
        LJ = new C16A6(c16ajLIZ, C16AH.LIZ(), "", false);
    }

    public static C16A6 LIZ(C16A6 c16a6) {
        C16AJ base = c16a6.LIZ;
        C16A4 videoState = c16a6.LIZIZ;
        String suffix = c16a6.LIZJ;
        boolean z = c16a6.LIZLLL;
        c16a6.getClass();
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(videoState, "videoState");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return new C16A6(base, videoState, suffix, z);
    }

    public C16A6(C16AJ base, C16A4 videoState, String suffix, boolean z) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(videoState, "videoState");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        this.LIZ = base;
        this.LIZIZ = videoState;
        this.LIZJ = suffix;
        this.LIZLLL = z;
    }
}
