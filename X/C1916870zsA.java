package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.webkit.URLUtil;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.Jato;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zsA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916870zsA implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "DitoRouterInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
        if (!Intrinsics.areEqual(routeIntent.getScheme(), "aweme")) {
            return false;
        }
        if (!Intrinsics.areEqual(routeIntent.getHost(), "dito") && !Intrinsics.areEqual(routeIntent.getHost(), "dito_popup")) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        boolean z;
        Context applicationContext;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
        Intent extra = routeIntent.getExtra();
        if (extra == null) {
            return false;
        }
        extra.putExtra("dito_trace_session_id", C167H.LIZJ());
        extra.putExtra("activity_create_timestamp", SystemClock.elapsedRealtime());
        if (Intrinsics.areEqual(routeIntent.getHost(), "dito")) {
            String stringExtra = extra.getStringExtra("request_path");
            if (stringExtra != null && stringExtra.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z && URLUtil.isNetworkUrl(stringExtra)) {
                String stringExtra2 = extra.getStringExtra(Scene.SCENE_SERVICE);
                if (stringExtra2 != null && stringExtra2.length() != 0) {
                    C1916840zs7.LIZ();
                    C1917110zsY.LIZ();
                    Jato.requestBlockGc(2000L);
                    if (context instanceof Activity) {
                        applicationContext = context;
                    } else {
                        applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    Intent intent = new Intent(applicationContext, (Class<?>) DitoContainerActivity.class);
                    intent.putExtras(routeIntent.getExtra());
                    if (!(applicationContext instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("argument scene not valid:");
                    sb.append(stringExtra);
                    C2126308Eo.LIZ("RouteInterceptor", StringBuilderCache.release(sb));
                    return false;
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("argument request_path not valid:");
                sb2.append(stringExtra);
                C2126308Eo.LIZ("RouteInterceptor", StringBuilderCache.release(sb2));
                return false;
            }
        }
        Intrinsics.areEqual(routeIntent.getHost(), "dito_popup");
        return true;
    }
}
