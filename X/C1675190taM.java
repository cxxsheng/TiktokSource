package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTrackAddParamConfig;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateIdxManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.aweme.FeedCardEventPushConfig;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardLynxConfig;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0taM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675190taM {
    public static final void LIZ(EventMapBuilder eventMapBuilder, JSONObject jSONObject) {
        if (AlienCardTrackAddParamConfig.LIZ().LIZJ()) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                eventMapBuilder.appendParam(next, jSONObject.optString(next));
            }
        }
    }

    public static final JSONObject LIZIZ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        AlienCardTemplateIdxManager.LIZ.getClass();
        JSONObject jSONObjectLIZ = AlienCardTemplateIdxManager.LIZ(aweme);
        if (jSONObjectLIZ != null) {
            eventMapBuilder.appendParam("main_location_id_global", jSONObjectLIZ.optString("main_location_id_global"));
            eventMapBuilder.appendParam("main_location_id", jSONObjectLIZ.optString("main_location_id"));
            eventMapBuilder.appendParam("main_location_rnk", jSONObjectLIZ.optString("main_location_rnk"));
            return jSONObjectLIZ;
        }
        return null;
    }

    public static final void LIZJ(Aweme aweme, Map map) {
        AlienCardTemplateIdxManager.LIZ.getClass();
        JSONObject jSONObjectLIZ = AlienCardTemplateIdxManager.LIZ(aweme);
        if (jSONObjectLIZ != null) {
            map.put("main_location_id_global", jSONObjectLIZ.optString("main_location_id_global"));
            map.put("main_location_id", jSONObjectLIZ.optString("main_location_id"));
            map.put("main_location_rnk", jSONObjectLIZ.optString("main_location_rnk"));
        }
    }

    public static final void LIZLLL(EventMapBuilder eventMapBuilder, Aweme aweme) {
        int iIntValue;
        String aid;
        Integer num;
        if (AlienCardTrackAddParamConfig.LIZ().LIZ()) {
            AlienCardTemplateManager.LIZ.getClass();
            int i = 0;
            if (aweme != null && (aid = aweme.getAid()) != null && (num = (Integer) ((LinkedHashMap) AlienCardTemplateManager.LJIIJ).get(aid)) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            eventMapBuilder.appendParam("load_times", String.valueOf(iIntValue));
            if (iIntValue == 1) {
                i = 1;
            }
            eventMapBuilder.appendParam("is_first_load", i);
        }
    }

    public static final void LJI(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("business_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_card_template_fetch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "trackFeedCardTemplateFetch", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final String LJIILL(Aweme aweme, String str) {
        String str2;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        if (Intrinsics.areEqual(str, "poi")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("poi_");
            if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardEventTrackInfo = feedCardTemplateInfo.eventTrack) != null) {
                str2 = feedCardEventTrackInfo.transType;
            } else {
                str2 = null;
            }
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static final void LJIIIZ(Aweme aweme, String str) {
        String aid;
        String str2;
        String str3;
        Boolean boolValueOf;
        String str4;
        String str5;
        String str6;
        String str7;
        LogPbBean logPbBean;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardLynxConfig feedCardLynxConfig;
        FeedEventCardInfo feedEventCardInfo2;
        FeedEventCardInfo feedEventCardInfo3;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        FeedEventCardInfo feedEventCardInfo4;
        FeedCardTemplateInfo feedCardTemplateInfo3;
        FeedCardEventPushConfig feedCardEventPushConfig;
        FeedEventCardInfo feedEventCardInfo5;
        FeedCardTemplateInfo feedCardTemplateInfo4;
        FeedEventCardInfo feedEventCardInfo6;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        JSONObject jSONObjectLIZIZ = LIZIZ(eventMapBuilderNewBuilder, aweme);
        if (jSONObjectLIZIZ != null) {
            LIZ(eventMapBuilderNewBuilder, jSONObjectLIZIZ);
        }
        String imprId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (feedEventCardInfo6 = aweme.feedEventCardInfo) != null) {
            str2 = feedEventCardInfo6.businessId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("business_id", str2);
        if (aweme != null && (feedEventCardInfo5 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo4 = feedEventCardInfo5.feedCardTemplate) != null) {
            str3 = feedCardTemplateInfo4.feedCardUuid;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("feed_card_uuid", str3);
        if (aweme != null && (feedEventCardInfo4 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo3 = feedEventCardInfo4.feedCardTemplate) != null && (feedCardEventPushConfig = feedCardTemplateInfo3.eventPushConfig) != null) {
            boolValueOf = Boolean.valueOf(feedCardEventPushConfig.enable);
        } else {
            boolValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_bytelink_subscribe", boolValueOf);
        if (aweme != null) {
            str4 = aweme.alienCardSource;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("source", str4);
        Set<String> set = C1675600tb1.LIZ;
        eventMapBuilderNewBuilder.appendParam("card_impl_type", C1675600tb1.LIZ(aweme));
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("use_pitaya", 0);
        if (aweme != null && (feedEventCardInfo3 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo2 = feedEventCardInfo3.feedCardTemplate) != null && (feedCardEventTrackInfo = feedCardTemplateInfo2.eventTrack) != null) {
            str5 = feedCardEventTrackInfo.transType;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("trans_type", str5);
        if (aweme != null && (feedEventCardInfo2 = aweme.feedEventCardInfo) != null) {
            str6 = feedEventCardInfo2.schema;
        } else {
            str6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("schema", str6);
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardLynxConfig = feedCardTemplateInfo.lynxConfig) != null) {
            str7 = feedCardLynxConfig.dynamicUrl;
        } else {
            str7 = null;
        }
        eventMapBuilderNewBuilder.appendParam("dynamic_url", str7);
        if (aweme != null && (logPbBean = aweme.logPb) != null) {
            imprId = logPbBean.getImprId();
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", imprId);
        eventMapBuilderNewBuilder.appendParam("main_card_type", C1675600tb1.LIZIZ(aweme));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_card_template_get_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "trackFeedCardTemplateGetCard", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LJFF(Aweme aweme, String str, EventMapBuilder eventMapBuilder) {
        Map mapLJI;
        try {
            AbsAlienCardTemplateHolderFactory absAlienCardTemplateHolderFactoryLIZ = C1675200taN.LIZ(aweme);
            if (absAlienCardTemplateHolderFactoryLIZ != null && (mapLJI = absAlienCardTemplateHolderFactoryLIZ.LJI(aweme, str)) != null) {
                for (Map.Entry entry : mapLJI.entrySet()) {
                    eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.uti.ali3", "injectBizCommonParams", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIIJ(Aweme aweme, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZIZ(eventMapBuilderNewBuilder, aweme);
        LJ(eventMapBuilderNewBuilder, aweme, str, null, null, "click_card");
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("panel_Type", "to_subscribe_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("subscribe_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "trackSubscribePanelClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LJIILJJIL(Aweme aweme, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZIZ(eventMapBuilderNewBuilder, aweme);
        LJ(eventMapBuilderNewBuilder, aweme, str, null, null, "click_card");
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("panel_Type", "cancel_subscribe_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("subscribe_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "trackUnSubscribePanelClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002a A[PHI: r6
      0x002a: PHI (r6v1 com.ss.ugc.aweme.FeedCardEventTrackInfo) = 
      (r6v0 com.ss.ugc.aweme.FeedCardEventTrackInfo)
      (r6v4 com.ss.ugc.aweme.FeedCardEventTrackInfo)
      (r6v4 com.ss.ugc.aweme.FeedCardEventTrackInfo)
      (r6v4 com.ss.ugc.aweme.FeedCardEventTrackInfo)
     binds: [B:22:0x0027, B:10:0x000f, B:12:0x0013, B:14:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041 A[Catch: Exception -> 0x004f, LOOP:0: B:26:0x003b->B:28:0x0041, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x004f, blocks: (B:25:0x002d, B:26:0x003b, B:28:0x0041), top: B:64:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIJJI(com.ss.android.ugc.aweme.feed.model.Aweme r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1675190taM.LJIIJJI(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002a A[PHI: r6
      0x002a: PHI (r6v1 com.ss.ugc.aweme.FeedCardEventTrackInfo) = 
      (r6v0 com.ss.ugc.aweme.FeedCardEventTrackInfo)
      (r6v4 com.ss.ugc.aweme.FeedCardEventTrackInfo)
      (r6v4 com.ss.ugc.aweme.FeedCardEventTrackInfo)
      (r6v4 com.ss.ugc.aweme.FeedCardEventTrackInfo)
     binds: [B:22:0x0027, B:10:0x000f, B:12:0x0013, B:14:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041 A[Catch: Exception -> 0x004f, LOOP:0: B:26:0x003b->B:28:0x0041, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x004f, blocks: (B:25:0x002d, B:26:0x003b, B:28:0x0041), top: B:66:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIILIIL(com.ss.android.ugc.aweme.feed.model.Aweme r10, java.lang.String r11, long r12, java.lang.Boolean r14) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1675190taM.LJIILIIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, long, java.lang.Boolean):void");
    }

    public static final void LJII(Aweme aweme, String str, String str2, String str3, String str4) {
        Boolean boolValueOf;
        Integer num;
        String aid;
        String str5;
        Boolean boolValueOf2;
        String str6;
        String str7;
        String str8;
        String str9;
        LogPbBean logPbBean;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardLynxConfig feedCardLynxConfig;
        FeedEventCardInfo feedEventCardInfo2;
        FeedEventCardInfo feedEventCardInfo3;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        FeedEventCardInfo feedEventCardInfo4;
        FeedCardTemplateInfo feedCardTemplateInfo3;
        FeedCardEventPushConfig feedCardEventPushConfig;
        FeedEventCardInfo feedEventCardInfo5;
        FeedCardTemplateInfo feedCardTemplateInfo4;
        FeedEventCardInfo feedEventCardInfo6;
        FeedEventCardInfo feedEventCardInfo7;
        FeedCardTemplateInfo feedCardTemplateInfo5;
        if (aweme != null && (feedEventCardInfo7 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo5 = feedEventCardInfo7.feedCardTemplate) != null) {
            boolValueOf = Boolean.valueOf(feedCardTemplateInfo5.usePitaya);
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            num = 1;
        } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            num = 0;
        } else {
            num = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        JSONObject jSONObjectLIZIZ = LIZIZ(eventMapBuilderNewBuilder, aweme);
        if (jSONObjectLIZIZ != null) {
            LIZ(eventMapBuilderNewBuilder, jSONObjectLIZIZ);
        }
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str2);
        if (str4 == null) {
            if (aweme != null && (feedEventCardInfo6 = aweme.feedEventCardInfo) != null) {
                str4 = feedEventCardInfo6.businessId;
            } else {
                str4 = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("business_id", str4);
        if (aweme != null && (feedEventCardInfo5 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo4 = feedEventCardInfo5.feedCardTemplate) != null) {
            str5 = feedCardTemplateInfo4.feedCardUuid;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("feed_card_uuid", str5);
        if (aweme != null && (feedEventCardInfo4 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo3 = feedEventCardInfo4.feedCardTemplate) != null && (feedCardEventPushConfig = feedCardTemplateInfo3.eventPushConfig) != null) {
            boolValueOf2 = Boolean.valueOf(feedCardEventPushConfig.enable);
        } else {
            boolValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_bytelink_subscribe", boolValueOf2);
        if (aweme != null) {
            str6 = aweme.alienCardSource;
        } else {
            str6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("source", str6);
        Set<String> set = C1675600tb1.LIZ;
        eventMapBuilderNewBuilder.appendParam("card_impl_type", C1675600tb1.LIZ(aweme));
        eventMapBuilderNewBuilder.appendParam("use_pitaya", num);
        if (aweme != null && (feedEventCardInfo3 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo2 = feedEventCardInfo3.feedCardTemplate) != null && (feedCardEventTrackInfo = feedCardTemplateInfo2.eventTrack) != null) {
            str7 = feedCardEventTrackInfo.transType;
        } else {
            str7 = null;
        }
        eventMapBuilderNewBuilder.appendParam("trans_type", str7);
        if (aweme != null && (feedEventCardInfo2 = aweme.feedEventCardInfo) != null) {
            str8 = feedEventCardInfo2.schema;
        } else {
            str8 = null;
        }
        eventMapBuilderNewBuilder.appendParam("schema", str8);
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardLynxConfig = feedCardTemplateInfo.lynxConfig) != null) {
            str9 = feedCardLynxConfig.dynamicUrl;
        } else {
            str9 = null;
        }
        eventMapBuilderNewBuilder.appendParam("dynamic_url", str9);
        if (str3 == null) {
            if (aweme != null && (logPbBean = aweme.logPb) != null) {
                str3 = logPbBean.getImprId();
            } else {
                str3 = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", str3);
        eventMapBuilderNewBuilder.appendParam("main_card_type", C1675600tb1.LIZIZ(aweme));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_card_template_filter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "trackFeedCardTemplateFilter", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002a A[PHI: r7
      0x002a: PHI (r7v1 com.ss.ugc.aweme.FeedCardEventTrackInfo) = 
      (r7v0 com.ss.ugc.aweme.FeedCardEventTrackInfo)
      (r7v3 com.ss.ugc.aweme.FeedCardEventTrackInfo)
      (r7v3 com.ss.ugc.aweme.FeedCardEventTrackInfo)
      (r7v3 com.ss.ugc.aweme.FeedCardEventTrackInfo)
     binds: [B:22:0x0027, B:10:0x000f, B:12:0x0013, B:14:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041 A[Catch: Exception -> 0x00a4, LOOP:0: B:26:0x003b->B:28:0x0041, LOOP_END, TryCatch #0 {Exception -> 0x00a4, blocks: (B:25:0x002d, B:26:0x003b, B:28:0x0041, B:29:0x004f, B:31:0x005b, B:32:0x0082, B:34:0x0088, B:35:0x009c), top: B:90:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b A[Catch: Exception -> 0x00a4, TryCatch #0 {Exception -> 0x00a4, blocks: (B:25:0x002d, B:26:0x003b, B:28:0x0041, B:29:0x004f, B:31:0x005b, B:32:0x0082, B:34:0x0088, B:35:0x009c), top: B:90:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme r10, java.lang.String r11, java.lang.String r12, java.lang.Long r13, java.lang.Boolean r14) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1675190taM.LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, java.lang.Long, java.lang.Boolean):void");
    }

    public static final void LJ(EventMapBuilder eventMapBuilder, Aweme aweme, String str, String str2, String str3, String str4) {
        Boolean boolValueOf;
        Integer num;
        String aid;
        FeedEventCardInfo feedEventCardInfo;
        LogPbBean logPbBean;
        FeedEventCardInfo feedEventCardInfo2;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        String str5;
        FeedEventCardInfo feedEventCardInfo3;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        if (aweme != null && (feedEventCardInfo3 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo2 = feedEventCardInfo3.feedCardTemplate) != null) {
            boolValueOf = Boolean.valueOf(feedCardTemplateInfo2.usePitaya);
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            num = 1;
        } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            num = 0;
        } else {
            num = null;
        }
        if (aweme != null && (feedEventCardInfo2 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo2.feedCardTemplate) != null && (feedCardEventTrackInfo = feedCardTemplateInfo.eventTrack) != null && (str5 = feedCardEventTrackInfo.businessInfo) != null) {
            try {
                JSONObject jSONObject = new JSONObject(str5);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eventMapBuilder.appendParam(next, jSONObject.optString(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.uti.ali3", "appancompar", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        eventMapBuilder.appendParam("enter_from", str);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilder.appendParam("card_unique_id", aid);
        if (str2 == null) {
            if (aweme != null && (logPbBean = aweme.logPb) != null) {
                str2 = logPbBean.getImprId();
            } else {
                str2 = null;
            }
        }
        eventMapBuilder.appendParam("impr_id", str2);
        eventMapBuilder.appendParam("is_pitaya", num);
        if (str3 == null) {
            if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null) {
                str3 = feedEventCardInfo.businessId;
            } else {
                str3 = null;
            }
        }
        eventMapBuilder.appendParam("business_id", str3);
        eventMapBuilder.appendParam("enter_type", str4);
    }
}
