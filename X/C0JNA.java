package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JNA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JNA {
    public static String LIZ = "";
    public static long LIZIZ;

    public static void LIZ(BdpAppContext bdpAppContext, String str, String str2, final C0JNG c0jng) {
        if (bdpAppContext == null) {
            if (c0jng != null) {
                c0jng.LIZIZ("");
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                C0JNK c0jnk = new C0JNK();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append("dycloud.volces.com");
                sb.append("/api/gateway/cloudcode2session/?cloud_code=");
                sb.append(str);
                sb.append("&cloud_acode=");
                sb.append(str2);
                c0jnk.LIZ(StringBuilderCache.release(sb));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("content-type", "application/json");
                jSONObject.put("X-TT-APPID", bdpAppContext.getAppInfo().getAppId());
                c0jnk.LIZJ = jSONObject;
                c0jnk.LIZIZ = "GET";
                c0jnk.LJFF = true;
                c0jnk.LJ = true;
                C2228681C4p.LIZIZ(bdpAppContext, c0jnk, new C0JNH() { // from class: X.0JN9
                    @Override // X.C0JNH
                    public final void onResult(C0JNI requestResult) {
                        Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                        JSONObject jSONObject2 = requestResult.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onLoginCode2Sid resultJson = ");
                        sb2.append(jSONObject2);
                        sb2.append(' ');
                        BdpLogger.d("DyCloudSidManager", StringBuilderCache.release(sb2));
                        if (Intrinsics.areEqual(jSONObject2.optString("state"), "success")) {
                            JSONObject jSONObject3 = new JSONObject(jSONObject2.optString("data"));
                            if (jSONObject3.optInt("status_code") == 0) {
                                JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("data");
                                if (jSONObjectOptJSONObject == null) {
                                    jSONObjectOptJSONObject = new JSONObject();
                                }
                                String strOptString = jSONObjectOptJSONObject.optString("sid");
                                if (strOptString == null) {
                                    strOptString = "";
                                }
                                C0JNA.LIZ = strOptString;
                                String strOptString2 = jSONObjectOptJSONObject.optString("expire_in");
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "responseData.optString(\"expire_in\")");
                                C0JNA.LIZIZ = Long.parseLong(strOptString2);
                                C0JNG c0jng2 = c0jng;
                                if (c0jng2 != null) {
                                    c0jng2.LIZIZ(C0JNA.LIZ);
                                    return;
                                }
                                return;
                            }
                        }
                        String strLIZIZ = requestResult.LIZIZ();
                        C0JNG c0jng3 = c0jng;
                        if (c0jng3 != null) {
                            C0JND c0jnd = C0JNF.LIZJ;
                            c0jnd.LIZ(strLIZIZ);
                            c0jng3.LIZ(c0jnd);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("codeToSessionId failed ");
                        sb3.append(strLIZIZ);
                        BdpLogger.e("DyCloudSidManager", StringBuilderCache.release(sb3));
                    }
                });
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.se.dyc.dyc1", "codtsesid", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("DyCloudSidManager", "codeToSessionId Exception", e);
                if (c0jng != null) {
                    C0JND c0jnd = C0JNF.LJ;
                    c0jnd.LIZ(String.valueOf(e.getMessage()));
                    c0jng.LIZ(c0jnd);
                    return;
                }
                return;
            }
        }
        if (c0jng != null) {
            c0jng.LIZIZ("");
        }
    }
}
