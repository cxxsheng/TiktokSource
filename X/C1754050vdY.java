package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMChatPermissionJsonExp;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.NoticeRequest;
import com.ss.android.ugc.aweme.im.sdk.group.model.IntimateData;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.ExpResult;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.ReplaceWith;

@Deprecated(message = "新增字段使用IMKevaConfig", replaceWith = @ReplaceWith(expression = "IMKevaConfig", imports = {""}))
/* renamed from: X.0vdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754050vdY {
    public static C1754050vdY LJ;
    public static volatile long LJFF;
    public final Keva LIZ;
    public final Keva LIZIZ;
    public final Keva LIZJ;
    public ChatPermission LIZLLL;

    public final void LIZ() {
        Keva keva = this.LIZ;
        keva.storeInt("key_last_scenario_push_online_time", keva.getInt("key_last_scenario_push_online_time", 0) + 1);
    }

    public final int LJIILIIL() {
        return this.LIZ.getInt("key_feed_share_guide_bar_show_count", 0);
    }

    public final long LJJIII() {
        return this.LIZ.getLong("key_familiar_feed_im_greet_next_insert_timestamp", 0L);
    }

    public final int LJJIIZ() {
        return this.LIZ.getInt("key_familiar_feed_im_user_profile_candidate_data_index", 0);
    }

    public final long LJJIJIIJIL() {
        long j = this.LIZ.getLong("last_relation_fetch_max_time", 0L);
        if (j < 0) {
            return 0L;
        }
        return j;
    }

    public final Long LJJJJLL() {
        return Long.valueOf(this.LIZ.getLong("key_top_last_birthday_show_time", 0L));
    }

    public final boolean LJJL() {
        return this.LIZ.getBoolean("key_watch_ball_match", false);
    }

    public final boolean LJJLIIIJJI() {
        return this.LIZ.getBoolean("key_workbench_is_stick", true);
    }

    public final void LJLIIIL() {
        this.LIZ.storeBoolean("key_first_sync_wallpaper", false);
    }

    public final void LJZI() {
        Keva keva = this.LIZ;
        keva.storeInt("has_close_or_ignore_times", keva.getInt("has_close_or_ignore_times", 0) + 1);
    }

    public final int LJJIIJ() {
        int i = this.LIZ.getInt("key_familiar_feed_im_greet_single_candidate_data_index", 0);
        if (i < 0) {
            this.LIZ.storeInt("key_familiar_feed_im_greet_single_candidate_data_index", 0);
            return 0;
        }
        return i;
    }

    public final Map<Long, List<Long>> LJJIZ() {
        return (Map) GsonUtil.LIZIZ(this.LIZIZ.getString("read_switch_off_list", ""), new TypeToken<Map<Long, List<Long>>>() { // from class: X.01np
        }.getType());
    }

    public final Map<Long, List<Long>> LJJJ() {
        return (Map) GsonUtil.LIZIZ(this.LIZIZ.getString("read_switch_on_list", ""), new TypeToken<Map<Long, List<Long>>>() { // from class: X.01no
        }.getType());
    }

    public final boolean LJZ() {
        int i;
        if (!UserActiveStatusManager.LJIL() || (i = this.LIZ.getInt("share_panel_times_with_active", 0)) >= 5) {
            return false;
        }
        this.LIZ.storeInt("share_panel_times_with_active", i + 1);
        return true;
    }

    public C1754050vdY() {
        LJFF = C568800MCl.LIZLLL();
        Context contextLIZJ = C1740710vI2.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("imbase_");
        sb.append(LJFF);
        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(contextLIZJ, StringBuilderCache.release(sb), 0);
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(contextLIZJ, "imbase_bydid", 0);
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(contextLIZJ, "iuserstate", 0);
    }

    public static synchronized C1754050vdY LJ() {
        long jLIZLLL = C568800MCl.LIZLLL();
        if (LJ == null || jLIZLLL != LJFF) {
            synchronized (C1754050vdY.class) {
                if (LJ == null || jLIZLLL != LJFF) {
                    LJ = new C1754050vdY();
                }
            }
        }
        return LJ;
    }

    public final Map<String, Long> LJIIIZ() {
        try {
            return (Map) GsonUtil.LJFF(this.LIZ.getString("key_continues_chat_other_report_freq", ""), new TypeToken<HashMap<String, Long>>() { // from class: X.01nl
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.ims", "gcon34cha3otrfre1ma", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog.e("getContinuesChatOtherReportFreqMap error:", th);
            return new HashMap();
        }
    }

    public final ArrayList<Long> LJIILJJIL() {
        ArrayList<Long> arrayList;
        try {
            arrayList = (ArrayList) GsonUtil.LJFF(this.LIZIZ.getString("filter_push_notify_msg_queue", ""), new TypeToken<ArrayList<Long>>() { // from class: X.08AU
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "gfilpusnomsidli", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
            arrayList = null;
        }
        if (arrayList == null) {
            return new ArrayList<>();
        }
        return arrayList;
    }

    public final HashMap<String, String> LJIJ() {
        try {
            return (HashMap) GsonUtil.LJFF(this.LIZ.getString("key_generate_emoji_local_cache", ""), new TypeToken<HashMap<String, String>>() { // from class: X.08AV
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "ggeemlocca", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getGenerateEmojiLocalCache error:", e);
            return new HashMap<>();
        }
    }

    public final HashMap<String, UrlModel> LJIJI() {
        try {
            return (HashMap) GsonUtil.LJFF(this.LIZ.getString("key_generate_emoji_web_cache", ""), new TypeToken<HashMap<String, UrlModel>>() { // from class: X.0FfB
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "ggeemweca", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getGenerateEmojiWebCache error:", e);
            return new HashMap<>();
        }
    }

    public final List<Emoji> LJIJJ() {
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<String> it = this.LIZ.getStringSet("group_greet_msg", new HashSet()).iterator();
            while (it.hasNext()) {
                arrayList.add((Emoji) GsonUtil.LJ(Emoji.class, it.next()));
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "ggrgrems", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return arrayList;
        }
    }

    public final Boolean LJIL() {
        try {
            boolean z = false;
            if (this.LIZ.getInt("key_im_enterprise_mode", 0) == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "giment5multabmod1", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
            return Boolean.FALSE;
        }
    }

    public final List<C1842020xvR> LJJI() {
        try {
            return (List) GsonUtil.LJFF(this.LIZ.getString("key_relation_group_chat_info", ""), new TypeToken<List<C1842020xvR>>() { // from class: X.0vdZ
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "gint17grcha3inf1", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
            return new ArrayList();
        }
    }

    public final List<String> LJJIFFI() {
        try {
            return (List) GsonUtil.LJFF(this.LIZ.getString("key_active_invisiable_uid_list", ""), new TypeToken<List<String>>() { // from class: X.08Ad
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "gkact2inv11secuidli", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("invisiableUidList error:", e);
            return new ArrayList();
        }
    }

    public final List<String> LJJII() {
        try {
            return (List) GsonUtil.LJFF(this.LIZ.getString("key_active_visiable_uid_list", ""), new TypeToken<List<String>>() { // from class: X.08Ae
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "gkact2vis5secuidli", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("visiableUidList error:", e);
            return new ArrayList();
        }
    }

    public final List<String> LJJIIJZLJL() {
        try {
            return (List) GsonUtil.LJFF(this.LIZ.getString("key_familiar_feed_im_greet_secuid_data", ""), new TypeToken<List<String>>() { // from class: X.08AW
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "gkfamfeimgreusd", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getKeyFamiliarFeedIMGreetUserData error:", e);
            return new ArrayList();
        }
    }

    public final List<String> LJJIIZI() {
        try {
            return (List) GsonUtil.LJFF(this.LIZ.getString("key_familiar_feed_im_user_profile_uid_backup_data", ""), new TypeToken<List<String>>() { // from class: X.08AY
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "gkfamfeimusprocarbac1usd", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getKeyFamiliarFeedIMUserProfileCardBackupUserData error:", e);
            return new ArrayList();
        }
    }

    public final List<String> LJJIJ() {
        try {
            return (List) GsonUtil.LJFF(this.LIZ.getString("key_familiar_feed_im_user_profile_uid_data", ""), new TypeToken<List<String>>() { // from class: X.08AX
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "gkfamfeimusprocarusd", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getKeyFamiliarFeedIMUserProfileCardUserData error:", e);
            return new ArrayList();
        }
    }

    public final HashMap<String, List<Long>> LJJIJL() {
        HashMap<String, List<Long>> map;
        try {
            map = (HashMap) GsonUtil.LJFF(this.LIZ.getString("demote_session_login_time_record", ""), new TypeToken<HashMap<String, List<Long>>>() { // from class: X.01TN
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "glogtirecma", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getLoginTimeMap", e.getMessage());
            map = null;
        }
        if (map == null) {
            return new HashMap<>();
        }
        return map;
    }

    public final Map<String, ExpResult> LJJJIL() {
        try {
            return (Map) GsonUtil.LJFF(this.LIZ.getString("key_reverse_pull_cache", ""), new TypeToken<HashMap<String, ExpResult>>() { // from class: X.03XS
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.ims", "grevpulca", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog.e("getKeyReversePullCache error:", th);
            return new HashMap();
        }
    }

    public final C1849480y7T LJJJJI() {
        try {
            return (C1849480y7T) GsonUtil.LJ(C1849480y7T.class, this.LIZ.getString("share_relation_list", ""));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "gshrel1li", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getShareRelationList", e.getMessage());
            return null;
        }
    }

    public final LinkedHashMap<String, Integer> LJJJJIZL() {
        try {
            return (LinkedHashMap) GsonUtil.LJFF(this.LIZ.getString("shareVideoFriendsIds", ""), new TypeToken<LinkedHashMap<String, Integer>>() { // from class: X.01ni
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "gshviids", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final Map<Integer, Integer> LJJJJJL() {
        try {
            return (Map) GsonUtil.LJIIIIZZ(this.LIZ.getString("snap_interact_meta", ""), new TypeToken<Map<Integer, Integer>>() { // from class: X.08Ac
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "getSnapInteractMeta", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("setSnapInteractMeta error:", e);
            return new HashMap();
        }
    }

    public final boolean LJJLIIIJ() {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZ());
        sb.append("_");
        sb.append("con_db_encrypt");
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final ChatPermission LJIIIIZZ() {
        ChatPermission chatPermission;
        try {
            Lazy lazy = IMChatPermissionJsonExp.LIZ;
            if (((Boolean) lazy.getValue()).booleanValue() && (chatPermission = this.LIZLLL) != null) {
                return chatPermission;
            }
            ChatPermission chatPermission2 = (ChatPermission) GsonUtil.LJ(ChatPermission.class, this.LIZ.getString("key_chat_permission", "{}"));
            if (((Boolean) lazy.getValue()).booleanValue()) {
                this.LIZLLL = chatPermission2;
            }
            if (chatPermission2 == null) {
                return new ChatPermission();
            }
            return chatPermission2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "gcha3pe", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
            return new ChatPermission();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.Integer, java.lang.String> LJJLI() {
        /*
            r6 = this;
            java.lang.String r3 = "getWidgetFriendUidMap:"
            com.bytedance.keva.Keva r2 = r6.LIZ
            java.lang.String r1 = "widget_friend_list_uid"
            java.lang.String r0 = ""
            java.lang.String r1 = r2.getString(r1, r0)
            X.01nk r0 = new X.01nk     // Catch: java.lang.Exception -> L23
            r0.<init>()     // Catch: java.lang.Exception -> L23
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L23
            java.lang.Object r5 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJFF(r1, r0)     // Catch: java.lang.Exception -> L23
            java.util.HashMap r5 = (java.util.HashMap) r5     // Catch: java.lang.Exception -> L23
            java.lang.String r0 = O.O.C(r3, r1)     // Catch: java.lang.Exception -> L26
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)     // Catch: java.lang.Exception -> L26
            goto L3e
        L23:
            r4 = move-exception
            r5 = 0
            goto L27
        L26:
            r4 = move-exception
        L27:
            java.lang.String r3 = "c.s.a.u.aw.i.sd.ut.ims"
            java.lang.String r2 = "gwidfri1uidma"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.C559630LqQ.LJ(r4)
            java.lang.String r1 = "getWidgetFriendUidMap"
            java.lang.String r0 = r4.getMessage()
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r1, r0)
        L3e:
            if (r5 != 0) goto L45
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
        L45:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1754050vdY.LJJLI():java.util.HashMap");
    }

    public final boolean LJI(String str) {
        return this.LIZ.getBoolean(str, false);
    }

    public final boolean LJII(String str) {
        return this.LIZ.getBoolean(str, false);
    }

    public final void LJJLIL(boolean z) {
        this.LIZ.storeBoolean("has_close_or_ignore_privacy_tips", z);
    }

    public final void LJLJJL(long j) {
        this.LIZ.storeLong("key_last_notify_push_time", j);
    }

    public final void LJLJJLL(long j) {
        this.LIZ.storeLong("last_relation_fetch_max_time", j);
    }

    public final String LJJJJLI(String str) {
        return this.LIZ.getString(str, "");
    }

    public final int LJIIJ(String str) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_daily_activity_goods_card_notice");
        sb.append(str);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final long LJIIJJI(String str) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("extra_interact_pinned_ts_");
        sb.append(str);
        return keva.getLong(StringBuilderCache.release(sb), -1L);
    }

    public final int LJIIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_fans_group_count_");
        sb.append(str);
        return this.LIZ.getInt(StringBuilderCache.release(sb), 0);
    }

    public final long LJIILLIIL(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_follow_say_hello_show_time");
        sb.append(str);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final int LJJ(String str) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_im_exam_answer_count");
        sb.append(str);
        return keva.getInt(StringBuilderCache.release(sb), 1);
    }

    public final long LJJIJLIJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_online_say_hello_light_exit_time");
        sb.append(str);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final boolean LJJIL(String str) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_prompt_create_group_has_click");
        sb.append(str);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final int LJJJJJ(String str) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_shop_coupon_card_notice");
        sb.append(str);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final long LJJJZ(int i) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_under_age_dialog_show_time_type_");
        sb.append(i);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final boolean LJJLIIIJILLIZJL(String str) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append("enterprise_user_notice");
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final void LJJLIIJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            Keva keva = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pigeon_daren_tip_clicked_");
            sb.append(str);
            keva.storeBoolean(StringBuilderCache.release(sb), true);
        }
    }

    public final void LJJLL(boolean z) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZ());
        sb.append("_");
        sb.append("con_db_encrypt");
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void LJJZ(boolean z) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZ());
        sb.append("_");
        sb.append("con_db_migrate");
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void LJLI(int i) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_feed_share_guide_bar_show_scene_");
        sb.append("force");
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public final void LJLIIL(Map<String, String> map) {
        try {
            this.LIZ.storeString("key_generate_emoji_local_cache", GsonUtil.LJIIJJI(map));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "segeemlocca", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("setGenerateEmojiLocalCache error:", e);
        }
    }

    public final void LJLIL(Map<String, UrlModel> map) {
        try {
            this.LIZ.storeString("key_generate_emoji_web_cache", GsonUtil.LJIIJJI(map));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "segeemweca", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("setGenerateEmojiWebCache error:", e);
        }
    }

    public final void LJLJLLL(Map<String, ExpResult> map) {
        try {
            this.LIZ.storeString("key_reverse_pull_cache", GsonUtil.LJIIJJI(map));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "serevpulca", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("setKeyReversePullCache error:", e);
        }
    }

    public final void LJLLLLLL(boolean z) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_under_age_dialog_need_show_");
        sb.append(3);
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void LJLZ(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_under_age_dialog_show_time_type_");
        sb.append(i);
        keva.storeLong(StringBuilderCache.release(sb), jCurrentTimeMillis);
    }

    public final boolean LIZLLL(boolean z) {
        if (this.LIZIZ.getBoolean("has_operate_top_msg", false)) {
            return false;
        }
        if (z) {
            if (this.LIZIZ.getInt("fans_group_top_msg_guide_show_times", 0) >= 5) {
                return false;
            }
            if (System.currentTimeMillis() - this.LIZIZ.getLong("last_fans_group_top_msg_guide_show_time", -1L) < 259200000) {
                return false;
            }
            return true;
        }
        return !this.LIZIZ.getBoolean("normal_group_has_show_top_msg_guide", false);
    }

    public final List<Emoji> LJFF(String str) {
        try {
            return (List) GsonUtil.LJFF(this.LIZ.getString("birthday_emoji_list".concat(str), ""), new TypeToken<List<Emoji>>() { // from class: X.0FrM
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "getBirthdayEmojiList", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getBirthdayEmojiList error:", e);
            return new ArrayList();
        }
    }

    public final C2214361Bep LJIIZILJ(int i) {
        try {
            return (C2214361Bep) GsonUtil.LJ(C2214361Bep.class, this.LIZ.getString("key_frequency_control_" + i, ""));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "gfrecon10setbid", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getShareRelationList", e);
            return null;
        }
    }

    public final IntimateData LJIJJLI(String str) {
        try {
            return (IntimateData) GsonUtil.LJ(IntimateData.class, this.LIZ.getString(O.C("key_group_intimate_cache", str), ""));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "ggrint17d", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
            return null;
        }
    }

    public final NoticeRequest LJJIJIIJI(String str) {
        try {
            return (NoticeRequest) GsonUtil.LJ(NoticeRequest.class, this.LIZ.getString(O.C("key_last_group_announcement_info", str), ""));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "glasgrann2i", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ(O.C("getLastGroupAnnouncementInfo", e.getMessage()));
            return new NoticeRequest();
        }
    }

    public final HashMap<String, Long> LJJIJIL(String str) {
        HashMap<String, Long> map;
        try {
            map = (HashMap) GsonUtil.LJFF(this.LIZ.getString(str, ""), new TypeToken<HashMap<String, Long>>() { // from class: X.01nj
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "glogtima", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getLoginTimeMap", e.getMessage());
            map = null;
        }
        if (map == null) {
            return new HashMap<>();
        }
        return map;
    }

    public final long LJJJI(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return jCurrentTimeMillis;
        }
        HashMap<String, Long> mapLJJIJIL = LJJIJIL("key_session_chat_relationship_label");
        if (mapLJJIJIL.get(str) != null) {
            return mapLJJIJIL.get(str).longValue();
        }
        return jCurrentTimeMillis;
    }

    public final List<Long> LJJJJ(String str) {
        try {
            return (List) GsonUtil.LJFF(this.LIZ.getString(O.C("key_last_screen_shot_time", str), ""), new TypeToken<List<Long>>() { // from class: X.08Ab
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "gscrsho6nottili", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("setScreenShotNoticeTimeList error:", e);
            return new ArrayList();
        }
    }

    public final Map<String, Long> LJJJJL(String str) {
        try {
            Keva keva = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_streak_light_report_freq");
            sb.append(str);
            return (Map) GsonUtil.LJFF(keva.getString(StringBuilderCache.release(sb), ""), new TypeToken<HashMap<String, Long>>() { // from class: X.01nm
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.ims", "gstr16ligrfre1ma", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog.e("getStreakLightReportFreqMap error:", th);
            return new HashMap();
        }
    }

    public final Map<String, Long> LJJLIIIIJ(String str) {
        try {
            Keva keva = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_streak_light_report");
            sb.append(str);
            return (Map) GsonUtil.LJFF(keva.getString(StringBuilderCache.release(sb), ""), new TypeToken<HashMap<String, Long>>() { // from class: X.01nn
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.ims", "get80ligrma", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog.e("gettreakLightReportMap error:", th);
            return new HashMap();
        }
    }

    public final boolean LJJLIIIJLJLI(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                return !this.LIZ.getBoolean("sync_alert_block", false);
            }
            return !this.LIZ.getBoolean("sync_alert_unfollow", false);
        }
        return !this.LIZ.getBoolean("sync_alert_del_msg", false);
    }

    public final void LJJLIIIJLLLLLLLZ(String str) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("first_show_pigeon_daren_tip_");
        sb.append(str);
        if (keva.getLong(StringBuilderCache.release(sb), 0L) > 0) {
            return;
        }
        Keva keva2 = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("first_show_pigeon_daren_tip_");
        sb2.append(str);
        keva2.storeLong(StringBuilderCache.release(sb2), System.currentTimeMillis());
    }

    public final void LJLILLLLZI(List<String> list) {
        if (list != null && !list.isEmpty()) {
            try {
                this.LIZ.storeString("key_active_invisiable_uid_list", GsonUtil.LJIIJJI(list));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "sekact2inv11secuidli", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e("invisiableUidList error:", e);
                return;
            }
        }
        this.LIZ.storeString("key_active_invisiable_uid_list", "");
    }

    public final void LJLJI(List<String> list) {
        if (list != null && !list.isEmpty()) {
            try {
                this.LIZ.storeString("key_active_visiable_uid_list", GsonUtil.LJIIJJI(list));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "sekact2vis5secuidli", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e("visiableUidList error:", e);
                return;
            }
        }
        this.LIZ.storeString("key_active_visiable_uid_list", "");
    }

    public final void LJLLILLLL(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.LIZ.storeBoolean("sync_alert_block", true);
                    return;
                }
                return;
            }
            this.LIZ.storeBoolean("sync_alert_unfollow", true);
            return;
        }
        this.LIZ.storeBoolean("sync_alert_del_msg", true);
    }

    public final boolean LIZIZ(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                List list = (List) GsonUtil.LJFF(this.LIZIZ.getString("auto_create_notice_cid_list", ""), new TypeToken<List<String>>() { // from class: X.08AZ
                }.getType());
                if (list == null || list.isEmpty()) {
                    return true;
                }
                return !list.contains(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.ims", "cansautcnot", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJ(th);
                IMLog.e(th);
                return false;
            }
        }
        return false;
    }

    public final void LJJLIIIJJIZ(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                List arrayList = (List) GsonUtil.LJFF(this.LIZIZ.getString("auto_create_notice_cid_list", ""), new TypeToken<List<String>>() { // from class: X.08Aa
                }.getType());
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(str);
                this.LIZIZ.storeString("auto_create_notice_cid_list", GsonUtil.LJIIJJI(arrayList));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.ims", "marautcnots", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJ(th);
                IMLog.e(th);
            }
        }
    }

    public final void LJJLJLI(String str, boolean z) {
        this.LIZ.storeBoolean(str, z);
    }

    public final void LJLLI(String str, String str2) {
        this.LIZ.storeString(str, str2);
    }

    public final int LJJJJZ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(i));
        sb.append(str);
        sb.append("key_top_window_click_times");
        return this.LIZ.getInt(StringBuilderCache.release(sb), 0);
    }

    public final int LJJJJZI(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(i));
        sb.append(str);
        sb.append("key_top_window_show_days");
        return this.LIZ.getInt(StringBuilderCache.release(sb), 0);
    }

    public final int LJJJLL(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(i));
        sb.append(str);
        sb.append("key_top_window_show_times");
        return this.LIZ.getInt(StringBuilderCache.release(sb), 0);
    }

    public final void LJJZZIII(long j, String str) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("extra_interact_pinned_ts_");
        sb.append(str);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    public final void LJL(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_fans_group_count_");
        sb.append(str);
        this.LIZ.storeInt(StringBuilderCache.release(sb), i);
    }

    public final void LJLLLL(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(i));
        sb.append(str);
        sb.append("key_top_window_red_dot_has_click");
        this.LIZ.storeBoolean(StringBuilderCache.release(sb), true);
    }

    public final void LJZL(String str, String str2) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_redirect_traffic_");
        sb.append(str);
        keva.storeString(StringBuilderCache.release(sb), str2);
    }

    public final Long LJJJLIIL(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(i));
        sb.append(str);
        sb.append("key_top_window_today_end_mis");
        return Long.valueOf(this.LIZ.getLong(StringBuilderCache.release(sb), 0L));
    }

    public final Boolean LJJJLZIJ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(i));
        sb.append(str);
        sb.append("key_top_window_red_dot_has_click");
        return Boolean.valueOf(this.LIZ.getBoolean(StringBuilderCache.release(sb), false));
    }

    public final void LJJLJ(String str, List<Emoji> list) {
        try {
            this.LIZ.storeString("birthday_emoji_list".concat(str), GsonUtil.LJIIJJI(list));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "setBirthdayEmojiList", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("setBirthdayEmojiList error:", e);
        }
    }

    public final void LJLJJI(String str, NoticeRequest noticeRequest) {
        String strLJIIJJI;
        if (noticeRequest == null) {
            return;
        }
        try {
            strLJIIJJI = GsonUtil.LJIIJJI(noticeRequest);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "selasgrann2i", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ(O.C("setLastFetchRecommendGroupInfo msg: ", e.getMessage()));
            strLJIIJJI = null;
        }
        if (!TextUtils.isEmpty(strLJIIJJI)) {
            this.LIZ.storeString(O.C("key_last_group_announcement_info", str), strLJIIJJI);
        }
    }

    public final void LJLJLJ(long j, String str) {
        String strLJIIJJI;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap<String, Long> mapLJJIJIL = LJJIJIL("key_session_chat_relationship_label");
        mapLJJIJIL.put(str, Long.valueOf(j));
        try {
            strLJIIJJI = GsonUtil.LJIIJJI(mapLJJIJIL);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "serel1labsstti", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("setRelationLabelShowStartTime", e.getMessage());
            strLJIIJJI = null;
        }
        this.LIZ.storeString("key_session_chat_relationship_label", strLJIIJJI);
    }

    public final void LJLL(String str, List<Long> list) {
        try {
            this.LIZ.storeString(O.C("key_last_screen_shot_time", str), GsonUtil.LJIIJJI(list));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "sescrsho6nottili", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("setScreenShotNoticeTimeList error:", e);
        }
    }

    public final void LJLLJ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(i));
        sb.append(str);
        sb.append("key_top_window_click_times");
        this.LIZ.storeInt(StringBuilderCache.release(sb), LJJJJZ(i, str) + 1);
    }

    public final void LJLLL(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(i));
        sb.append(str);
        sb.append("key_top_window_show_times");
        this.LIZ.storeInt(StringBuilderCache.release(sb), LJJJLL(i, str) + 1);
    }

    public final int LJIILL(int i, String str) {
        int i2 = 0;
        try {
            new StringBuilder();
            String[] strArrSplit = this.LIZ.getString(O.C(String.valueOf(i), str, "key_flashback_daily_show_count"), "").split(Constants.COLON_SEPARATOR);
            if (strArrSplit.length == 2 && Integer.parseInt(strArrSplit[0]) == Calendar.getInstance().get(6)) {
                i2 = Integer.parseInt(strArrSplit[1]);
                return i2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.ims", "gfla1bacdaiscou", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return i2;
    }

    public final boolean LIZJ(String str, boolean z) {
        String str2;
        String str3;
        if (str != null && !str.isEmpty()) {
            if (z) {
                str2 = "share_aweme_risk_warn_aid_im";
            } else {
                str2 = "share_aweme_risk_warn_aid_ug";
            }
            try {
                List arrayList = (List) GsonUtil.LJFF(this.LIZ.getString(str2, ""), new TypeToken<List<String>>() { // from class: X.08Af
                }.getType());
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                if (arrayList.contains(str)) {
                    return false;
                }
                if (z) {
                    str3 = "share_aweme_risk_warn_day_im";
                } else {
                    str3 = "share_aweme_risk_warn_day_ug";
                }
                try {
                    String yearMonthDayStr = TimeUtils.getYearMonthDayStr(System.currentTimeMillis());
                    HashMap map = (HashMap) GsonUtil.LJFF(this.LIZ.getString(str3, ""), new TypeToken<HashMap<String, Integer>>() { // from class: X.01nq
                    }.getType());
                    if (map == null) {
                        map = new HashMap();
                    }
                    if (map.containsKey(yearMonthDayStr)) {
                        if (((Integer) map.get(yearMonthDayStr)).intValue() >= 3) {
                            return false;
                        }
                    }
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "cansshawriswartip", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJ(e);
                    IMLog.e(e);
                    return false;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.ims", "cansshawriswartip", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJ(e2);
                IMLog.e(e2);
            }
        }
        return false;
    }

    public final void LJJZZI(int i, int i2, long j) {
        if (i == 0) {
            Keva keva = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_im_exam_is_passed");
            sb.append(i2);
            keva.storeBoolean(StringBuilderCache.release(sb), true);
            return;
        }
        Keva keva2 = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_im_exam_is_passed_new");
        sb2.append(i2);
        keva2.storeLong(StringBuilderCache.release(sb2), j);
    }

    public final void LJLJL(String str, long j, FastMediaState.Type type) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_normal_light_exit_time");
        sb.append(str);
        sb.append(type.ordinal());
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    public final void LJJLIIIJL(String str, String str2, String str3) {
        int iIntValue;
        if (str != null && !str.isEmpty()) {
            try {
                List arrayList = (List) GsonUtil.LJFF(this.LIZ.getString(str2, ""), new TypeToken<List<String>>() { // from class: X.08Ag
                }.getType());
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                if (arrayList.contains(str)) {
                    return;
                }
                arrayList.add(str);
                this.LIZ.storeString(str2, GsonUtil.LJIIJJI(arrayList));
                try {
                    HashMap map = (HashMap) GsonUtil.LJFF(this.LIZ.getString(str3, ""), new TypeToken<HashMap<String, Integer>>() { // from class: X.01nh
                    }.getType());
                    if (map == null) {
                        map = new HashMap();
                    }
                    String yearMonthDayStr = TimeUtils.getYearMonthDayStr(System.currentTimeMillis());
                    if (map.containsKey(yearMonthDayStr)) {
                        iIntValue = ((Integer) map.get(yearMonthDayStr)).intValue();
                    } else {
                        iIntValue = 0;
                    }
                    map.put(yearMonthDayStr, Integer.valueOf(iIntValue + 1));
                    this.LIZ.storeString(str3, GsonUtil.LJIIJJI(map));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "marhasshawriswar2", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJ(e);
                    IMLog.e(e);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.ims", "marhasshawriswar2", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJ(e2);
                IMLog.e(e2);
            }
        }
    }
}
