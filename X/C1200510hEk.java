package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.0hEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200510hEk {
    public static String LIZ(C1207750hQQ c1207750hQQ) {
        String str;
        Object objCreateFailure;
        if (c1207750hQQ != null && (str = c1207750hQQ.LJIIIIZZ) != null) {
            try {
                objCreateFailure = new JSONObject(str).optString("enter_from_button");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.bi.ent1.SearchAiEntityParam$Companion", "parseEnterFromButton", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parseEnterFromButton, json[");
                sb.append(str);
                sb.append("] parse err!");
                C1200500hEj.LJ("SearchAiEntityParam", StringBuilderCache.release(sb), null);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = "";
            }
            String str2 = (String) objCreateFailure;
            if (str2 != null) {
                return str2;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("parseEnterFromButton, SearchAiEntityParam or extraLogData is null! this: ");
        sb2.append(c1207750hQQ);
        C1200500hEj.LJIIIIZZ("SearchAiEntityParam", StringBuilderCache.release(sb2));
        return "";
    }
}
