package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07sy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2044907sy {
    public String LIZ;
    public long LIZIZ;
    public int LIZJ;

    public C2044907sy() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2044907sy) {
            return CheckNpe.checkEqual(((C2044907sy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GiftExposureAnimFreqData:%s,%s,%s", LIZ());
    }

    public C2044907sy(int i) {
        this.LIZ = "";
        this.LIZIZ = 0L;
        this.LIZJ = 0;
    }
}
