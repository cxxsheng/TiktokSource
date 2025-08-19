package X;

import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kGL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316820kGL implements IJavaMethod {
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg request, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(request, "request");
        JSONObject jSONObject2 = request.params;
        if (jSONObject2 == null) {
            return;
        }
        String type = jSONObject2.optString("remind_type");
        if (!Intrinsics.areEqual(type, "sleep") && !Intrinsics.areEqual(type, "rest")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setLastSelectedVideo 无效类型 type=");
            sb.append(type);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            return;
        }
        AntiAddictionNoticeComponent.a.getClass();
        C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
        c1317600kHb.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_user_config_cache_");
        sb2.append(type);
        sb2.append('_');
        sb2.append(c1317600kHb.LIZ);
        C1317600kHb.LJJJJJ.storeString(StringBuilderCache.release(sb2), jSONObject2.toString(0));
    }
}
