package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304401F1v extends LazyDataBase {

    @SerializedName("bst_report_enable")
    public boolean LIZIZ;

    @SerializedName("origin_report_enable")
    public boolean LIZJ;

    @SerializedName("page")
    public String LIZ = "";

    @SerializedName("btm")
    public String LIZLLL = "";

    @SerializedName("platform")
    public String LJ = "native";

    public final boolean LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "bst_report_enable", this, Boolean.valueOf(this.LIZIZ));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LIZIZ;
        this.LIZIZ = zBooleanValue;
        return zBooleanValue;
    }

    public final String LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "btm", this, this.LIZLLL);
        if (!(objLIZIZ instanceof String)) {
            objLIZIZ = null;
        }
        String str = (String) objLIZIZ;
        if (str == null) {
            str = this.LIZLLL;
        }
        this.LIZLLL = str;
        return str;
    }

    public final boolean LIZJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "origin_report_enable", this, Boolean.valueOf(this.LIZJ));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LIZJ;
        this.LIZJ = zBooleanValue;
        return zBooleanValue;
    }

    public final String LIZLLL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "page", this, this.LIZ);
        if (!(objLIZIZ instanceof String)) {
            objLIZIZ = null;
        }
        String str = (String) objLIZIZ;
        if (str == null) {
            str = this.LIZ;
        }
        this.LIZ = str;
        return str;
    }

    public final String LJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "platform", this, this.LJ);
        if (!(objLIZIZ instanceof String)) {
            objLIZIZ = null;
        }
        String str = (String) objLIZIZ;
        if (str == null) {
            str = this.LJ;
        }
        this.LJ = str;
        return str;
    }

    public final int hashCode() {
        return (this.LIZLLL.hashCode() * 31) + this.LJ.hashCode();
    }

    public final void LJFF(boolean z) {
        this.LIZIZ = z;
        C2304121F0t.LIZJ(this, "bst_report_enable");
    }

    public final void LJI(String str) {
        this.LIZLLL = str;
        C2304121F0t.LIZJ(this, "btm");
    }

    public final void LJII(boolean z) {
        this.LIZJ = z;
        C2304121F0t.LIZJ(this, "origin_report_enable");
    }

    public final void LJIIIIZZ(String str) {
        this.LJ = str;
        C2304121F0t.LIZJ(this, "platform");
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C2304401F1v.class, cls)) {
            return false;
        }
        if (obj != null) {
            C2304401F1v c2304401F1v = (C2304401F1v) obj;
            if (!(!Intrinsics.areEqual(this.LIZLLL, c2304401F1v.LIZLLL)) && !(!Intrinsics.areEqual(this.LJ, c2304401F1v.LJ))) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.bst.api.config.PageControl");
    }
}
