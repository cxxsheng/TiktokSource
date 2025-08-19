package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Deprecated;

/* renamed from: X.0TQU, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TQU {

    @SerializedName("pack_id")
    public final String LIZ;

    @SerializedName("pack_mode")
    public final String LIZIZ;
    public final transient String LIZJ;

    @SerializedName("origin_files_info")
    public final List<C761100Tmb> LIZLLL;

    @SerializedName("compile_files_info")
    public final List<C761100Tmb> LJ;

    @SerializedName("upload_info")
    public final List<C1898780zOz> LJFF;

    @SerializedName("extra_info")
    public final C0TQT LJI;

    @SerializedName("nle_hash")
    public String LJII;

    public final List<C761100Tmb> LIZ() {
        return this.LJ;
    }

    public final List<C761100Tmb> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C1898780zOz> LIZJ() {
        return this.LJFF;
    }

    @Deprecated(message = "不要用，直接崩溃")
    public C0TQU() {
        this(null, null, null, null, null, null, null);
    }

    public final void LIZLLL(String str) {
        this.LJII = str;
    }

    public C0TQU(String str, String str2, String str3, List<C761100Tmb> list, List<C761100Tmb> list2, List<C1898780zOz> list3, C0TQT c0tqt) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = list3;
        this.LJI = c0tqt;
    }
}
