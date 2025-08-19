package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jt8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302430jt8 implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "XrEndCallRouterInterceptor";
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
        return Intrinsics.areEqual(StringBuilderCache.release(sb), "av_call_end");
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
        sb.append("end onInterceptRoute， uri=");
        if (uri != null) {
            string = uri.toString();
        }
        sb.append(string);
        StringBuilderCache.release(sb);
        if (context != null && uri != null) {
            XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("XrtcSdkProxy # endAvCall uri=");
            sb2.append(uri);
            xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb2), true);
            IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
            if (iXrtcSdkServiceLJ != null) {
                xrALogGlobal.LJ("XrtcEntrance", "XrtcSdkProxy # do endAvCall", true);
                iXrtcSdkServiceLJ.LJIJJ(context, uri);
                return true;
            }
            Logger.throwException(new RuntimeException("endAvCall, but service not found"));
            return true;
        }
        return false;
    }
}
