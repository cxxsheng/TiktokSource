package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lbj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550520Lbj {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C550520Lbj) {
            return CheckNpe.checkEqual(((C550520Lbj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FriendsSearchAdapter$GeneralSearch:%s,%s,%s", LIZ());
    }

    public C550520Lbj(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = false;
        this.LIZJ = false;
    }
}
