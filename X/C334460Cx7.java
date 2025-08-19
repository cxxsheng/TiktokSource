package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.response.anchorv3.AdInfoStruct;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardLiveStruct;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Cx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334460Cx7 {
    public static final C334460Cx7 LIZ = new C334460Cx7();

    public static void LIZJ(String trackLabel, AdInfoStruct adInfoStruct) {
        String rawData;
        JSONObject jSONObjectLJIJI;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        Object objCreateFailure = null;
        ArrayList arrayList = null;
        objCreateFailure = null;
        objCreateFailure = null;
        if (adInfoStruct == null) {
            rawData = null;
        } else {
            try {
                rawData = adInfoStruct.getRawData();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.ut.com93", "lguladtraint1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(rawData);
        if (strTakeIfNotEmpty != null && (jSONObjectLJIJI = C337620D5h.LJIJI(strTakeIfNotEmpty)) != null && (jSONObjectOptJSONObject = jSONObjectLJIJI.optJSONObject("raw_ad_data")) != null) {
            int i = 0;
            if (Intrinsics.areEqual(trackLabel, "show")) {
                C334460Cx7 c334460Cx7 = LIZ;
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("track_url_list");
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "optJSONArray(...)");
                c334460Cx7.getClass();
                arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                while (i < length) {
                    String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    arrayList.add(string);
                    i++;
                }
            } else if (Intrinsics.areEqual(trackLabel, "click")) {
                C334460Cx7 c334460Cx72 = LIZ;
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("click_track_url_list");
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray2, "optJSONArray(...)");
                c334460Cx72.getClass();
                arrayList = new ArrayList();
                int length2 = jSONArrayOptJSONArray2.length();
                while (i < length2) {
                    String string2 = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    arrayList.add(string2);
                    i++;
                }
            }
            ECEventService.INSTANCE.logAdTrack(trackLabel, arrayList, Long.valueOf(jSONObjectOptJSONObject.optLong("creative_id")), jSONObjectOptJSONObject.optString("log_extra"));
            objCreateFailure = Unit.INSTANCE;
        }
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    public static void LIZIZ(String label, C332620Cu9 c332620Cu9, Long l, String str) {
        Object objCreateFailure;
        String rawData;
        JSONObject jSONObjectLJIJI;
        JSONObject jSONObjectOptJSONObject;
        AdInfoStruct adInfoStructLIZ;
        ItemCardLiveStruct itemCardLiveStructLIZIZ;
        Intrinsics.checkNotNullParameter(label, "label");
        try {
            HashMap map = new HashMap();
            if (c332620Cu9 != null && (itemCardLiveStructLIZIZ = c332620Cu9.LIZIZ()) != null) {
                String uid = itemCardLiveStructLIZIZ.getUid();
                if (uid == null) {
                    uid = "";
                }
                map.put("anchor_id", uid);
                String roomId = itemCardLiveStructLIZIZ.getRoomId();
                if (roomId == null) {
                    roomId = "";
                }
                map.put("room_id", roomId);
            }
            objCreateFailure = null;
            if (c332620Cu9 == null || (adInfoStructLIZ = c332620Cu9.LIZ()) == null) {
                rawData = null;
            } else {
                rawData = adInfoStructLIZ.getRawData();
            }
            String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(rawData);
            if (strTakeIfNotEmpty != null && (jSONObjectLJIJI = C337620D5h.LJIJI(strTakeIfNotEmpty)) != null && (jSONObjectOptJSONObject = jSONObjectLJIJI.optJSONObject("raw_ad_data")) != null) {
                C0DCU c0dcu = C0DCU.LIZ;
                String strOptString = jSONObjectOptJSONObject.optString("creative_id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                long jOptLong = jSONObjectOptJSONObject.optLong("group_id");
                String strOptString2 = jSONObjectOptJSONObject.optString("log_extra");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                c0dcu.getClass();
                JSONObject extra = C0DCU.LIZIZ(l, strOptString2, C0DCU.LIZ("", map), str);
                Intrinsics.checkNotNullParameter(extra, "extra");
                Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
                if (applicationContext != null) {
                    ECEventService.INSTANCE.logV1(applicationContext, "feed_ad", label, strOptString, jOptLong, extra);
                }
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.ut.com93", "lguladint1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    public static void LIZ(ECAdLogExtra adLogExtra, String promotionId, int i, long j, long j2, String label) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(adLogExtra, "adLogExtra");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(label, "label");
        HashMap map = new HashMap();
        map.put("commodity_id", promotionId);
        map.put("commodity_type", String.valueOf(i));
        map.put("commodity_price", Long.valueOf(j));
        map.put("click_buy_time", Long.valueOf(System.currentTimeMillis()));
        map.put("commodity_duration", Long.valueOf(j2));
        if (!TextUtils.isEmpty("large_stabilization")) {
            map.put("page_source", "large_stabilization");
        }
        C0DCU c0dcu = C0DCU.LIZ;
        String logExtra = adLogExtra.getLogExtra();
        String adExtraData = adLogExtra.getAdExtraData();
        c0dcu.getClass();
        JSONObject jSONObjectLIZIZ = C0DCU.LIZIZ(null, logExtra, C0DCU.LIZ(adExtraData, map), null);
        String creativeId = adLogExtra.getCreativeId();
        creativeId.toString();
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(adLogExtra.getGroupId());
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        C0DCU.LJ(jLongValue, label, creativeId, jSONObjectLIZIZ);
    }
}
