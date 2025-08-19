package X;

import android.net.Uri;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0sJ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1626040sJ5 {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZIZ() {
        boolean z;
        String logExtra = LiveAdLog.inst().getLogExtra();
        if (logExtra != null) {
            if (logExtra.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                logExtra = null;
            }
            if (logExtra != null) {
                try {
                    return new JSONObject(logExtra);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.mes3.fra1.uti.com88", "glivadl", "java/lang/Exception", ProfileManager.VERSION);
                    SafetyGuard.ensureNotReachHere(e, "parse LiveAd extra fail by welfareAppLog");
                    return null;
                }
            }
        }
        return null;
    }

    public static List LIZLLL(JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objLJ = jSONArray.get(i);
            if (objLJ instanceof JSONArray) {
                objLJ = LIZLLL((JSONArray) objLJ);
            } else if (objLJ instanceof JSONObject) {
                objLJ = LJ((JSONObject) objLJ);
            }
            Intrinsics.checkNotNull(objLJ);
            arrayList.add(objLJ);
        }
        return arrayList;
    }

    public static Map LJ(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objLJ = jSONObject.get(next);
            if (objLJ instanceof JSONArray) {
                objLJ = LIZLLL((JSONArray) objLJ);
            } else if (objLJ instanceof JSONObject) {
                objLJ = LJ((JSONObject) objLJ);
            }
            map.put(next, objLJ);
        }
        return map;
    }

    @JvmStatic
    public static final Uri LIZJ(C0AE9 bottomRightCardArea) {
        String str;
        Uri.Builder builderAppendQueryParameter;
        Intrinsics.checkNotNullParameter(bottomRightCardArea, "bottomRightCardArea");
        C263020ACj c263020ACj = bottomRightCardArea.d;
        if (c263020ACj == null || (str = c263020ACj.b) == null) {
            return null;
        }
        int i = c263020ACj.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return Uri.parse(str);
            }
            return AnnieHelper.createH5SchemeByUrl(str);
        }
        Uri.Builder builderBuildUpon = AnnieHelper.createLynxSchemeByUrl(str).buildUpon();
        if (builderBuildUpon == null) {
            return null;
        }
        String str2 = c263020ACj.c;
        if (str2 == null) {
            str2 = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderBuildUpon.appendQueryParameter("fallback_url", AnnieHelper.createH5SchemeByUrl(str2).toString());
        if (builderAppendQueryParameter2 == null || (builderAppendQueryParameter = builderAppendQueryParameter2.appendQueryParameter("screen_size_adaptation", ProfileManager.VERSION)) == null) {
            return null;
        }
        return builderAppendQueryParameter.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0163 A[PHI: r3
      0x0163: PHI (r3v3 java.lang.Long) = (r3v2 java.lang.Long), (r3v7 java.lang.Long) binds: [B:80:0x015f, B:33:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0152 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.ies.sdk.widgets.DataCenter r6, X.C0AE9 r7, org.json.JSONObject r8) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1626040sJ5.LIZ(com.bytedance.ies.sdk.widgets.DataCenter, X.0AE9, org.json.JSONObject):void");
    }
}
