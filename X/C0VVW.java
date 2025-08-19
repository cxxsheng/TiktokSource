package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VVW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VVW {
    public static final C0VVW LJIIIZ = new C0VVW("0", "", "", "", "", -1, 0, false, 0);

    @SerializedName("uid")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("sec_uid")
    public String LIZJ;

    @SerializedName("short_id")
    public String LIZLLL;

    @SerializedName("nickname")
    public String LJ;

    @SerializedName("user_mode")
    public int LJFF;

    @SerializedName("user_period")
    public int LJI;

    @SerializedName("show_image_bubble")
    public boolean LJII;

    @SerializedName("wx_tag")
    public int LJIIIIZZ;

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LJI;
    }

    public final int LJI() {
        return this.LJIIIIZZ;
    }

    public C0VVW() {
        this("0", "", "", "", "", -1, 0, false, 0);
    }

    public C0VVW(String uid, String name, String secUid, String shortId, String nickname, int i, int i2, boolean z, int i3) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(shortId, "shortId");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        this.LIZ = uid;
        this.LIZIZ = name;
        this.LIZJ = secUid;
        this.LIZLLL = shortId;
        this.LJ = nickname;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = z;
        this.LJIIIIZZ = i3;
    }
}
