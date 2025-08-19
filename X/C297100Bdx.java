package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Bdx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297100Bdx extends AbstractC650230PVq {

    @SerializedName("hot")
    public final long LIZ;

    @SerializedName("rank")
    public final long LIZIZ;

    @SerializedName("rank_type")
    public final int LIZJ;

    @SerializedName("user")
    public final IBaseUser LIZLLL;

    @SerializedName("song_id")
    public final long LJ;

    @SerializedName("song_title")
    public final String LJFF;

    @SerializedName("contributor_count")
    public final long LJI;

    @SerializedName("start_time")
    public final long LJII;

    public final long LIZIZ() {
        return this.LJI;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final long LJII() {
        return this.LJII;
    }

    public final IBaseUser LJIIIIZZ() {
        return this.LIZLLL;
    }

    public C297100Bdx() {
        this(0L, 0L, 0, null, 0L, "", 0L, 0L);
    }

    public C297100Bdx(long j, long j2, int i, IBaseUser iBaseUser, long j3, String str, long j4, long j5) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = i;
        this.LIZLLL = iBaseUser;
        this.LJ = j3;
        this.LJFF = str;
        this.LJI = j4;
        this.LJII = j5;
    }
}
