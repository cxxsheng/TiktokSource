package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wc7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791600wc7 {
    public static final C1791610wc8 LIZJ = new C1791610wc8();
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1791600wc7) {
            return CheckNpe.checkEqual(((C1791600wc7) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VerifyResult:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        if (this.LIZ == 4) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        if (this.LIZ != 0 && !LIZ()) {
            return false;
        }
        return true;
    }

    public final boolean LIZLLL() {
        return SetsKt__SetsJVMKt.setOf(3).contains(Integer.valueOf(this.LIZ));
    }

    public final boolean LIZJ() {
        return SetsKt__SetsKt.setOf((Object[]) new Integer[]{999, 1, 2, 5}).contains(Integer.valueOf(this.LIZ));
    }

    public C1791600wc7(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = i;
        this.LIZIZ = msg;
    }
}
