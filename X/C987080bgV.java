package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0bgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987080bgV {

    @SerializedName("color")
    public String LIZ = "";

    @SerializedName("style")
    public Integer LIZIZ = 0;

    @SerializedName("duration_time")
    public int LIZJ;

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final C984910bd0 LIZIZ() {
        long j = this.LIZJ * 1000;
        String str = this.LIZ;
        if (str == null) {
            str = "#FE2C55";
        }
        return new C984910bd0(j, C1002920c63.LIZIZ(str));
    }
}
