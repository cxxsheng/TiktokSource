package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0Zx1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920440Zx1 {

    @SerializedName("wait_duration")
    public int LIZ = 5000;

    @SerializedName("count_down")
    public int LIZIZ = 10000;

    @SerializedName("style")
    public int LIZJ = 1;

    @SerializedName("enable")
    public boolean LIZLLL;

    @SerializedName("support_entrance")
    public List<String> LJ;

    @SerializedName("frequency_config")
    public C920460Zx3 LJFF;

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZJ() {
        return this.LJ;
    }

    public final C920460Zx3 LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final int LIZ() {
        return this.LIZIZ / 1000;
    }

    public final int LJFF() {
        return this.LIZ / 1000;
    }
}
