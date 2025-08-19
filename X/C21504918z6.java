package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor_data.model.AdData;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18z6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21504918z6 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LJ(String msg) {
        InterfaceC21505018z7 interfaceC21505018z7;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C190B c190bLIZ = C21505118z8.LIZ.LIZ();
        if (c190bLIZ != null && (interfaceC21505018z7 = c190bLIZ.LJI) != null && interfaceC21505018z7.isEnable()) {
            interfaceC21505018z7.LIZ(msg);
        }
    }

    @JvmStatic
    public static final void LIZIZ(String tag, String msg) {
        InterfaceC21505018z7 interfaceC21505018z7;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C190B c190bLIZ = C21505118z8.LIZ.LIZ();
        if (c190bLIZ != null && (interfaceC21505018z7 = c190bLIZ.LJI) != null && interfaceC21505018z7.isEnable()) {
            interfaceC21505018z7.error(tag, msg);
        }
    }

    @JvmStatic
    public static final void LIZLLL(String tag, String msg) {
        InterfaceC21505018z7 interfaceC21505018z7;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C190B c190bLIZ = C21505118z8.LIZ.LIZ();
        if (c190bLIZ != null && (interfaceC21505018z7 = c190bLIZ.LJI) != null && interfaceC21505018z7.isEnable()) {
            interfaceC21505018z7.info(tag, msg);
        }
    }

    @JvmStatic
    public static final JSONObject LIZJ(AdData adData, String str) throws JSONException {
        Object creativeId;
        Object objOptString;
        JSONObject jSONObject = new JSONObject();
        Object obj = "";
        if (adData == null || (creativeId = adData.getCreativeId()) == null) {
            creativeId = "";
        }
        jSONObject.put("creative_id", creativeId);
        Object obj2 = null;
        if (str == null) {
            objOptString = null;
        } else {
            try {
                objOptString = new JSONObject(str).optString("req_id");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.api.log.MannorALogAbility", "getBaseLogMsg", "java/lang/Throwable", ProfileManager.VERSION);
                objOptString = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objOptString);
            }
        }
        Result.m1866constructorimpl(objOptString);
        if (!Result.m1872isFailureimpl(objOptString)) {
            obj2 = objOptString;
        }
        if (obj2 != null) {
            obj = obj2;
        }
        jSONObject.put("req_id", obj);
        return jSONObject;
    }

    @JvmStatic
    public static final String LIZ(String node, String stage, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(stage, "stage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(node);
        sb.append(' ');
        sb.append(stage);
        sb.append(']');
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        if (jSONObject != null) {
            sb2.append("[info]");
            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }
}
