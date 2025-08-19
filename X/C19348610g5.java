package X;

import Y.AObjectS196S0200000_28;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.experiment.ProfileFunctionAreaRefactorExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionFollowOther;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10g5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19348610g5 {
    public final C10TZ LIZ;
    public final C19348710g6 LIZIZ;
    public final C19290610Sf LIZJ;
    public final IFeedRawAdLogService LIZLLL = FeedRawAdLogServiceImpl.LJLLI();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0811  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0833  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0842  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x084f  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x09e5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02a8  */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.10TZ] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(java.lang.String r46, java.lang.String r47, java.lang.String r48, com.ss.android.ugc.aweme.profile.model.User r49, boolean r50) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19348610g5.LJIIJ(java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.profile.model.User, boolean):void");
    }

    public final boolean LJIIIZ() {
        int i = this.LIZIZ.LJJIL;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJJI() {
        return RelationService.INSTANCE.needMobFollowCardFromFamiliarVideo(this.LIZIZ.LIZIZ);
    }

    public final String LIZIZ() {
        if (this.LIZ.LJII() == null || this.LIZ.LJIIJJI() == null) {
            return "";
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZ.LJIIJJI());
    }

    public final boolean LJ() {
        C10TZ c10tz = this.LIZ;
        c10tz.getClass();
        if (ProfileFunctionAreaRefactorExperiment.LIZ()) {
            PandaHeaderFunctionFollowOther pandaHeaderFunctionFollowOther = (PandaHeaderFunctionFollowOther) c10tz.LIZLLL(PandaHeaderFunctionFollowOther.class);
            if (pandaHeaderFunctionFollowOther == null) {
                return false;
            }
            return pandaHeaderFunctionFollowOther.q;
        }
        C10ZO c10zo = (C10ZO) c10tz.LIZLLL(C10ZO.class);
        if (c10zo == null) {
            CrashlyticsWrapper.catchException(new RuntimeException("clickFollowBtn panda is null"));
            return false;
        }
        if (ProfileFunctionAreaRefactorExperiment.LIZ()) {
            return false;
        }
        return c10zo.h;
    }

    public final boolean LJFF() {
        if (TextUtils.equals(this.LIZIZ.LJII, "rec_user")) {
            if (TextUtils.equals(this.LIZIZ.LJI, "homepage_follow") || TextUtils.equals(this.LIZIZ.LJI, "homepage_hot")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJII() {
        Aweme aweme;
        C19348710g6 c19348710g6 = this.LIZIZ;
        if (c19348710g6.LJJJJL == 1 || TextUtils.equals(c19348710g6.LJI, "follow_card_push") || TextUtils.equals(this.LIZIZ.LJI, "follow_card_push_publish") || TextUtils.equals(this.LIZIZ.LJI, "homepage_familiar") || TextUtils.equals(this.LIZIZ.LJI, "personal_homepage_recommend") || (((aweme = this.LIZIZ.LIZIZ) != null && RelationService.INSTANCE.isRecUserBigCard(aweme)) || LJFF())) {
            return false;
        }
        return true;
    }

    public static boolean LJI(String str) {
        return TextUtils.equals(str, "relation_common_node_page");
    }

    public C19348610g5(C10TZ c10tz) {
        this.LIZ = c10tz;
        this.LIZIZ = c10tz.LJIJJ();
        this.LIZJ = c10tz.LJIILIIL();
    }

    public static boolean LIZJ(String str) {
        if (!TextUtils.equals(str, "find_friends") && !TextUtils.equals(str, "message_fans_private")) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(Aweme aweme) {
        if (aweme != null && aweme.getMobParams() != null && !TextUtils.isEmpty(aweme.getMobParams().get("gd_label")) && TextUtils.equals(aweme.getMobParams().get("is_outer_push"), ProfileManager.VERSION)) {
            return true;
        }
        return false;
    }

    public final boolean LJIIL(int i) {
        Aweme aweme;
        C19348710g6 c19348710g6;
        if (i == 0 || LJII() || (((aweme = this.LIZIZ.LIZIZ) != null && aweme.isFamiliar()) || LIZLLL(this.LIZIZ.LIZIZ) || (((c19348710g6 = this.LIZIZ) != null && c19348710g6.LJJJJLL == 1) || TextUtils.equals(c19348710g6.LJI, "personal_homepage_recommend") || LJFF()))) {
            return false;
        }
        return true;
    }

    public final boolean LJIILIIL(int i) {
        if (i == 1 && !TextUtils.isEmpty(this.LIZIZ.LJJJJJ) && !TextUtils.isEmpty(this.LIZIZ.LJJJJIZL) && TextUtils.equals(this.LIZIZ.LJJJJIZL, "click_push_offline_friends") && !TextUtils.isEmpty(this.LIZIZ.LJJIIZI) && !TextUtils.isEmpty(this.LIZIZ.LJJJJJ)) {
            return true;
        }
        return false;
    }

    public final void LJIIIIZZ(int i) throws JSONException {
        boolean z;
        boolean z2;
        int followerCount;
        Object obj;
        String str;
        if (i == 0 || LJII()) {
            return;
        }
        Aweme aweme = this.LIZIZ.LIZIZ;
        int i2 = 0;
        if ((aweme != null && aweme.isFamiliar()) || LIZLLL(this.LIZIZ.LIZIZ)) {
            return;
        }
        Aweme aweme2 = this.LIZIZ.LIZIZ;
        if (aweme2 != null && aweme2.isForwardAweme()) {
            z = true;
        } else {
            z = false;
        }
        C19348710g6 c19348710g6 = this.LIZIZ;
        User user = c19348710g6.LJJLL;
        try {
            if (c19348710g6.LJJJJLL != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2 && !TextUtils.equals(c19348710g6.LJI, "personal_homepage_recommend") && !LJFF()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("rec_uid", this.LIZIZ.LJJIIZI);
                jSONObject.put("to_user_id", this.LIZIZ.LJJIIZI);
                jSONObject.put("rec_reason", this.LIZIZ.LJJJZ);
                jSONObject.put("enter_from", "others_homepage");
                jSONObject.put("previous_page", this.LIZIZ.LJI);
                jSONObject.put("impr_id", this.LIZIZ.LJJIII);
                RelationService relationService = RelationService.INSTANCE;
                jSONObject.put("rec_user_type", relationService.recommendService().LJIIIIZZ(user));
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                jSONObject.put("log_pb", c882420Ycn.LIZIZ(this.LIZIZ.LJJIII));
                if (!z) {
                    if (!TextUtils.isEmpty(this.LIZIZ.LIZJ)) {
                        jSONObject.put("group_id", this.LIZIZ.LIZJ);
                        Aweme aweme3 = this.LIZIZ.LIZIZ;
                        if (aweme3 != null && relationService.isRecUserBigCard(aweme3)) {
                            jSONObject.put("card_type", "big_card");
                        } else {
                            jSONObject.put("card_type", "item");
                        }
                    } else if (!TextUtils.isEmpty(this.LIZIZ.LJJI)) {
                        jSONObject.put("card_type", this.LIZIZ.LJJI);
                    } else {
                        jSONObject.put("card_type", "card");
                    }
                } else {
                    jSONObject.put("card_type", UGCMonitor.TYPE_REPOST);
                }
                if (this.LIZIZ.LJJIFFI) {
                    jSONObject.put("is_next_card", ProfileManager.VERSION);
                }
                if (TextUtils.equals(this.LIZIZ.LJI, "homepage_familiar") || TextUtils.equals(this.LIZIZ.LJI, "message_fans_private")) {
                    jSONObject.put("log_pb", c882420Ycn.LIZIZ(this.LIZIZ.LJJIII));
                }
                AwemePaasTargetUtilsKt.call(new AObjectS196S0200000_28(this, jSONObject, 3));
                String str2 = this.LIZIZ.LJJJJJL;
                if (str2 != null) {
                    jSONObject.put("msg_id", str2);
                }
                Bundle bundle = this.LIZIZ.LJLILLLLZI;
                if (bundle != null) {
                    i2 = bundle.getInt("is_now");
                }
                jSONObject.put("is_now", i2);
                jSONObject.put("second_previous_page", this.LIZIZ.LJJLJLI);
                jSONObject.put("params_for_activity", "ug_activity");
                if (this.LIZIZ.LJJL) {
                    jSONObject.put("from_homepage_familiar", ProfileManager.VERSION);
                }
                Aweme aweme4 = this.LIZIZ.LIZIZ;
                if (aweme4 != null && aweme4.getMobParams() != null) {
                    jSONObject.put("card_type", this.LIZIZ.LIZIZ.getMobParams().get("is_from_share_reflow_rec_card"));
                    jSONObject.put("rec_reason", this.LIZIZ.LIZIZ.getMobParams().get("rec_card_rec_reason"));
                }
                User user2 = this.LIZIZ.LJJLL;
                if (user2 != null) {
                    if (user2.getFollowerStatus() == 1) {
                        str = "mutual";
                    } else {
                        str = "single";
                    }
                    jSONObject.put("follow_type", str);
                }
                C19349110gA c19349110gALIZ = C19316410at.LIZ(this.LIZJ);
                String str3 = "0";
                if (!c19349110gALIZ.LIZ()) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                jSONObject.put("new_story_show", obj);
                if (c19349110gALIZ.LIZIZ()) {
                    str3 = ProfileManager.VERSION;
                }
                jSONObject.put("item_show", str3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_from_card", jSONObject, "com.ss.android.ugc.aweme.profile.panda.utils.ProfileFollowManager", "com.ss.android.ugc.aweme.profile.panda.utils.ProfileFollowManager", "mobFollowV3FromRecommend", "(I)V", "0");
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("rec_uid", this.LIZIZ.LJJIIZI);
            jSONObject2.put("enter_from", "others_homepage");
            jSONObject2.put("previous_page", this.LIZIZ.LJI);
            jSONObject2.put("req_id", this.LIZIZ.LJJIII);
            jSONObject2.put("impr_order", this.LIZIZ.LJJJLZIJ);
            jSONObject2.put("rec_reason", this.LIZIZ.LJJJZ);
            if (user != null) {
                followerCount = user.getFollowerCount();
            } else {
                followerCount = 0;
            }
            jSONObject2.put("rec_user_fans_num", followerCount);
            jSONObject2.put("show_method", this.LIZIZ.LJJJJZ);
            if (LJFF()) {
                jSONObject2.put("module_name", this.LIZIZ.LJJI);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_from_rec_user", jSONObject2, "com.ss.android.ugc.aweme.profile.panda.utils.ProfileFollowManager", "com.ss.android.ugc.aweme.profile.panda.utils.ProfileFollowManager", "mobFollowV3FromRecommend", "(I)V", "0");
            C19348710g6 c19348710g62 = this.LIZIZ;
            if (c19348710g62 == null || c19348710g62.LJJJJLL != 1 || !TextUtils.equals(c19348710g62.LJI, "following")) {
                return;
            }
            C19471010zp.LIZIZ.LJII();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.ut.pro38", "mfolv3frec2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x064f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean LIZ(final com.ss.android.ugc.aweme.profile.model.User r27) {
        /*
            Method dump skipped, instructions count: 1687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19348610g5.LIZ(com.ss.android.ugc.aweme.profile.model.User):java.lang.Boolean");
    }
}
