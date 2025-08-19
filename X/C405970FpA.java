package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FpA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405970FpA {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405970FpA) {
            return CheckNpe.checkEqual(((C405970FpA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FragmentInfo:%s,%s,%s", LIZ());
    }

    public C405970FpA() {
        this("", "", 0);
    }

    public C405970FpA(String owner, String desc, int i) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.LIZ = owner;
        this.LIZIZ = desc;
        this.LIZJ = i;
    }
}
