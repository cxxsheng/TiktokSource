package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1Cht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241741Cht {
    public final Map<String, String> LIZ = new HashMap();
    public String LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public long LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public int LJIIJJI;
    public LogPbBean LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public boolean LJIILL;
    public int LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public int LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public Long LJJ;
    public String LJJI;
    public String LJJIFFI;
    public String LJJII;
    public String LJJIII;
    public String LJJIIJ;
    public Map<String, String> LJJIIJZLJL;
    public String LJJIIZ;
    public String LJJIIZI;
    public int LJJIJ;
    public int LJJIJIIJI;
    public int LJJIJIIJIL;
    public int LJJIJIL;
    public boolean LJJIJL;
    public int LJJIJLIJ;
    public int LJJIL;
    public int LJJIZ;
    public int LJJJ;
    public String LJJJI;
    public String LJJJIL;
    public boolean LJJJJ;

    public final void LIZLLL() {
        LIZJ();
        if (TextUtils.equals((CharSequence) ((HashMap) this.LIZ).get("enter_from"), "personal_homepage_notification_page")) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_notification_message_inner_message", this.LIZ, "com.ss.android.ugc.aweme.socialnotice.event.NotificationEvent", "com.ss.android.ugc.aweme.socialnotice.event.NotificationEvent", "post", "()V", "0");
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_message_inner_message", this.LIZ, "com.ss.android.ugc.aweme.socialnotice.event.NotificationEvent", "com.ss.android.ugc.aweme.socialnotice.event.NotificationEvent", "post", "()V", "0");
        }
    }

    public final void LIZJ() {
        LIZIZ("action_type", this.LIZIZ);
        LIZIZ("event_type", this.LIZIZ);
        LIZIZ("account_type", this.LIZJ);
        LIZIZ("client_order", String.valueOf(this.LIZLLL));
        LIZIZ("notice_type", this.LJ);
        LIZIZ("notification_type", this.LJFF);
        LIZIZ("message_time", String.valueOf(this.LJII));
        if (!StringUtils.isEmpty(this.LJIIIIZZ)) {
            LIZIZ("from_user_id", this.LJIIIIZZ);
        }
        LIZIZ("from_item", this.LJIIIZ);
        LIZIZ("from_item_id", this.LJIIJ);
        LIZIZ("is_together", String.valueOf(this.LJIIJJI));
        LIZIZ("is_read", String.valueOf(this.LJIJJ));
        LIZIZ("enter_from", this.LJIIZILJ);
        LIZIZ("fresh_tag", this.LJIJJLI);
        LIZIZ("is_mask", null);
        LIZIZ("type", String.valueOf(this.LJJIJLIJ));
        LIZIZ("item_type", this.LJJJI);
        C205139158s.LIZIZ.LJJIII().LIZLLL();
        LIZIZ("follow_post", String.valueOf(this.LJJIZ));
        int i = this.LJJIL;
        if (i > 0) {
            LIZIZ("subtype", String.valueOf(i));
        }
        if (!TextUtils.isEmpty(this.LJIILJJIL)) {
            LIZIZ("scene_id", this.LJIILJJIL);
        }
        if (!TextUtils.isEmpty(this.LJIJ)) {
            LIZIZ("tab_name", this.LJIJ);
        }
        if (!TextUtils.isEmpty(this.LJIILIIL)) {
            LIZIZ("timeline", this.LJIILIIL);
        }
        if (!TextUtils.isEmpty(this.LJI)) {
            LIZIZ("follow_button", this.LJI);
        }
        if (!TextUtils.isEmpty(this.LJIJI)) {
            LIZIZ("explain_relation", this.LJIJI);
        }
        if (this.LJIIL != null) {
            LIZIZ("log_pb", GsonProtectorUtils.toJson(new Gson(), this.LJIIL));
        }
        if (!TextUtils.isEmpty(this.LJIL)) {
            LIZIZ("profile_visitor_status", this.LJIL);
        }
        if (!TextUtils.isEmpty(this.LJJIFFI)) {
            LIZIZ("gather_num", this.LJJIFFI);
        }
        if (!TextUtils.isEmpty(this.LJJI)) {
            LIZIZ("gather_type", this.LJJI);
        }
        String str = "0";
        if (this.LJJJJ) {
            LIZIZ("is_raised", ProfileManager.VERSION);
        } else {
            LIZIZ("is_raised", "0");
        }
        Long l = this.LJJ;
        if (l != null) {
            LIZIZ("group_id", l.toString());
        }
        if (this.LJJJ != 0) {
            LIZIZ("if_publish_push", ProfileManager.VERSION);
        }
        String str2 = this.LJJIIJ;
        if (str2 != null) {
            LIZIZ("item_id", str2);
        }
        if (!TextUtils.isEmpty(this.LJJII)) {
            LIZIZ("time_period", this.LJJII);
        }
        if (!TextUtils.isEmpty(this.LJJIIZ)) {
            LIZIZ("previous_page", this.LJJIIZ);
        }
        if (!TextUtils.isEmpty(this.LJJIII)) {
            LIZIZ("rule_id", this.LJJIII);
        }
        if (!TextUtils.isEmpty(this.LJJJIL)) {
            LIZIZ("comment_id", this.LJJJIL);
        }
        Map<String, String> map = this.LJJIIJZLJL;
        if (map != null) {
            try {
                for (Map.Entry entry : ((HashMap) map).entrySet()) {
                    if (entry != null) {
                        LIZIZ((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ev.not36", "bup", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (this.LJJIJL) {
            C205139158s.LIZIZ.LJJIII().LIZ();
            LIZIZ("is_fans_from_contact", ProfileManager.VERSION);
        }
        if (this.LJIILL) {
            str = ProfileManager.VERSION;
        }
        LIZIZ("is_publish_at", str);
        LIZIZ("relation_tag", String.valueOf(this.LJIILLIIL));
        LIZIZ("fans_num_5000", this.LJJIIZI);
        C205139158s c205139158s = C205139158s.LIZIZ;
        c205139158s.LJJIII().LJIIIIZZ();
        LIZIZ("is_loyal_fans", String.valueOf(this.LJJIJ));
        c205139158s.LJJIII().LJIIIZ();
        LIZIZ("is_live_fans", String.valueOf(this.LJJIJIIJI));
        c205139158s.LJJIII().LJ();
        LIZIZ("is_live_member", String.valueOf(this.LJJIJIIJIL));
        c205139158s.LJJIII().LJI();
        LIZIZ("is_shopping_member", String.valueOf(this.LJJIJIL));
    }

    public final void LIZ(Map map) {
        if (map != null && !map.isEmpty()) {
            if (this.LJJIIJZLJL == null) {
                this.LJJIIJZLJL = new HashMap(map.size());
            }
            ((HashMap) this.LJJIIJZLJL).putAll(map);
        }
    }

    public final void LIZIZ(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            ((HashMap) this.LIZ).put(str, str2);
        }
    }
}
