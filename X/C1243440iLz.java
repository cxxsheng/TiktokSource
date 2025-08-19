package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iLz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243440iLz {

    @SerializedName("custom_settings")
    public final C1243430iLy LIZ;

    @SerializedName("valid_mark")
    public final String LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1243440iLz) {
            return CheckNpe.checkEqual(((C1243440iLz) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Settings:%s,%s", LIZJ());
    }

    public final C1243430iLy LIZIZ() {
        return this.LIZ;
    }

    public C1243440iLz() {
        this(new C1243430iLy("", "", "", ""), null);
    }

    public C1243440iLz(C1243430iLy c1243430iLy, String str) {
        this.LIZ = c1243430iLy;
        this.LIZIZ = str;
    }

    public static C1243440iLz LIZ(C1243440iLz c1243440iLz, C1243430iLy c1243430iLy, int i) {
        String str;
        if ((i & 1) != 0) {
            c1243430iLy = c1243440iLz.LIZ;
        }
        if ((i & 2) != 0) {
            str = c1243440iLz.LIZIZ;
        } else {
            str = null;
        }
        return new C1243440iLz(c1243430iLy, str);
    }
}
