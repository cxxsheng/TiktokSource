package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i98, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235470i98 {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public C1235470i98() {
        this(null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235470i98) {
            return CheckNpe.checkEqual(((C1235470i98) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WakeInfo:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1235470i98(String str, int i) {
        this((i & 1) != 0 ? null : str, null, false);
    }

    public C1235470i98(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
    }
}
