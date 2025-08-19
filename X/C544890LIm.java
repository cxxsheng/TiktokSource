package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.0LIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544890LIm {
    public static final List<Integer> LJJ = Arrays.asList(99, 10, 1);

    @SerializedName("invite_type")
    public int LIZ;

    @SerializedName("share_version")
    public int LIZIZ;

    @SerializedName("user_open_id")
    public String LIZJ;

    @SerializedName("invitee_open_id")
    public String LIZLLL;

    @SerializedName("schema")
    public String LJ;

    @SerializedName("download_schema")
    public String LJFF;

    @SerializedName("room_id")
    public String LJI;

    @SerializedName(Constants.APP_ID)
    public int LJII;

    @SerializedName("game_name")
    public String LJIIIIZZ;

    @SerializedName("cover_img")
    public String LJIIIZ;

    @SerializedName("room_state")
    public int LJIIJ;

    @SerializedName("room_total_num")
    public int LJIIJJI;

    @SerializedName("room_cur_num")
    public int LJIIL;

    @SerializedName("link_id")
    public String LJIILIIL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJIILJJIL;

    @SerializedName("user_tag")
    public String LJIILL;

    @SerializedName("user_name")
    public String LJIILLIIL;

    @SerializedName("user_rank")
    public String LJIIZILJ;

    @SerializedName("room_info")
    public String LJIJ;

    @SerializedName("title_hint")
    public String LJIJI;

    @SerializedName("download_title_hint")
    public String LJIJJ;

    @SerializedName("room_type")
    public String LJIJJLI;

    @SerializedName("im_card_data")
    public String LJIL;

    public final String LIZ() {
        return this.LJIJJ;
    }

    public final String LIZIZ() {
        return this.LJIJ;
    }

    public final String LIZJ() {
        return this.LJIJI;
    }

    public final String LIZLLL() {
        return this.LJIILLIIL;
    }

    public final String LJ() {
        return this.LJIIZILJ;
    }

    public final String LJFF() {
        return this.LJIILL;
    }
}
