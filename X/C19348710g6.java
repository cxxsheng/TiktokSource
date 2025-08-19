package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

@Deprecated(message = "此类后续不再维护，后续使用PandaFragmentData来获取页面参数")
/* renamed from: X.10g6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19348710g6 {
    public String LIZ;
    public Aweme LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public int LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public boolean LJJIFFI;
    public String LJJII;
    public String LJJIII;
    public int LJJIIJ;
    public int LJJIIJZLJL;
    public int LJJIIZ;
    public String LJJIIZI;
    public String LJJIJ;
    public String LJJIJIIJIL;
    public String LJJIJIL;
    public String LJJIJLIJ;
    public int LJJIL;
    public String LJJIZ;
    public String LJJJ;
    public boolean LJJJI;
    public String LJJJJIZL;
    public String LJJJJJ;
    public String LJJJJJL;
    public int LJJJJL;
    public int LJJJJLL;
    public int LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public boolean LJJJLL;
    public int LJJJLZIJ;
    public String LJJJZ;
    public boolean LJJL;
    public boolean LJJLI;
    public String LJJLIIIIJ;
    public int LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public boolean LJJLIIIJJI;
    public String LJJLIIIJJIZ;
    public String LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public String LJJLIIIJLLLLLLLZ;
    public String LJJLIL;
    public String LJJLJ;
    public String LJJLJLI;
    public User LJJLL;
    public String LJJZ;
    public String LJJZZI;
    public String LJJZZIII;
    public String LJL;
    public String LJLI;
    public boolean LJLIIL;
    public AnonymousClass0347 LJLIL;
    public Bundle LJLILLLLZI;
    public String LJLJI;
    public String LJLJJI;
    public String LJLJJL;
    public boolean LJLJJLL;
    public String LJLJL;
    public String LJII = "other_places";
    public boolean LJIILIIL = true;
    public String LJJIJIIJI = "";
    public String LJJIJL = "0";
    public String LJJJIL = "";
    public int LJJJJ = -1;
    public int LJJJJI = -1;
    public String LJJJJLI = "";
    public int LJJLIIJ = -1;
    public int LJLIIIL = -1;
    public int LJLJLJ = -1;
    public String LJLJLLL = "";

    public final InterfaceC1067450dm8 LIZ() {
        AnonymousClass0347 anonymousClass0347 = this.LJLIL;
        if (anonymousClass0347 == null) {
            return C1079320e5H.LIZIZ(AppMonitor.INSTANCE.getCurrentActivity(), this.LJFF, this.LIZJ);
        }
        return anonymousClass0347;
    }

    public final void LIZIZ(Aweme aweme) {
        this.LIZIZ = aweme;
        if (aweme != null && aweme.getAwemeType() != this.LIZLLL) {
            this.LIZLLL = aweme.getAwemeType();
        }
    }

    /* JADX WARN: Type inference failed for: r0v166, types: [T, kotlin.Unit] */
    public final void LIZJ(Bundle bundle) {
        boolean z;
        boolean z2;
        int i;
        this.LJLILLLLZI = bundle;
        if (bundle != null) {
            String string = bundle.getString("uid", bundle.getString("user_id_from_save_instance", ""));
            if (!TextUtils.isEmpty(string)) {
                this.LJJIIZI = string;
            }
            String string2 = bundle.getString("sec_user_id", bundle.getString("sec_user_id_from_save_instance", ""));
            if (!TextUtils.isEmpty(string2)) {
                this.LJJIJ = string2;
            }
            this.LIZ = bundle.getString("profile_from", "");
            this.LIZLLL = bundle.getInt("extra_aweme_type");
            this.LJ = bundle.getString("unread_list");
            this.LJJII = bundle.getString("previous_page", "");
            this.LJIJ = bundle.getString("enter_from");
            this.LJJ = bundle.getString("from_stranger_box");
            TextUtils.equals(this.LIZ, "feed_detail");
            this.LJIL = bundle.getString("enter_method", this.LJIL);
            this.LJJIJIIJIL = bundle.getString("enter_method");
            this.LJJIJIL = bundle.getString("conversation_id");
            String string3 = bundle.getString("last_room_live_matrix_id", "0");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            this.LJJIJL = string3;
            if (bundle.getInt("need_track_compare_recommend_reason", 0) == 1) {
                z = true;
            } else {
                z = false;
            }
            this.LJJLI = z;
            this.LJJLIIIIJ = bundle.getString("previous_recommend_reason", "");
            this.LJJLIIIJ = bundle.getInt("is_from_phone_number", 0);
            this.LJJLIIIJILLIZJL = bundle.getString("recommend_from_type", "");
            this.LJIJI = bundle.getInt("is_prop_creator", 0);
            this.LJLI = bundle.getString("notice_id", "");
            this.LJLIIIL = bundle.getInt("notice_position", -1);
            if (!StringUtils.isEmpty(bundle.getString("from_discover", ""))) {
                this.LJFF = bundle.getString("from_discover", this.LJFF);
            }
            if (!TextUtils.isEmpty(this.LJIJ)) {
                this.LJFF = this.LJIJ;
            }
            this.LJJIII = bundle.getString("enter_from_request_id");
            try {
                String string4 = bundle.getString("log_pb");
                if (string4 == null) {
                    string4 = "{}";
                }
                Object objFromJson = GsonUtil.fromJson(string4, (Class<Object>) LogPbBean.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                LogPbBean logPbBean = (LogPbBean) objFromJson;
                if (!TextUtils.isEmpty(logPbBean.getImprId())) {
                    C1972707hK.LIZ.LJII(logPbBean, logPbBean.getImprId());
                    this.LJJIII = logPbBean.getImprId();
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.dat.use67", "sebun", "org/json/JSONException", ProfileManager.VERSION);
            }
            String string5 = bundle.getString("extra_previous_page_position", this.LJII);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            this.LJII = string5;
            this.LJI = bundle.getString("extra_previous_page", this.LJI);
            this.LJIIZILJ = bundle.getString("poi_id");
            this.LJIJJ = bundle.getString("enter_from", "");
            this.LJJJJL = bundle.getInt("from_recommend_card", 0);
            String string6 = bundle.getString("mate_card_type", "");
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            this.LJJJJLI = string6;
            this.LJJJJLL = bundle.getInt("strategy_from_recommend_card", 0);
            this.LJJJJZ = bundle.getInt("rec_user_card_show_method", 0);
            this.LJJJLZIJ = bundle.getInt("impl_order_from_recommend_card", -1);
            this.LJJJZ = bundle.getString("previous_recommend_reason", "");
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            if (bundle.getInt("from_recommend_card", 0) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.LJJJI = z2;
            String string7 = bundle.getString("last_previous_page", "");
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            this.LJJJIL = string7;
            if (-1 != bundle.getInt("from_pre", -1)) {
                i = bundle.getInt("from_pre", -1);
            } else {
                i = bundle.getInt("follow_from_type_pre", -1);
            }
            this.LJJJJ = i;
            this.LJJJJI = bundle.getInt("follow_scene_from_type", -1);
            this.LIZJ = bundle.getString("id", "");
            if (bundle.getBoolean("need_fetch_aweme_by_aid", false)) {
                LIZIZ(AwemeService.LJIJI().getAwemeById(this.LIZJ));
            }
            this.LJJI = bundle.getString("card_type", "");
            if (bundle.getBoolean("from_rec_large_card", false)) {
                this.LJJI = "big_card";
            }
            this.LJJIFFI = bundle.getBoolean("is_next_card", false);
            this.LJJJJIZL = bundle.getString("gd_label");
            this.LJJJJJ = bundle.getString("push_id");
            this.LJIIIZ = bundle.getString("request_id", "");
            this.LJIIJ = bundle.getString("room_id", "");
            this.LJIIJJI = bundle.getString("room_owner_id", "");
            this.LJIIL = bundle.getString("user_type", "");
            this.LJJJJZI = bundle.getString("is_vs", "0");
            this.LJJJLIIL = bundle.getString("vs_follow_from_component", "");
            this.LJIILIIL = bundle.getBoolean("isFromFeed", true);
            String string8 = bundle.getString("scene_id", "");
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            this.LJJIJIIJI = string8;
            this.LJJJLL = !Intrinsics.areEqual("", bundle.getString("user_label_text", ""));
            this.LJJJJJL = bundle.getString("msg_id");
            this.LJJIL = bundle.getInt("extra_follow_from_familiar_path", 0);
            this.LJJLIIIJJI = bundle.getBoolean("is_notify_miniapp_follow_status");
            this.LJJLIIIJLLLLLLLZ = bundle.getString("unique_id", "");
            this.LJJLIIJ = bundle.getInt("prefer_profile_tab_type", -1);
            this.LJJLIIIJLJLI = bundle.getString("chat_type", "");
            this.LJJLIIIJJIZ = bundle.getString("group_type", "");
            this.LJJLIIIJL = bundle.getString("group_category", "0");
            this.LJJLIL = bundle.getString("account_type", "");
            this.LJJJ = bundle.getString("second_tab", null);
            this.LJLJI = bundle.getString("jump_aweme_id", null);
            this.LJLJJI = bundle.getString("jump_aweme_id_type", null);
            this.LJLJJL = bundle.getString("from_page", null);
            this.LJJLJ = bundle.getString("previous_page_position", null);
            this.LJJLJLI = bundle.getString("second_previous_page", null);
            this.LJJZ = bundle.getString("message_fans_from", null);
            this.LJJZZI = bundle.getString("message_fans_from_pre", null);
            this.LJJIZ = bundle.getString("ecom_extra_param", null);
            this.LJJZZIII = bundle.getString("im_share_user_source", null);
            this.LJL = bundle.getString("is_from_share_card", null);
            this.LJLJL = bundle.getString("mob_report", null);
            this.LJLJLJ = bundle.getInt("following_list_sort_type", 0);
            String string9 = bundle.getString("track_node");
            if (!TextUtils.isEmpty(string9)) {
                this.LJLIL = new AnonymousClass0347(string9);
            }
            String string10 = bundle.getString("ticker_icon_type", "");
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            this.LJLJLLL = string10;
            this.LJJL = bundle.getBoolean("from_maessage_from_familiar", false);
        }
    }
}
