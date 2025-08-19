package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.19Sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21584019Sh {

    @SerializedName("enable_preload")
    public boolean LIZ;

    @SerializedName("preload_time_list")
    public List<C21585119Ss> LIZIZ;

    @SerializedName("duration_limit")
    public int LIZJ;

    @SerializedName("hot_area_check")
    public boolean LIZLLL;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final List<C21585119Ss> LIZLLL() {
        return this.LIZIZ;
    }

    public C21584019Sh() {
        this(false, null, 0, true);
    }

    public C21584019Sh(boolean z, List<C21585119Ss> list, int i, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = i;
        this.LIZLLL = z2;
    }
}
