package X;

import com.bytedance.android.live.base.model.ad.AdExtra;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.follow.AnnouncementCard;

/* renamed from: X.0aS9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939740aS9 {

    @SerializedName("type")
    public long LIZ;

    @SerializedName("rid")
    public String LIZIZ;

    @SerializedName("data")
    public Room LIZJ;

    @SerializedName("scheduled_live")
    public C0IST LIZLLL;

    @SerializedName("is_pseudo_living")
    public boolean LJ;

    @SerializedName("live_status")
    public int LJFF;

    @SerializedName("user_info")
    public User LJI;

    @SerializedName("is_ad")
    public boolean LJII;

    @SerializedName("ad_extra")
    public AdExtra LJIIIIZZ;

    @SerializedName("skylight_biz_flag")
    public Long LJIIIZ;

    @SerializedName("announcement_card")
    public AnnouncementCard LJIIJ;
    public int LJIIJJI;
    public String LJIIL = "";

    public final AdExtra LIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Room LIZJ() {
        return this.LIZJ;
    }

    public final User LIZLLL() {
        return this.LJI;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LJII;
    }

    public final boolean LJI() {
        return this.LJ;
    }

    public final boolean LJIIIIZZ() {
        if (this.LIZ == 2) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        Long l = this.LJIIIZ;
        if (l != null && (l.longValue() & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIZ() {
        Long l = this.LJIIIZ;
        if (l != null && (l.longValue() & 1) != 0) {
            return true;
        }
        return false;
    }
}
