package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0IQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470630IQw {

    @SerializedName("cel")
    public final String LIZ;

    @SerializedName("params")
    public final List<String> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C470630IQw) {
            return CheckNpe.checkEqual(((C470630IQw) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CelCollectRule:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C470630IQw(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
