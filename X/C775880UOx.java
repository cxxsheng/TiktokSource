package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775880UOx {
    public final long LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775880UOx) {
            return CheckNpe.checkEqual(((C775880UOx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BubbleMessage:%s,%s,%s", LIZ());
    }

    public C775880UOx(long j, String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = j;
        this.LIZIZ = text;
        this.LIZJ = i;
    }
}
