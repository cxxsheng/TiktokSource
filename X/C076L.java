package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.076L, reason: invalid class name */
/* loaded from: classes34.dex */
public class C076L {

    @SerializedName("reported_user_id")
    public String LIZ;

    @SerializedName("reported_sec_user_id")
    public String LIZIZ;

    @SerializedName("reported_comment")
    public String LIZJ;

    @SerializedName("msg_id")
    public long LIZLLL;

    @SerializedName("type")
    public int LJ;

    @SerializedName("comment_type")
    public String LJFF;

    @SerializedName("reported_webcast_uid")
    public String LJI;

    public C076L() {
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final int LJI() {
        return this.LJ;
    }

    public final void LJII(String str) {
        this.LJFF = str;
    }

    public C076L(String str, String str2, long j, int i, String str3) {
        this.LIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = j;
        this.LJ = i;
        this.LJI = str3;
        this.LIZIZ = str;
    }

    public C076L(String str, String str2, String str3, long j, int i) {
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = j;
        this.LJ = i;
        this.LJI = str3;
    }
}
