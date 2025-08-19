package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801500VPl {
    public static final /* synthetic */ int LJIILLIIL = 0;

    @SerializedName("uid")
    public final String LIZ;

    @SerializedName("short_id")
    public final String LIZIZ;

    @SerializedName("unique_id")
    public final String LIZJ;

    @SerializedName("nickname")
    public String LIZLLL;

    @SerializedName("avatar_url")
    public String LJ;

    @SerializedName("sec_uid")
    public final String LJFF;

    @SerializedName(Constants.APP_ID)
    public final long LJI;

    @SerializedName("assist_register")
    public Boolean LJII;

    @SerializedName("is_login")
    public boolean LJIIIIZZ;

    @SerializedName("login_token")
    public final String LJIIIZ;

    @SerializedName("passport_enterprise_user_type")
    public final int LJIIJ;

    @SerializedName("business_identity_name")
    public final String LJIIJJI;

    @SerializedName("vcd_account_uid")
    public String LJIIL;

    @SerializedName("relation_uid")
    public String LJIILIIL;
    public transient boolean LJIILJJIL;
    public transient boolean LJIILL;

    public final void LJIILL() {
        this.LJIIIIZZ = false;
    }

    public final long LIZ() {
        return this.LJI;
    }

    public final Boolean LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJIIJJI;
    }

    public final int LJ() {
        return this.LJIIJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJIILIIL;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final String LJIIIZ() {
        return this.LIZ;
    }

    public final String LJIIJ() {
        return this.LJIIL;
    }

    public final boolean LJIIL() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIJJI() {
        if (this.LJI == 1112) {
            return true;
        }
        return false;
    }

    public C801500VPl() {
        this("", "", "", "", "", "", AppContextManager.INSTANCE.getAppId(), null, true, "", 0, "", null, null);
    }

    public final void LJIILIIL(Boolean bool) {
        this.LJII = bool;
    }

    public final void LJIIZILJ(String str) {
        this.LJIILIIL = str;
    }

    public final void LJIJ(String str) {
        this.LJIIL = str;
    }

    public final void LJIILJJIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }

    public final void LJIILLIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public C801500VPl(String uid, String shortId, String uniqueId, String nickname, String avatarUrl, String secUid, long j, Boolean bool, boolean z, String token, int i, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(shortId, "shortId");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(token, "token");
        this.LIZ = uid;
        this.LIZIZ = shortId;
        this.LIZJ = uniqueId;
        this.LIZLLL = nickname;
        this.LJ = avatarUrl;
        this.LJFF = secUid;
        this.LJI = j;
        this.LJII = bool;
        this.LJIIIIZZ = z;
        this.LJIIIZ = token;
        this.LJIIJ = i;
        this.LJIIJJI = str;
        this.LJIIL = str2;
        this.LJIILIIL = str3;
    }
}
