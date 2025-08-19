package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bullet.VideoTranscodeTiming;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1BkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217721BkF {
    public static void LIZ(C2217731BkG latch, String params, C2218001Bkh c2218001Bkh) {
        JSONObject jSONObject;
        String strOptString;
        String str;
        int i;
        String str2;
        int i2;
        Intrinsics.checkNotNullParameter(latch, "latch");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            jSONObject = new JSONObject(params);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.VideoTranscodeHelper$Companion", "parseTranscodeData", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        String strOptString2 = null;
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("url");
        } else {
            strOptString = null;
        }
        if (strOptString != null) {
            C2218291BlA c2218291BlA = C2218291BlA.LIZ;
            if (c2218001Bkh != null) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            c2218291BlA.getClass();
            C2218291BlA.LJJ(i2, strOptString, "fe_script_transcode", false);
        }
        if (c2218001Bkh != null) {
            c2218001Bkh.LJIIJJI(System.currentTimeMillis());
        }
        if (latch.LJ) {
            C1181120gjT.LIZLLL("VideoTranscodeHelper", "receive video transcode data after time out");
            return;
        }
        String strOptString3 = jSONObject.optString("transcodeMark");
        if (!Intrinsics.areEqual(latch.LIZLLL, strOptString3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("transcode data mark error, native mark=");
            sb.append(latch.LIZLLL);
            sb.append(", fe mark=");
            sb.append(strOptString3);
            C1181120gjT.LIZLLL("VideoTranscodeHelper", StringBuilderCache.release(sb));
            return;
        }
        if (latch.LJFF) {
            return;
        }
        int iOptInt = jSONObject.optInt("success");
        String strOptString4 = jSONObject.optString("type");
        if (strOptString != null) {
            C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
            if (c2218001Bkh != null) {
                i = 0;
            } else {
                i = 1;
            }
            if (!Intrinsics.areEqual(strOptString4, "detail") && !Intrinsics.areEqual(strOptString4, "play")) {
                str2 = "unknown";
            } else {
                str2 = strOptString4;
            }
            c2218291BlA2.getClass();
            C2218291BlA.LJJIII(i, strOptString, str2);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("opt");
        if (jSONObjectOptJSONObject2 != null && (strOptString2 = jSONObjectOptJSONObject2.optString("timing")) != null) {
            str = strOptString2;
        } else {
            str = "";
        }
        latch.LJIIIZ = str;
        Intrinsics.checkNotNull(strOptString4);
        Intrinsics.checkNotNullParameter(strOptString4, "<set-?>");
        latch.LJII = strOptString4;
        if (iOptInt == 1) {
            latch.LIZJ = params;
            if (Intrinsics.areEqual(strOptString4, "play")) {
                if (!latch.LJIIIIZZ) {
                    latch.LJFF = false;
                    latch.LJI = 1;
                    if (!Intrinsics.areEqual(strOptString2, VideoTranscodeTiming.ON_FCP.getValue())) {
                        latch.LIZ(2);
                        return;
                    }
                    return;
                }
                latch.LJFF = true;
                latch.LJI = 0;
                latch.LIZ(1);
                return;
            }
            if (Intrinsics.areEqual(strOptString4, "detail")) {
                latch.LJFF = true;
                latch.LJI = 0;
                latch.LIZ(2);
                return;
            } else {
                latch.LJFF = false;
                latch.LJI = 3;
                if (Intrinsics.areEqual(strOptString2, VideoTranscodeTiming.ON_FCP.getValue())) {
                    return;
                }
                latch.LIZ(2);
                return;
            }
        }
        latch.LJFF = false;
        latch.LJI = 2;
        if (!Intrinsics.areEqual(strOptString2, VideoTranscodeTiming.ON_FCP.getValue())) {
            latch.LIZ(2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("VideoTranscodeJSBResult failed, data=");
        sb2.append(jSONObject);
        C1181120gjT.LIZLLL("VideoTranscodeHelper", StringBuilderCache.release(sb2));
    }
}
