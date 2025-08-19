package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xoU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837710xoU implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "XrOpenCallRouterInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        if (routeIntent == null) {
            return false;
        }
        Uri uri = routeIntent.getUri();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uri.getHost());
        sb.append(uri.getPath());
        return Intrinsics.areEqual(StringBuilderCache.release(sb), "av_call_entrance");
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Uri uri;
        String string = null;
        if (routeIntent != null) {
            uri = routeIntent.getUri();
        } else {
            uri = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open onInterceptRoute， uri=");
        if (uri != null) {
            string = uri.toString();
        }
        sb.append(string);
        StringBuilderCache.release(sb);
        if (context != null && uri != null) {
            IExternalShareService shareService = ((IIMService) C1837670xoQ.LIZ(IIMService.class)).getShareService();
            Uri uri2 = routeIntent.getUri();
            Intrinsics.checkNotNullExpressionValue(uri2, "getUri(...)");
            shareService.LJLLL(context, uri2);
            return true;
        }
        return false;
    }
}
