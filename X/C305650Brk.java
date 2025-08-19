package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Brk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305650Brk implements InterfaceC799950VJm {
    public static final C305650Brk LIZ = new C305650Brk();

    @Override // X.InterfaceC799950VJm
    public final void LIZIZ(String url, Map params) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        LIZ("//webview/", url, params);
    }

    @Override // X.InterfaceC799950VJm
    public final void LIZ(String schema, String url, Map params) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openWebPage:schema is ");
        sb.append(schema);
        sb.append(",url is ");
        sb.append(url);
        AccountLog.LIZJ("RouterDepend", StringBuilderCache.release(sb));
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(applicationContext, schema);
        if (!(applicationContext instanceof Activity)) {
            smartRouteBuildRoute.addFlags(268435456);
        }
        smartRouteBuildRoute.withParam("url", url);
        smartRouteBuildRoute.withParam("hide_nav_bar", true);
        for (Map.Entry entry : params.entrySet()) {
            smartRouteBuildRoute.withParam((String) entry.getKey(), (String) entry.getValue());
        }
        smartRouteBuildRoute.open();
    }
}
