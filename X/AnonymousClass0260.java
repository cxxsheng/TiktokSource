package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0260, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0260 {

    @SerializedName("cel")
    public final String LIZ;

    @SerializedName("sample_rate")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0260) {
            return CheckNpe.checkEqual(((AnonymousClass0260) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadSample:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public AnonymousClass0260() {
        this("", 0);
    }

    public AnonymousClass0260(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
