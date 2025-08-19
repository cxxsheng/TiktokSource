package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.025z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5752025z {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("cel")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5752025z) {
            return CheckNpe.checkEqual(((C5752025z) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LogFilter:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C5752025z(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
