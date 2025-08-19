package X;

import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FeedCardEventPushConfig;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardLynxConfig;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tYj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674180tYj {
    public static final ConcurrentHashMap<String, C1674200tYl> LIZ = new ConcurrentHashMap<>();
    public static final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{FetchV3Method.METHOD_GET, "bind", "select"});

    public static void LIZJ(Object obj) {
        LIZIZ(obj, "insert");
    }

    public static void LJ(Object obj) {
        LIZLLL(obj, "insert");
        LJI(obj, "feed_card_template_data_perf");
    }

    public static String LJFF(Object obj) {
        if (obj instanceof Aweme) {
            FeedEventCardInfo feedEventCardInfo = ((Aweme) obj).feedEventCardInfo;
            if (feedEventCardInfo != null) {
                return feedEventCardInfo.businessId;
            }
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static void LIZLLL(Object obj, String str) {
        C1674200tYl c1674200tYl;
        C1674190tYk c1674190tYk;
        String strLJFF = LJFF(obj);
        if (strLJFF == null || (c1674200tYl = LIZ.get(strLJFF)) == null || (c1674190tYk = c1674200tYl.LIZIZ.get(str)) == null) {
            return;
        }
        c1674190tYk.LIZIZ = System.currentTimeMillis();
    }

    public static void LIZIZ(Object obj, String str) {
        String strLJFF = LJFF(obj);
        if (strLJFF == null) {
            return;
        }
        ConcurrentHashMap<String, C1674200tYl> concurrentHashMap = LIZ;
        C1674200tYl c1674200tYl = concurrentHashMap.get(strLJFF);
        if (c1674200tYl == null) {
            if (!LIZIZ.contains(str)) {
                return;
            }
            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
            concurrentHashMap2.put(str, new C1674190tYk(System.currentTimeMillis()));
            concurrentHashMap.put(strLJFF, new C1674200tYl(strLJFF, concurrentHashMap2, new LinkedHashMap()));
            return;
        }
        if (c1674200tYl.LIZIZ.get(str) != null) {
            return;
        }
        c1674200tYl.LIZIZ.put(str, new C1674190tYk(System.currentTimeMillis()));
    }

    public static void LJI(Object obj, final String str) {
        final C1674200tYl c1674200tYlRemove;
        boolean zContainsKey;
        final Aweme aweme;
        String strLJFF = LJFF(obj);
        if (strLJFF == null) {
            return;
        }
        if (Intrinsics.areEqual(str, "feed_card_template_show_perf")) {
            c1674200tYlRemove = LIZ.remove(strLJFF);
        } else {
            c1674200tYlRemove = LIZ.get(strLJFF);
        }
        if (c1674200tYlRemove == null) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -539795628) {
            if (iHashCode != 433511956) {
                if (iHashCode == 1000156871 && str.equals("feed_card_template_data_perf")) {
                    zContainsKey = c1674200tYlRemove.LIZIZ.containsKey(FetchV3Method.METHOD_GET);
                } else {
                    return;
                }
            } else if (str.equals("feed_card_template_bind_perf")) {
                zContainsKey = c1674200tYlRemove.LIZIZ.containsKey("bind");
            } else {
                return;
            }
        } else if (str.equals("feed_card_template_show_perf")) {
            zContainsKey = c1674200tYlRemove.LIZIZ.containsKey("select");
        } else {
            return;
        }
        if (zContainsKey) {
            if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
                LegoExecutor.INSTANCE.workExecutor(false).submit(new Runnable() { // from class: X.0tYo
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                    java.lang.NullPointerException
                     */
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2;
                        String str3;
                        String str4;
                        String str5;
                        String str6;
                        String str7;
                        FeedCardTemplateInfo feedCardTemplateInfo;
                        FeedCardEventPushConfig feedCardEventPushConfig;
                        String imprId;
                        FeedCardTemplateInfo feedCardTemplateInfo2;
                        FeedCardEventTrackInfo feedCardEventTrackInfo;
                        FeedCardTemplateInfo feedCardTemplateInfo3;
                        FeedCardLynxConfig feedCardLynxConfig;
                        FeedCardTemplateInfo feedCardTemplateInfo4;
                        ConcurrentHashMap<String, C1674200tYl> concurrentHashMap = C1674180tYj.LIZ;
                        C1674200tYl c1674200tYl = c1674200tYlRemove;
                        Aweme aweme2 = aweme;
                        String str8 = str;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator<Map.Entry<String, C1674190tYk>> it = c1674200tYl.LIZIZ.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry<String, C1674190tYk> next = it.next();
                            if (next.getValue().LIZIZ > 0) {
                                String strValueOf = String.valueOf(next.getValue().LIZIZ - next.getValue().LIZ);
                                String key = next.getKey();
                                switch (key.hashCode()) {
                                    case -1352294148:
                                        if (key.equals("create")) {
                                            linkedHashMap.put("duration_create", strValueOf);
                                            break;
                                        }
                                        break;
                                    case -1274492040:
                                        if (key.equals("filter")) {
                                            linkedHashMap.put("duration_filter", strValueOf);
                                            break;
                                        }
                                        break;
                                    case -1183792455:
                                        if (key.equals("insert")) {
                                            linkedHashMap.put("duration_insert", strValueOf);
                                            break;
                                        }
                                        break;
                                    case -906021636:
                                        if (key.equals("select")) {
                                            linkedHashMap.put("duration_select", strValueOf);
                                            break;
                                        }
                                        break;
                                    case -780716702:
                                        if (key.equals("un_select")) {
                                            linkedHashMap.put("duration_un_select", strValueOf);
                                            break;
                                        }
                                        break;
                                    case -318476791:
                                        if (key.equals("preload")) {
                                            linkedHashMap.put("duration_preload", strValueOf);
                                            break;
                                        }
                                        break;
                                    case 102230:
                                        if (key.equals(FetchV3Method.METHOD_GET)) {
                                            linkedHashMap.put("duration_get", strValueOf);
                                            break;
                                        }
                                        break;
                                    case 3023933:
                                        if (key.equals("bind")) {
                                            linkedHashMap.put("duration_bind", strValueOf);
                                            break;
                                        }
                                        break;
                                    case 860306968:
                                        if (key.equals("pre_create")) {
                                            linkedHashMap.put("duration_pre_create", strValueOf);
                                            break;
                                        }
                                        break;
                                }
                                it.remove();
                            }
                        }
                        String str9 = "";
                        linkedHashMap.put("group_id", C792950Uws.LIZ(c1674200tYl.LIZJ, "group_id", ""));
                        linkedHashMap.put("enter_from", C792950Uws.LIZ(c1674200tYl.LIZJ, "enter_from", ""));
                        linkedHashMap.put("source", C792950Uws.LIZ(c1674200tYl.LIZJ, "source", ""));
                        FeedEventCardInfo feedEventCardInfo = aweme2.feedEventCardInfo;
                        Boolean boolValueOf = null;
                        if (feedEventCardInfo != null) {
                            str2 = feedEventCardInfo.businessId;
                        } else {
                            str2 = null;
                        }
                        String strLJIILL = C1675190taM.LJIILL(aweme2, str2);
                        if (strLJIILL == null) {
                            strLJIILL = "";
                        }
                        linkedHashMap.put("business_id", strLJIILL);
                        FeedEventCardInfo feedEventCardInfo2 = aweme2.feedEventCardInfo;
                        if (feedEventCardInfo2 == null || (feedCardTemplateInfo4 = feedEventCardInfo2.feedCardTemplate) == null || (str3 = feedCardTemplateInfo4.feedCardUuid) == null) {
                            str3 = "";
                        }
                        linkedHashMap.put("feed_card_uuid", str3);
                        FeedEventCardInfo feedEventCardInfo3 = aweme2.feedEventCardInfo;
                        if (feedEventCardInfo3 == null || (str4 = feedEventCardInfo3.schema) == null) {
                            str4 = "";
                        }
                        linkedHashMap.put("schema", str4);
                        FeedEventCardInfo feedEventCardInfo4 = aweme2.feedEventCardInfo;
                        if (feedEventCardInfo4 == null || (feedCardTemplateInfo3 = feedEventCardInfo4.feedCardTemplate) == null || (feedCardLynxConfig = feedCardTemplateInfo3.lynxConfig) == null || (str5 = feedCardLynxConfig.dynamicUrl) == null) {
                            str5 = "";
                        }
                        linkedHashMap.put("dynamic_url", str5);
                        Set<String> set = C1675600tb1.LIZ;
                        String strLIZ = C1675600tb1.LIZ(aweme2);
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        linkedHashMap.put("card_impl_type", strLIZ);
                        String strLIZIZ = C1675600tb1.LIZIZ(aweme2);
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        linkedHashMap.put("main_card_type", strLIZIZ);
                        linkedHashMap.put("insert_type", C792950Uws.LIZ(c1674200tYl.LIZJ, "insert_type", ""));
                        FeedEventCardInfo feedEventCardInfo5 = aweme2.feedEventCardInfo;
                        if (feedEventCardInfo5 == null || (feedCardTemplateInfo2 = feedEventCardInfo5.feedCardTemplate) == null || (feedCardEventTrackInfo = feedCardTemplateInfo2.eventTrack) == null || (str6 = feedCardEventTrackInfo.transType) == null) {
                            str6 = "";
                        }
                        linkedHashMap.put("trans_type", str6);
                        LogPbBean logPbBean = aweme2.logPb;
                        if (logPbBean != null && (imprId = logPbBean.getImprId()) != null) {
                            str9 = imprId;
                        }
                        linkedHashMap.put("impr_id", str9);
                        FeedEventCardInfo feedEventCardInfo6 = aweme2.feedEventCardInfo;
                        if (feedEventCardInfo6 != null && (feedCardTemplateInfo = feedEventCardInfo6.feedCardTemplate) != null && (feedCardEventPushConfig = feedCardTemplateInfo.eventPushConfig) != null) {
                            boolValueOf = Boolean.valueOf(feedCardEventPushConfig.enable);
                        }
                        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            str7 = "0";
                        } else {
                            str7 = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("is_bytelink_subscribe", str7);
                        linkedHashMap.put("is_precreate_lynx", C792950Uws.LIZ(c1674200tYl.LIZJ, "is_pre_create", "0"));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(str8, linkedHashMap, "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateMonitor", "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateMonitor", "reportInternal", "(Lcom/ss/android/ugc/aweme/feed/alien_card/template/util/AlienCardTemplateMonitor$RecordEntity;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
                    }
                });
                return;
            }
            Exception exc = new Exception("AlienCardMonitorCardNull");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report ");
            sb.append(str);
            sb.append(" but aweme id null ");
            sb.append(c1674200tYlRemove.LIZJ.get("group_id"));
            EnsureManager.ensureNotReachHere(exc, StringBuilderCache.release(sb));
        }
    }

    public static void LIZ(Object obj, Object obj2, String key) {
        String strLJFF;
        C1674200tYl c1674200tYl;
        String string;
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj2 == null || (strLJFF = LJFF(obj)) == null || (c1674200tYl = LIZ.get(strLJFF)) == null) {
            return;
        }
        Map<String, String> map = c1674200tYl.LIZJ;
        if (obj2 instanceof Boolean) {
            if (((Boolean) obj2).booleanValue()) {
                string = ProfileManager.VERSION;
            } else {
                string = "0";
            }
        } else {
            string = obj2.toString();
        }
        map.put(key, string);
    }
}
