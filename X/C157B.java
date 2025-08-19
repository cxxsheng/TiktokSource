package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.notice.api.bean.MessageType;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.bean.StrangerNoticeMessage;
import com.ss.android.ugc.aweme.notification.sidebar.SceneNoticeCount;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticePreloadConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.157B, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C157B extends C157C {

    @SerializedName("notify_group")
    public int LIZ;

    @SerializedName("count")
    public int LIZIZ;

    @SerializedName("msg_id")
    public String LIZJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public StrangerNoticeMessage LIZLLL;

    @SerializedName("type")
    public int LJ;

    @SerializedName("author_id")
    public long LJFF;

    @SerializedName("item_id")
    public long LJI;

    @SerializedName("push_type")
    public String LJII;

    @SerializedName("socket_extra")
    public String LJIIIIZZ;

    @SerializedName("feed_source_type")
    public String LJIIIZ;

    @SerializedName("need_req_social_count")
    public boolean LJIIJ;

    @SerializedName("group_id")
    public int LJIIJJI;

    @SerializedName("notice_id")
    public long LJIIL;

    @SerializedName("create_time")
    public long LJIILIIL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LJIILJJIL;

    @SerializedName("request_count")
    public boolean LJIILL = true;

    @SerializedName("back_up")
    public boolean LJIILLIIL = true;

    @SerializedName("push_time")
    public long LJIIZILJ;

    @SerializedName("notice_count")
    public List<NoticeCount> LJIJ;

    @SerializedName("notice_count_v2")
    public List<SceneNoticeCount> LJIJI;

    @SerializedName("template_count")
    public C037S LJIJJ;

    @SerializedName("clear")
    public int LJIJJLI;

    @SerializedName("notices")
    public List<C20461914vG> LJIL;

    @SerializedName("del_notice_type")
    public int LJJ;

    @SerializedName("preload")
    public NoticePreloadConfig LJJI;

    public final long LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJIIIZ;
    }

    public final int LIZJ() {
        return this.LJIIJJI;
    }

    public final long LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LJIIJ;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public final int LJII() {
        return this.LIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJ;
    }

    public final String LJIIIZ() {
        return this.LJII;
    }

    public final String LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final StrangerNoticeMessage LJIIJJI() {
        return this.LIZLLL;
    }

    public C157B() {
        this.msgType = MessageType.NOTICE;
    }
}
