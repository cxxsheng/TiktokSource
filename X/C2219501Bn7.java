package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.1Bn7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219501Bn7 {

    @SerializedName("is_open")
    public boolean LIZ;

    @SerializedName("max_free")
    public long LIZIZ;

    @SerializedName("min_gc_count")
    public long LIZJ = 1;

    @SerializedName("leak_delay")
    public long LIZLLL;

    @SerializedName("white_list")
    public List<String> LJ;

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }
}
