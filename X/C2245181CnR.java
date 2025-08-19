package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1CnR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245181CnR {
    public static final IInnerPushService LIZ = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);

    public static String LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str).optString("mob_push_type");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.inn.soc6", "gext1pusty", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZLLL(SocialNotificationContent socialNotificationContent) {
        String extraStr;
        List listLJ;
        boolean z;
        JSONArray jSONArrayOptJSONArray;
        InnerPushMessage message = socialNotificationContent.getMessage();
        if (message != null && (extraStr = message.getExtraStr()) != null) {
            try {
                try {
                    jSONArrayOptJSONArray = new JSONObject(extraStr).optJSONArray("effect_id");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.inn.soc6", "gpro4li", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (jSONArrayOptJSONArray != null) {
                    listLJ = LJ(jSONArrayOptJSONArray);
                } else {
                    listLJ = null;
                }
                if (listLJ != null && !listLJ.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return "";
                }
                return CollectionsKt___CollectionsKt.joinToString$default(listLJ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.soc.inn.soc6", "gpro4li", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return "";
    }

    public static List LJ(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objLJ = jSONArray.get(i);
            if (objLJ instanceof JSONArray) {
                objLJ = LJ((JSONArray) objLJ);
            } else if (objLJ instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) objLJ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        linkedHashMap.put(next, jSONObject.optString(next));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.inn.soc6", "tma", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
                objLJ = linkedHashMap;
            }
            Intrinsics.checkNotNull(objLJ);
            arrayList.add(objLJ);
        }
        return arrayList;
    }

    public static void LIZ(String str, String event, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(event, "event");
        if (str == null) {
            return;
        }
        try {
            Map map2 = (Map) ((Map) GsonUtil.fromJson(str, (Type) Map.class)).get(event);
            if (map2 != null) {
                map.putAll(map2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.inn.soc6", "apnore", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams LIZJ(com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, boolean r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2245181CnR.LIZJ(com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String):com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams");
    }
}
