package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1EJL, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EJL {

    @SerializedName("err_msg")
    public String LIZIZ;

    @SerializedName("is_private")
    public boolean LIZJ;

    @SerializedName("max_cursor")
    public long LIZLLL;

    @SerializedName("min_cursor")
    public long LJ;

    @SerializedName("is_show_tips")
    public boolean LJII;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LJIIIIZZ;

    @SerializedName("tips")
    public String LJIIIZ;

    @SerializedName("filter_video")
    public List<C0BOG> LJIIL;

    @SerializedName("err_no")
    public int LIZ = -1;

    @SerializedName("has_more")
    public boolean LJFF = true;

    @SerializedName("video_list")
    public List<C0BOG> LJI = new ArrayList();

    @SerializedName("can_selected")
    public Boolean LJIIJ = Boolean.TRUE;

    @SerializedName("custom_max_video_count")
    public int LJIIJJI = 6;

    public final Boolean LIZ() {
        return this.LJIIJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final List<C0BOG> LIZLLL() {
        return this.LJIIL;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LJIIJJI;
    }

    public final List<C0BOG> LJII() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final String LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIJ() {
        return this.LIZJ;
    }

    public final boolean LJIIJJI() {
        return this.LJII;
    }
}
