package X;

import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0kGJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316800kGJ implements IJavaMethod {
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg request, JSONObject jSONObject) {
        C1314450kCW c1314450kCW;
        Intrinsics.checkNotNullParameter(request, "request");
        JSONObject jSONObject2 = request.params;
        if (jSONObject2 == null) {
            return;
        }
        String strOptString = jSONObject2.optString("aid");
        String strOptString2 = jSONObject2.optString("primary_title");
        String strOptString3 = jSONObject2.optString("secondary_title");
        if ((strOptString == null || StringsKt__StringsKt.isBlank(strOptString)) && ((strOptString2 == null || StringsKt__StringsKt.isBlank(strOptString2)) && (strOptString3 == null || StringsKt__StringsKt.isBlank(strOptString3)))) {
            c1314450kCW = null;
        } else {
            c1314450kCW = new C1314450kCW(strOptString, strOptString2, strOptString3);
        }
        AntiAddictionNoticeComponent.a.getClass();
        C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
        String strOptString4 = jSONObject2.optString("remind_type");
        if (Intrinsics.areEqual(strOptString4, "sleep")) {
            c1317600kHb.LJIILJJIL(c1314450kCW);
        } else if (Intrinsics.areEqual(strOptString4, "rest")) {
            c1317600kHb.LJIILIIL(c1314450kCW);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCurrentSelectedVideo 无效类型 type=");
            sb.append(strOptString4);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
        }
        AntiAddictionNoticeComponent.LIZJ(false);
    }
}
