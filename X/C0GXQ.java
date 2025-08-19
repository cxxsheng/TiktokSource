package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GXQ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GXQ {
    public final float LIZ;
    public final float LIZIZ;
    public final C0GXP LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GXQ) {
            return CheckNpe.checkEqual(((C0GXQ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CreateObjectReliableProperty:%s,%s,%s", LIZIZ());
    }

    public static C0GXQ LIZ(C0GXQ c0gxq, C0GXP bgOutline) {
        float f = c0gxq.LIZ;
        float f2 = c0gxq.LIZIZ;
        c0gxq.getClass();
        Intrinsics.checkNotNullParameter(bgOutline, "bgOutline");
        return new C0GXQ(f, f2, bgOutline);
    }

    public C0GXQ(float f, float f2, C0GXP bgOutline) {
        Intrinsics.checkNotNullParameter(bgOutline, "bgOutline");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = bgOutline;
    }
}
