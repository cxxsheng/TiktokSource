package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.074O, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C074O {

    @SerializedName("reported_user_id")
    public long LIZ;

    @SerializedName("reported_sec_user_id")
    public String LIZIZ;

    @SerializedName("reported_comment")
    public String LIZJ;

    @SerializedName("msg_id")
    public long LIZLLL;

    @SerializedName("agree_msg_id")
    public long LJ;

    @SerializedName("type")
    public int LJFF;

    public C074O() {
    }

    public C074O(String str, String str2, long j, int i, long j2, String str3) {
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = j;
        this.LJFF = i;
        this.LJ = j2;
    }

    public C074O(long j, String str, long j2, int i, long j3, String str2) {
        this.LIZ = j;
        this.LIZJ = str;
        this.LIZLLL = j2;
        this.LJFF = i;
        this.LJ = j3;
    }
}
