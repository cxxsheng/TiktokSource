package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0erA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109010erA {

    @SerializedName("popup_order")
    public final int LIZ;

    @SerializedName("show_type")
    public final int LIZIZ;

    @SerializedName("universal_popup")
    public final C1109050erE LIZJ;

    @SerializedName("fe_popup")
    public final C1109050erE LIZLLL;

    @SerializedName("log_extra")
    public final Map<String, String> LJ;

    @SerializedName("biz_type")
    public final String LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1109010erA) {
            return CheckNpe.checkEqual(((C1109010erA) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PopupsInfo:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final C1109050erE LIZIZ() {
        return this.LIZLLL;
    }

    public final Map<String, String> LIZJ() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final C1109050erE LJI() {
        return this.LIZJ;
    }

    public C1109010erA(int i, int i2, C1109050erE universal_popup, C1109050erE fePopup, Map<String, String> log_extra, String biz_type) {
        Intrinsics.checkNotNullParameter(universal_popup, "universal_popup");
        Intrinsics.checkNotNullParameter(fePopup, "fePopup");
        Intrinsics.checkNotNullParameter(log_extra, "log_extra");
        Intrinsics.checkNotNullParameter(biz_type, "biz_type");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = universal_popup;
        this.LIZLLL = fePopup;
        this.LJ = log_extra;
        this.LJFF = biz_type;
    }
}
