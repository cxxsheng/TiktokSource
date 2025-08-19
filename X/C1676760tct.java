package X;

import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.alien_card.ab.OtherFeedAlienCardReverseExperiment;
import com.ss.android.ugc.aweme.feed.alien_card.frequency_control.FeedAlienCardControlUploadParams;
import com.ss.android.ugc.aweme.feed.alien_card.frequency_control.FeedAlienCardControlUploadParamsSettings;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0tct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676760tct {
    public static List LIZJ(InterfaceC1659530tB6 interfaceC1659530tB6, String str, int i) {
        ArrayList arrayList = new ArrayList();
        C1675550taw c1675550taw = C1675550taw.LIZ;
        c1675550taw.getClass();
        if (!C1675550taw.LIZ(i, interfaceC1659530tB6, str)) {
            arrayList.add("subscribe");
        }
        c1675550taw.getClass();
        if (!C1675550taw.LIZ(i, interfaceC1659530tB6, str)) {
            arrayList.add("activity");
        }
        c1675550taw.getClass();
        if (!C1675550taw.LIZ(i, interfaceC1659530tB6, str)) {
            arrayList.add("default");
        }
        return arrayList;
    }

    public static String LIZ(InterfaceC1659530tB6 interfaceC1659530tB6, String str, String str2) {
        if (((Boolean) FeedAlienCardControlUploadParamsSettings.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(str, "homepage_hot")) {
            try {
                JSONObject jSONObject = new JSONObject();
                FeedAlienCardControlUploadParams.LJ.getClass();
                jSONObject.put("feed_card_frequency_control_params", LIZIZ(interfaceC1659530tB6, str2, 0));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ali.fre12.fee138", "cfecarcliex", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        String json = GsonUtil.toJson(MapsKt__MapsKt.emptyMap());
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static JSONObject LIZIZ(InterfaceC1659530tB6 interfaceC1659530tB6, String str, int i) {
        String eventType;
        InterfaceC1023710cda interfaceC1023710cda;
        FeedParam paramP;
        if (interfaceC1659530tB6 != null && (paramP = interfaceC1659530tB6.getParamP()) != null) {
            eventType = paramP.getEventType();
        } else {
            eventType = null;
        }
        Keva kevaLIZ = C1024240ceR.LIZ(eventType, false);
        JSONObject jSONObject = new JSONObject();
        try {
            List listLIZJ = LIZJ(interfaceC1659530tB6, str, i);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) listLIZJ;
            if (arrayList2.size() < 3) {
                arrayList.add("feed_card_frequency_control");
            }
            if (Intrinsics.areEqual(eventType, "homepage_hot")) {
                interfaceC1023710cda = C01BN.LIZ;
            } else {
                interfaceC1023710cda = OtherFeedAlienCardReverseExperiment.LIZ;
            }
            if (interfaceC1023710cda.enable(eventType)) {
                arrayList2.clear();
                arrayList.add("feed_card_reverse");
            }
            if (C1011320cJb.LIZ) {
                arrayList2.clear();
                arrayList.add("low_power_downgrade");
            }
            FeedAlienCardControlUploadParams.FrequencyControlConfig frequencyControlConfig = new FeedAlienCardControlUploadParams.FrequencyControlConfig(null, null, null);
            if (C780720Ud9.LIZLLL(eventType)) {
                FeedAlienCardControlUploadParams.FrequencyControlConfigItem frequencyControlConfigItem = new FeedAlienCardControlUploadParams.FrequencyControlConfigItem(C780720Ud9.LIZIZ(eventType, str).LIZJ(eventType, str), C780720Ud9.LIZIZ(eventType, str).LIZIZ(eventType, str));
                frequencyControlConfig.setSubscribe(frequencyControlConfigItem);
                frequencyControlConfig.setActivity(frequencyControlConfigItem);
                frequencyControlConfig.setDefault(frequencyControlConfigItem);
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((ArrayList) listLIZJ).iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            jSONObject.put("can_show_card_type_list", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                jSONArray2.put((String) it2.next());
            }
            jSONObject.put("current_strategy", jSONArray2);
            long j = 1000;
            jSONObject.put("last_card_insert_timestamp", kevaLIZ.getLong("time_last_insert", 0L) / j);
            long j2 = kevaLIZ.getLong("time_card_show", 0L) / j;
            Object string = kevaLIZ.getString("time_biz_id", "");
            jSONObject.put("last_card_show_timestamp", j2);
            jSONObject.put("last_card_show_business_id", string);
            JSONObject jSONObject2 = new JSONObject();
            FeedAlienCardControlUploadParams.FrequencyControlConfigItem subscribe = frequencyControlConfig.getSubscribe();
            if (subscribe != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("vv_limit", subscribe.getVvLimit());
                jSONObject3.put("time_hours_limit", Float.valueOf(subscribe.getTimeHoursLimit()));
                jSONObject2.put("subscribe", jSONObject3);
            }
            FeedAlienCardControlUploadParams.FrequencyControlConfigItem activity = frequencyControlConfig.getActivity();
            if (activity != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("vv_limit", activity.getVvLimit());
                jSONObject4.put("time_hours_limit", Float.valueOf(activity.getTimeHoursLimit()));
                jSONObject2.put("activity", jSONObject4);
            }
            FeedAlienCardControlUploadParams.FrequencyControlConfigItem frequencyControlConfigItem2 = frequencyControlConfig.getDefault();
            if (frequencyControlConfigItem2 != null) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("vv_limit", frequencyControlConfigItem2.getVvLimit());
                jSONObject5.put("time_hours_limit", Float.valueOf(frequencyControlConfigItem2.getTimeHoursLimit()));
                jSONObject2.put("default", jSONObject5);
            }
            jSONObject.put("frequency_control_config", jSONObject2);
            Log log = Log.INSTANCE;
            String str2 = FeedAlienCardControlUploadParams.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("v1 control, enable: ");
            sb.append(C780720Ud9.LIZLLL(eventType));
            log.d(str2, StringBuilderCache.release(sb));
            Result.m1866constructorimpl(Unit.INSTANCE);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ali.fre12.fee138", "cupp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }
}
