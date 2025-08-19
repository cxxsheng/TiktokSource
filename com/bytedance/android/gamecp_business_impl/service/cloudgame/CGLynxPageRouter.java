package com.bytedance.android.gamecp_business_impl.service.cloudgame;

import X.C12UU;
import X.C1EWE;
import X.C21632019eV;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.router.route.IRouteAction;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS165S1200000_39;

/* loaded from: classes35.dex */
public final class CGLynxPageRouter implements IRouteAction, IInterceptor {
    public static final C12UU Companion = new Object() { // from class: X.12UU
    };

    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "CGLynxPageRouter";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        String path;
        String host2;
        Uri uri;
        Uri uri2;
        Uri uri3;
        Uri uri4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("matchInterceptRules() host: ");
        String path2 = null;
        if (routeIntent != null && (uri4 = routeIntent.getUri()) != null) {
            host = uri4.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        sb.append(", path: ");
        if (routeIntent != null && (uri3 = routeIntent.getUri()) != null) {
            path = uri3.getPath();
        } else {
            path = null;
        }
        sb.append(path);
        C1EWE.LIZIZ(4, "CGLynxPageRouter", StringBuilderCache.release(sb));
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
            host2 = uri2.getHost();
        } else {
            host2 = null;
        }
        if (TextUtils.equals("gamecp_xplay_game", host2)) {
            if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                path2 = uri.getPath();
            }
            if (TextUtils.equals("/lynx_view", path2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        String url;
        C1EWE.LIZIZ(4, "CGLynxPageRouter", "onInterceptRoute()");
        Bundle extras = null;
        if (routeIntent != null) {
            url = routeIntent.getUrl();
            Intent extra = routeIntent.getExtra();
            if (extra != null) {
                extras = extra.getExtras();
            }
        } else {
            url = null;
        }
        open(context, url, extras);
        return true;
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema: ");
        sb.append(str);
        C1EWE.LIZIZ(4, "CGLynxPageRouter", StringBuilderCache.release(sb));
        C21632019eV.LIZ(new ALambdaS165S1200000_39(context, str, bundle, 13), AFLambdaS337S0000000_39.get$arr$(168));
        return null;
    }
}
