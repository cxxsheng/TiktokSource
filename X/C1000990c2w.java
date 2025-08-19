package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0c2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000990c2w {

    @SerializedName("channel")
    public String LIZ;

    @SerializedName("black_list")
    public List<Long> LIZIZ;

    @SerializedName("least_gecko_id")
    public Long LIZJ;

    @SerializedName("need_reload")
    public boolean LIZLLL;

    @SerializedName("env")
    public String LJ;

    public final List<Long> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final Long LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public C1000990c2w() {
        this(null, null, null, false, "inhouse");
    }

    public C1000990c2w(String str, List<Long> list, Long l, boolean z, String str2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = l;
        this.LIZLLL = z;
        this.LJ = str2;
    }
}
