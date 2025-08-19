package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.1AVr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184761AVr {

    @SerializedName("user_info")
    public final User LIZ;

    @SerializedName("uid")
    public final long LIZIZ;

    @SerializedName("avatar_url")
    public final String LIZJ;

    @SerializedName("nick_name")
    public final String LIZLLL;

    @SerializedName("jump_link")
    public final String LJ;

    @SerializedName("direct_msg_link")
    public final String LJFF;

    @SerializedName("process_status")
    public int LJI;

    @SerializedName("follow_status")
    public int LJII;

    @SerializedName("desc")
    public final String LJIIIIZZ;

    @SerializedName("req_id")
    public final String LJIIIZ;

    @SerializedName("msg_status")
    public int LJIIJ;

    public final void LJII() {
        this.LJIIJ = 2;
    }

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    public final int LIZIZ() {
        return this.LJII;
    }

    public final int LIZJ() {
        return this.LJIIJ;
    }

    public final String LIZLLL() {
        return this.LJIIIZ;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final User LJFF() {
        return this.LIZ;
    }

    public C2184761AVr() {
        this(null, 0L, "", "", "", "", 0, 0, null, null, 0);
    }

    public final void LJI(int i) {
        this.LJII = i;
    }

    public final void LJIIIIZZ(int i) {
        this.LJI = i;
    }

    public C2184761AVr(User user, long j, String str, String str2, String str3, String str4, int i, int i2, String str5, String str6, int i3) {
        this.LIZ = user;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = i3;
    }
}
