package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.anniex.biz.HunterBizPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0py5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536140py5 {
    public static final C1536140py5 LIZ = new C1536140py5();
    public static final Map<String, HunterBizPlugin> LIZIZ = new LinkedHashMap();

    public static void LIZ() {
        for (Map.Entry entry : ((LinkedHashMap) LIZIZ).entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hunter_plugin_id(");
            sb.append((String) entry.getKey());
            sb.append(") -> channel(");
            Uri uriLIZJ = ((HunterBizPlugin) entry.getValue()).LIZJ();
            Intrinsics.checkNotNullParameter(uriLIZJ, "<this>");
            sb.append(uriLIZJ.getQueryParameter("channel"));
            sb.append("), bundle(");
            Uri uriLIZJ2 = ((HunterBizPlugin) entry.getValue()).LIZJ();
            Intrinsics.checkNotNullParameter(uriLIZJ2, "<this>");
            sb.append(uriLIZJ2.getQueryParameter("bundle"));
            sb.append(')');
            C1536150py6.LIZ(StringBuilderCache.release(sb));
        }
    }

    public static HunterBizPlugin LIZIZ(String schema) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            Map<String, HunterBizPlugin> map = LIZIZ;
            Uri uri = Uri.parse(schema);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(schema)");
            objCreateFailure = (HunterBizPlugin) ((LinkedHashMap) map).get(C1561980qdl.LIZ(uri));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.biz.HunterBizPluginCenter", "plugin", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (HunterBizPlugin) objCreateFailure;
    }
}
