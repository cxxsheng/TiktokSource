package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0IUs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471630IUs {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("risk_level")
    public final int LIZIZ;

    @SerializedName("strategies")
    public final List<C1236750iBC> LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471630IUs) {
            return CheckNpe.checkEqual(((C471630IUs) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProbeConfig:%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final List<C1236750iBC> LIZLLL() {
        return this.LIZJ;
    }

    public C471630IUs(String str, int i, List<C1236750iBC> list) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = list;
    }
}
