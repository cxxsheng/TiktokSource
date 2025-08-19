package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11ua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19693311ua {
    public static final String LIZJ(JSONArray jSONArray) {
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        String str3 = "";
        try {
            if (jSONArray.length() > 0) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    String strOptString = jSONObject2.optString("game_id", "");
                    String strOptString2 = jSONObject2.optString("biz_id", "");
                    String strOptString3 = jSONObject2.optString("biz_mode", "");
                    String strOptString4 = jSONObject2.optString("biz_type", "");
                    if (!Intrinsics.areEqual(strOptString4, "0") && Intrinsics.areEqual(strOptString4, ProfileManager.VERSION)) {
                        str = "star";
                    } else {
                        str = "douyingame";
                    }
                    String strOptString5 = jSONObject2.optString("biz_extra", "");
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("biz_id", strOptString2);
                    jSONObject3.put("biz_type", str);
                    jSONObject3.put("biz_mode", strOptString3);
                    jSONObject3.put("biz_extra", strOptString5);
                    JSONObject jSONObject4 = new JSONObject(jSONObject2.optString("game_attr", ""));
                    Iterator<String> itKeys = jSONObject4.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject3.put(next, jSONObject4.opt(next));
                    }
                    String strOptString6 = jSONObject3.optString("game_platform", "");
                    if (Intrinsics.areEqual(strOptString6, "2")) {
                        str2 = "mini";
                    } else if (Intrinsics.areEqual(strOptString6, "3")) {
                        str2 = "mini_play";
                    } else {
                        str2 = "app";
                    }
                    jSONObject3.put("game_platform", str2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append('_');
                    sb.append(strOptString);
                    jSONObject.put(StringBuilderCache.release(sb), jSONObject3);
                }
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            try {
                Result.m1866constructorimpl(Unit.INSTANCE);
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (Throwable th) {
                th = th;
                str3 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.ut.gam31", "gtragai", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return str3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final String LIZIZ(Aweme aweme, String str) {
        if (aweme != null && aweme.getAwemeType() == 68 && Intrinsics.areEqual(str, "click_comment")) {
            return "click_graphic";
        }
        return str;
    }

    public static final String LIZ(String str, String str2) {
        Object objCreateFailure;
        JSONArray jSONArray;
        int i;
        boolean z;
        try {
            jSONArray = new JSONArray();
            if (str != null) {
                if (str.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    str = null;
                }
                if (str != null) {
                    jSONArray = new JSONArray(new JSONObject(str).optString("simple_game_info_msg", ""));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.ut.gam31", "gpro6ins1id", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        int length = jSONArray.length();
        for (i = 0; i < length; i++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            if (Intrinsics.areEqual(jSONObject.optString("game_id", ""), str2)) {
                return jSONObject.optString("promote_instance_id", "");
            }
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        return null;
    }
}
