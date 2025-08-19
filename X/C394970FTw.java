package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.SubScribeManagerDetailPageEnterParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394970FTw implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "CommonSubscribeManageDetailInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("//");
        String path = null;
        if (routeIntent != null) {
            host = routeIntent.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        if (routeIntent != null) {
            path = routeIntent.getPath();
        }
        sb.append(path);
        return Intrinsics.areEqual(StringBuilderCache.release(sb), "//common/subscribe/manage/detail");
    }

    public final void LIZ(Context context, RouteIntent routeIntent) {
        Bundle extras;
        Set<String> setKeySet;
        if (context == null || routeIntent == null) {
            return;
        }
        C0FV4.LIZIZ("CommonSubscribePageRouteIntercept", "CommonSubScribeDetailPageIntercept");
        Intent extra = routeIntent.getExtra();
        if (extra != null) {
            extras = extra.getExtras();
        } else {
            extras = null;
        }
        SubScribeManagerDetailPageEnterParam subScribeManagerDetailPageEnterParam = new SubScribeManagerDetailPageEnterParam(null, null, null, null, NitaOptAB.OPEN_ALL);
        if (extras != null && (setKeySet = extras.keySet()) != null) {
            for (String str : setKeySet) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setParam, key = ");
                sb.append(str);
                sb.append(", value = ");
                sb.append(extras.get(str));
                C0FV4.LIZIZ("CommonSubscribePageRouteIntercept", StringBuilderCache.release(sb));
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -818786127) {
                        if (iHashCode != -111486921) {
                            if (iHashCode == 235400871 && str.equals("service_account_name")) {
                                subScribeManagerDetailPageEnterParam.LIZLLL = extras.getString(str);
                            }
                        } else if (str.equals("service_account_id")) {
                            subScribeManagerDetailPageEnterParam.LIZJ = extras.getString(str);
                        }
                    } else if (str.equals("enter_from")) {
                        subScribeManagerDetailPageEnterParam.LIZIZ = extras.getString(str);
                    }
                }
            }
        }
        C389490F8u.LIZ(subScribeManagerDetailPageEnterParam);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(final android.content.Context r8, final com.bytedance.router.RouteIntent r9) {
        /*
            r7 = this;
            java.lang.String r5 = "trigger_time"
            r1 = 0
            if (r9 == 0) goto L23
            android.content.Intent r0 = r9.getExtra()
            if (r0 == 0) goto L16
            long r3 = r0.getLongExtra(r5, r1)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L23
            if (r9 == 0) goto L23
        L16:
            android.content.Intent r2 = r9.getExtra()
            if (r2 == 0) goto L23
            long r0 = android.os.SystemClock.elapsedRealtime()
            r2.putExtra(r5, r0)
        L23:
            r6 = 0
            com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeManager$ServiceEnableReason r1 = com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeManager.LIZIZ(r6)
            java.lang.String r0 = "reason"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeManager$ServiceEnableReason r0 = com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeManager.ServiceEnableReason.ENABLE
            r5 = 1
            if (r1 != r0) goto L3d
            r0 = 1
        L33:
            java.lang.String r4 = "CommonSubscribeManageDetailInterceptor"
            if (r0 != 0) goto L3f
            java.lang.String r0 = "enableService: false"
            X.C0FV4.LIZIZ(r4, r0)
            return r5
        L3d:
            r0 = 0
            goto L33
        L3f:
            r3 = 0
            if (r9 == 0) goto L85
            android.content.Intent r1 = r9.getExtra()
            if (r1 == 0) goto L76
            java.lang.String r0 = "enter_from"
            java.lang.String r2 = r1.getStringExtra(r0)
        L4e:
            android.content.Intent r1 = r9.getExtra()
            if (r1 == 0) goto L5a
            java.lang.String r0 = "service_account_id"
            java.lang.String r3 = r1.getStringExtra(r0)
        L5a:
            if (r2 == 0) goto L85
            if (r3 == 0) goto L85
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 != 0) goto L7a
            java.lang.String r0 = "isLogin: false"
            X.C0FV4.LIZIZ(r4, r0)
            X.1Cw5 r0 = new X.1Cw5
            r0.<init>()
            com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeManager.LIZ(r8, r0)
            return r5
        L76:
            r2 = r3
            if (r9 == 0) goto L5a
            goto L4e
        L7a:
            boolean r0 = X.C390120FBf.LIZ()
            if (r0 == 0) goto L84
            r7.LIZ(r8, r9)
            return r5
        L84:
            return r6
        L85:
            java.lang.String r0 = "isDataAvailable: false"
            X.C0FV4.LIZIZ(r4, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C394970FTw.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }
}
