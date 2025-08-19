package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iBY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236970iBY {

    @SerializedName("keyword")
    public final String LIZ;

    @SerializedName("match_type")
    public final String LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1236970iBY) {
            return CheckNpe.checkEqual(((C1236970iBY) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrafficControlAction:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1236970iBY() {
        this("", "equals");
    }

    public C1236970iBY(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
