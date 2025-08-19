package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aQJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C938600aQJ {
    public final long LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public /* synthetic */ C938600aQJ() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C938600aQJ) {
            return CheckNpe.checkEqual(((C938600aQJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedExtendDataChangeEvent:%s,%s,%s", LIZ());
    }

    public C938600aQJ(long j, String newExtendJson, boolean z) {
        Intrinsics.checkNotNullParameter(newExtendJson, "newExtendJson");
        this.LIZ = j;
        this.LIZIZ = newExtendJson;
        this.LIZJ = z;
    }
}
