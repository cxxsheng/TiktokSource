package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GXT, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GXT {
    public final C0GXY LIZ;
    public final C0GXP LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GXT) {
            return CheckNpe.checkEqual(((C0GXT) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CreateObjectInstantProperty:%s,%s", LIZIZ());
    }

    public C0GXT(C0GXY size, C0GXP bgOutline) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(bgOutline, "bgOutline");
        this.LIZ = size;
        this.LIZIZ = bgOutline;
    }

    public static C0GXT LIZ(C0GXT c0gxt, C0GXY size, C0GXP bgOutline, int i) {
        if ((i & 1) != 0) {
            size = c0gxt.LIZ;
        }
        if ((i & 2) != 0) {
            bgOutline = c0gxt.LIZIZ;
        }
        c0gxt.getClass();
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(bgOutline, "bgOutline");
        return new C0GXT(size, bgOutline);
    }
}
