package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.1AW2, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AW2 {

    @SerializedName("user_info")
    public final User LIZ;

    @SerializedName("follow_status")
    public int LIZIZ;

    @SerializedName("gift_desc")
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final User LIZIZ() {
        return this.LIZ;
    }

    public C1AW2() {
        this(null, -1, null, null, null, false);
    }

    public final void LIZJ(int i) {
        this.LIZIZ = i;
    }

    public C1AW2(User user, int i, String str, String str2, String str3, boolean z) {
        this.LIZ = user;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = z;
    }
}
