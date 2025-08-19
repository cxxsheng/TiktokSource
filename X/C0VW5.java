package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.popview.forcelogin.LoginGuidingStrategyData;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VW5, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VW5 {
    public static String LIZ;
    public static final HashMap<String, C0VW8> LIZIZ = new HashMap<>();

    public static String LIZIZ() {
        if (LIZ == null) {
            LIZ = LoginGuidingStrategyData.LIZIZ().getString("key_original_data_cache", null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("originalData is ");
            sb.append(LIZ);
            AccountLog.LIZJ("StrategyManager", StringBuilderCache.release(sb));
        }
        return LIZ;
    }

    public static JSONObject LIZ(String loginMethod, String scene) {
        boolean z;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        Intrinsics.checkNotNullParameter(loginMethod, "loginMethod");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LIZ == null) {
            LIZ = LoginGuidingStrategyData.LIZIZ().getString("key_original_data_cache", null);
            AccountLog.LIZJ("StrategyManager", O.C("originalData is ", LIZ));
        }
        String str = LIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new JSONObject();
        }
        try {
            String str2 = LIZ;
            if (str2 == null) {
                str2 = "";
            }
            JSONObject jSONObject2 = new JSONObject(str2);
            JSONObject jSONObjectOptJSONObject6 = jSONObject2.optJSONObject("login_methods");
            if (jSONObjectOptJSONObject6 == null || (jSONObjectOptJSONObject5 = jSONObjectOptJSONObject6.optJSONObject(loginMethod)) == null || (jSONObject = jSONObjectOptJSONObject5.optJSONObject(MiPushMessage.KEY_EXTRA)) == null) {
                jSONObject = new JSONObject();
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObject2.optJSONObject("login_methods");
            if (jSONObjectOptJSONObject7 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject7.optJSONObject(loginMethod)) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("scenes")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(scene)) != null && (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject(MiPushMessage.KEY_EXTRA)) != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject4.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectOptJSONObject4.opt(next));
                }
                return jSONObject;
            }
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.log28.ut.str30", "gexi", "java/lang/Throwable", ProfileManager.VERSION);
            return new JSONObject();
        }
    }
}
