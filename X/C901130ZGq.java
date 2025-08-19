package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ZGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901130ZGq {
    public final String LIZ = "0";
    public final String LIZIZ = "140160";
    public int LIZJ = 2;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C901130ZGq) {
            return CheckNpe.checkEqual(((C901130ZGq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewHolderType:%s,%s,%s", LIZ());
    }
}
