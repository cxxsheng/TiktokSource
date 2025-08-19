package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.announce.RedPacket;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;

/* renamed from: X.0agf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948740agf {

    @SerializedName("nick_name")
    public final String LIZ;

    @SerializedName("avatar")
    public final IImageModel LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZJ;

    @SerializedName("release_time")
    public final Long LIZLLL;

    @SerializedName("is_subscribed")
    public final Boolean LJ;

    @SerializedName("subscribe_count")
    public final Long LJFF;

    @SerializedName("audit_status")
    public final Long LJI;

    @SerializedName("scheduled_time_text")
    public final String LJII;

    @SerializedName("id")
    public final Long LJIIIIZZ;

    @SerializedName("switch")
    public final Boolean LJIIIZ;

    @SerializedName("subscribe_user_avatar")
    public final ArrayList<IImageModel> LJIIJ;

    @SerializedName("user_avatar")
    public final IImageModel LJIIJJI;

    @SerializedName("type")
    public final Integer LJIIL;

    @SerializedName("product_info")
    public final C947830afC LJIILIIL;

    @SerializedName("id_str")
    public final String LJIILJJIL;

    @SerializedName("ban_status")
    public final Long LJIILL;

    @SerializedName("ban_finish_time")
    public final Long LJIILLIIL;

    @SerializedName("scheduled_time")
    public final Integer LJIIZILJ;

    @SerializedName("scheduled_date")
    public final Integer LJIJ;

    @SerializedName("scheduled_weekdays")
    public final ArrayList<Integer> LJIJI;

    @SerializedName("ban_type")
    public final Integer LJIJJ;

    @SerializedName("bind_item_count")
    public final Long LJIJJLI;

    @SerializedName("subscribe_count_str")
    public final String LJIL;

    @SerializedName("faction_broker_id")
    public final Long LJJ;

    @SerializedName("faction_broker_id_str")
    public final String LJJI;

    @SerializedName("hint")
    public final C948560agN LJJIFFI;

    @SerializedName("expire_time")
    public final Long LJJII;

    @SerializedName("red_packets")
    public final ArrayList<RedPacket> LJJIII;

    public final Long LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJJI;
    }

    public final C948560agN LIZLLL() {
        return this.LJJIFFI;
    }

    public final Long LJ() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LJIILJJIL;
    }

    public final C947830afC LJI() {
        return this.LJIILIIL;
    }

    public final ArrayList<RedPacket> LJII() {
        return this.LJJIII;
    }

    public final Long LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final Integer LJIIIZ() {
        return this.LJIJ;
    }

    public final Integer LJIIJ() {
        return this.LJIIZILJ;
    }

    public final String LJIIJJI() {
        return this.LJII;
    }

    public final ArrayList<Integer> LJIIL() {
        return this.LJIJI;
    }

    public final Long LJIILIIL() {
        return this.LJFF;
    }

    public final String LJIILJJIL() {
        return this.LJIL;
    }

    public final Integer LJIILL() {
        return this.LJIIL;
    }

    public final Boolean LJIILLIIL() {
        return this.LJ;
    }

    public C948740agf() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C948740agf(String str, IImageModel iImageModel, String str2, Long l, Boolean bool, Long l2, Long l3, String str3, Long l4, Boolean bool2, ArrayList<IImageModel> arrayList, IImageModel iImageModel2, Integer num, C947830afC c947830afC, String str4, Long l5, Long l6, Integer num2, Integer num3, ArrayList<Integer> arrayList2, Integer num4, Long l7, String str5, Long l8, String str6, C948560agN c948560agN, Long l9, ArrayList<RedPacket> arrayList3) {
        this.LIZ = str;
        this.LIZIZ = iImageModel;
        this.LIZJ = str2;
        this.LIZLLL = l;
        this.LJ = bool;
        this.LJFF = l2;
        this.LJI = l3;
        this.LJII = str3;
        this.LJIIIIZZ = l4;
        this.LJIIIZ = bool2;
        this.LJIIJ = arrayList;
        this.LJIIJJI = iImageModel2;
        this.LJIIL = num;
        this.LJIILIIL = c947830afC;
        this.LJIILJJIL = str4;
        this.LJIILL = l5;
        this.LJIILLIIL = l6;
        this.LJIIZILJ = num2;
        this.LJIJ = num3;
        this.LJIJI = arrayList2;
        this.LJIJJ = num4;
        this.LJIJJLI = l7;
        this.LJIL = str5;
        this.LJJ = l8;
        this.LJJI = str6;
        this.LJJIFFI = c948560agN;
        this.LJJII = l9;
        this.LJJIII = arrayList3;
    }
}
