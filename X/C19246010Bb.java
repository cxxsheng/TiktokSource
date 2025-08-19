package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Bb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19246010Bb {
    public final C19244810Ap LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19246010Bb) {
            return CheckNpe.checkEqual(((C19246010Bb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameCardHolderData:%s,%s,%s", LIZ());
    }

    public C19246010Bb(C19244810Ap data, String sectionName, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        this.LIZ = data;
        this.LIZIZ = sectionName;
        this.LIZJ = i;
    }
}
