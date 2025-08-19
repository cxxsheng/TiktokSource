package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.download.DownloadInfoFactory;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11Sf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19545411Sf {
    public static final /* synthetic */ int LIZ = 0;

    public static C19545211Sd LIZ(int i, JSONObject params) {
        String strOptString;
        String strOptString2;
        Object objCreateFailure;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        String string;
        JsonElement jsonElement2;
        JsonObject asJsonObject2;
        String string2;
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("tag_info");
        Unit unit = null;
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
                String strOptString3 = jSONObject.optString("tag_name");
                if (TextUtils.isEmpty(strOptString3) && strOptString3 != null) {
                    arrayList.add(strOptString3);
                }
            }
        }
        DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
        String strOptString4 = jSONObjectOptJSONObject.optString("unified_game_id");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("location");
        if (jSONObjectOptJSONObject2 == null || (strOptString = jSONObjectOptJSONObject2.optString("current_page")) == null) {
            strOptString = "game_center";
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("location");
        if (jSONObjectOptJSONObject3 == null || (strOptString2 = jSONObjectOptJSONObject3.optString("current_page")) == null) {
            strOptString2 = "game_center";
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params);
        String strOptString5 = params.optString("eventTag");
        Object obj = "";
        if (strOptString5 == null) {
            strOptString5 = "";
        }
        try {
            objCreateFailure = params.optString("reportParams");
            if (objCreateFailure == null) {
                objCreateFailure = "";
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam1.DownloadInfoFromGameCenter", "budowi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        C19545211Sd c19545211SdLIZIZ = DownloadInfoFactory.LIZIZ(downloadInfoFactory, strOptString4, arrayList, false, "", "", strOptString, strOptString2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, Integer.valueOf(i), strOptString5, 2, "", "", "", null, null, null, null, null, 2L, ProfileManager.VERSION, null, null, null, null, null, null, "", null, (String) obj, null, null, -135823360, 27);
        String str = c19545211SdLIZIZ.LJFF;
        if (str != null && StringsKt__StringsKt.isBlank(str)) {
            c19545211SdLIZIZ.LJFF = "game_center";
        }
        c19545211SdLIZIZ.LJ = false;
        C11MH c11mh = c19545211SdLIZIZ.LJLJL;
        c11mh.LIZ = false;
        c11mh.LIZLLL = true;
        String strOptString6 = jSONObjectOptJSONObject.optString("official_enter_from");
        Intrinsics.checkNotNull(strOptString6);
        if (strOptString6.length() > 0) {
            c19545211SdLIZIZ.LJIILIIL = strOptString6;
            c19545211SdLIZIZ.LJIILJJIL = strOptString6;
            c19545211SdLIZIZ.LJJLJ = true;
        }
        c19545211SdLIZIZ.LJJLIL = true;
        c19545211SdLIZIZ.LJJLJLI = true;
        c19545211SdLIZIZ.LJJIJL = 0;
        try {
            String strOptString7 = params.optString("reportParams");
            if (strOptString7 != null && UtilsKt.LIZIZ(strOptString7) && (jsonElement2 = C19776212Iz.LIZLLL.parse(strOptString7)) != null && (asJsonObject2 = jsonElement2.getAsJsonObject()) != null && (!asJsonObject2.isJsonNull())) {
                for (String str2 : asJsonObject2.keySet()) {
                    JsonElement jsonElement3 = asJsonObject2.get(str2);
                    if (jsonElement3 != null) {
                        HashMap<String, String> map = c19545211SdLIZIZ.LIZJ;
                        if (jsonElement3.isJsonPrimitive()) {
                            string2 = jsonElement3.getAsString();
                        } else {
                            string2 = jsonElement3.toString();
                        }
                        map.put(str2, string2);
                    }
                }
            }
            String strOptString8 = params.optString("viewTrackInfo");
            if (strOptString8 != null && UtilsKt.LIZIZ(strOptString8) && (jsonElement = C19776212Iz.LIZLLL.parse(strOptString8)) != null && (asJsonObject = jsonElement.getAsJsonObject()) != null && (!asJsonObject.isJsonNull())) {
                for (String str3 : asJsonObject.keySet()) {
                    JsonElement jsonElement4 = asJsonObject.get(str3);
                    if (jsonElement4 != null) {
                        HashMap<String, String> map2 = c19545211SdLIZIZ.LIZIZ;
                        if (jsonElement4.isJsonPrimitive()) {
                            string = jsonElement4.getAsString();
                        } else {
                            string = jsonElement4.toString();
                        }
                        map2.put(str3, string);
                    }
                }
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
            return c19545211SdLIZIZ;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.gam1.DownloadInfoFromGameCenter", "budowi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
            return c19545211SdLIZIZ;
        }
    }
}
