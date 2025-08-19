package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.AdditionalInfo;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DanmakuInfo;
import com.ss.android.ugc.aweme.socialnotice.bean.DeleteState;
import com.ss.android.ugc.aweme.socialnotice.bean.GeneralCoverType;
import com.ss.android.ugc.aweme.socialnotice.bean.ImageUrlsStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.InteractiveTitleStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeActionBarStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.ThanksDiggInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

/* renamed from: X.1Cin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242301Cin implements C14GB {

    @SerializedName("content_offset")
    public int B;

    @SerializedName("action_info")
    public C20717215vL C;

    @SerializedName("option_info")
    public C2242871Cji D;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public CommentNotice E;

    @SerializedName("danmaku_info")
    public DanmakuInfo F;

    @SerializedName("lite_interaction")
    public int G;

    @SerializedName("lite_interaction_info")
    public C2241311ChC H;

    @SerializedName("thanks_digg_info")
    public ThanksDiggInfo I;

    /* renamed from: J, reason: collision with root package name */
    @SerializedName("hotsoon_flame")
    public C2242841Cjf f4648J;

    @SerializedName("supplement")
    public String K;

    @SerializedName("content_resource")
    public C2242291Cim L;

    @SerializedName("content_text_formats")
    public List<C2242761CjX> M;

    @SerializedName("action_bars")
    public List<NoticeActionBarStruct> N;

    /* renamed from: O, reason: collision with root package name */
    @SerializedName("sub_content")
    public C883050Ydo f4649O;

    @SerializedName("additional_info")
    public AdditionalInfo P;

    @SerializedName("general_button")
    public C783020Ugr Q;

    @SerializedName("show_arrow")
    public boolean R;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public InteractiveTitleStruct b;

    @SerializedName("author")
    public String c;

    @SerializedName("sub_type")
    public int d;

    @SerializedName("from_user")
    public List<? extends User> e;

    @SerializedName("image_url")
    public UrlModel f;

    @SerializedName("image_urls_struct")
    public ImageUrlsStruct g;

    @SerializedName("avatar_url")
    public UrlModel h;

    @SerializedName("avatar_type")
    public int i;

    @SerializedName("type_url")
    public UrlModel j;

    @SerializedName("label_list")
    public List<C2242211Cie> k;

    @SerializedName("label_text")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("label_type")
    public int f4650m;

    @SerializedName("aweme")
    public Aweme n;

    @SerializedName("avatar_schema")
    public String o;

    @SerializedName("cell_schema")
    public String p;

    @SerializedName("sub_content_schema")
    public String q;

    @SerializedName("cover_schema")
    public String r;

    @SerializedName("normal_mob_params")
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public transient Map<String, ? extends Map<String, String>> f4651t;

    @SerializedName("notice_disable_type")
    public int u;

    @SerializedName("notice_disable_text")
    public String v;

    @SerializedName("dynamic_schema")
    public String w;

    @SerializedName("button")
    public C784430Uj8 x;

    @SerializedName("uniq_type")
    public String y;

    @SerializedName("cover_type")
    public int z = GeneralCoverType.TYPE_IMAGE.getType();

    @SerializedName("is_deleted")
    public int A = DeleteState.UNDELETED.getValue();

    @Override // X.C14GB
    public final String getLabelTracking() {
        return "";
    }

    public final List<NoticeActionBarStruct> LIZ() {
        return this.N;
    }

    public final C20717215vL LIZIZ() {
        return this.C;
    }

    public final AdditionalInfo LIZJ() {
        return this.P;
    }

    public final String LIZLLL() {
        return this.c;
    }

    public final String LJ() {
        return this.o;
    }

    public final int LJFF() {
        return this.i;
    }

    public final UrlModel LJI() {
        return this.h;
    }

    public final C784430Uj8 LJII() {
        return this.x;
    }

    public final String LJIIIIZZ() {
        return this.p;
    }

    public final CommentNotice LJIIIZ() {
        return this.E;
    }

    public final String LJIIJ() {
        return this.a;
    }

    public final int LJIIJJI() {
        return this.B;
    }

    public final C2242291Cim LJIIL() {
        return this.L;
    }

    public final List<C2242761CjX> LJIILIIL() {
        return this.M;
    }

    public final String LJIILJJIL() {
        return this.r;
    }

    public final int LJIILL() {
        return this.z;
    }

    public final DanmakuInfo LJIILLIIL() {
        return this.F;
    }

    public final int LJIIZILJ() {
        return this.u;
    }

    public final C2242841Cjf LJIJ() {
        return this.f4648J;
    }

    public final C783020Ugr LJIJI() {
        return this.Q;
    }

    public final UrlModel LJIJJ() {
        return this.f;
    }

    public final ImageUrlsStruct LJIJJLI() {
        return this.g;
    }

    public final List<C2242211Cie> LJIL() {
        return this.k;
    }

    public final C2241311ChC LJJ() {
        return this.H;
    }

    public final int LJJI() {
        return this.G;
    }

    public final String LJJIFFI() {
        return this.s;
    }

    public final C2242871Cji LJJII() {
        return this.D;
    }

    public final boolean LJJIII() {
        return this.R;
    }

    public final C883050Ydo LJJIIJ() {
        return this.f4649O;
    }

    public final String LJJIIJZLJL() {
        return this.q;
    }

    public final int LJJIIZ() {
        return this.d;
    }

    public final String LJJIIZI() {
        return this.K;
    }

    public final ThanksDiggInfo LJJIJ() {
        return this.I;
    }

    public final InteractiveTitleStruct LJJIJIIJI() {
        return this.b;
    }

    public final UrlModel LJJIJIIJIL() {
        return this.j;
    }

    public final String LJJIJIL() {
        return this.y;
    }

    public final List<User> LJJIJL() {
        return this.e;
    }

    @Override // X.C14GB
    public final Aweme getAweme() {
        return this.n;
    }

    @Override // X.C14GB
    public final String getLabelText() {
        return this.l;
    }

    @Override // X.C14GB
    public final int getLabelType() {
        return this.f4650m;
    }

    public final boolean LJJIJLIJ() {
        if (this.A == DeleteState.DELETED.getValue()) {
            return true;
        }
        return false;
    }

    @Override // X.C14GB
    public final User getUser() {
        boolean z;
        List<? extends User> list;
        List<? extends User> list2 = this.e;
        if (list2 != null && !list2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z || (list = this.e) == null) {
            return null;
        }
        return list.get(0);
    }
}
