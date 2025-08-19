package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0tSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670370tSa {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("module_black_list")
    public final List<String> LIZIZ;

    @SerializedName("module_white_list")
    public final List<String> LIZJ;

    @SerializedName("custom_exception_report_enable")
    public final boolean LIZLLL;

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public C1670370tSa() {
        this(true, null, null, true);
    }

    public C1670370tSa(boolean z, List<String> list, List<String> list2, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = z2;
    }
}
