package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.campaign.coin.task.share.CoinShareTaskManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104990ekg implements IInterceptor {
    public CoinShareTaskManager a;
    public final String b;

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "CoinShareRouteInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    public C1104990ekg(CoinShareTaskManager coinShareTaskManager) {
        Intrinsics.checkNotNullParameter(coinShareTaskManager, "coinShareTaskManager");
        this.a = coinShareTaskManager;
        this.b = "aweme://land_tab?tabid=homepage_hot";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String url;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("CoinShareRouteInterceptor", "matchCoinTask");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        boolean z = false;
        if (routeIntent == null) {
            url = null;
        } else {
            try {
                url = routeIntent.getUrl();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.sha.coi8", "matcoita", "java/lang/Exception", ProfileManager.VERSION);
                CampaignLogger.INSTANCE.e("CoinShareRouteInterceptor", "Exception when parse schema");
            }
        }
        Uri uri = Uri.parse(url);
        List<String> pathSegments = uri.getPathSegments();
        if (Intrinsics.areEqual(uri.getHost(), "ug_fcoin") && pathSegments.size() >= 1 && Intrinsics.areEqual(pathSegments.get(0), "share")) {
            campaignLogger.d("CoinShareRouteInterceptor", "is douyin share coin task, handle self");
            z = true;
        }
        callResult.value = Boolean.valueOf(z);
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00bc A[PHI: r13
      0x00bc: PHI (r13v5 java.lang.String) = (r13v0 java.lang.String), (r13v6 java.lang.String) binds: [B:43:0x00ba, B:41:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4 A[PHI: r13
      0x00d4: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v5 java.lang.String), (r13v5 java.lang.String), (r13v5 java.lang.String) binds: [B:43:0x00ba, B:45:0x00c0, B:47:0x00c8, B:49:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d7 A[PHI: r13 r14
      0x00d7: PHI (r13v4 java.lang.String) = (r13v1 java.lang.String), (r13v5 java.lang.String) binds: [B:51:0x00d5, B:49:0x00d2] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r14v3 java.lang.String) = (r14v0 java.lang.String), (r14v4 java.lang.String) binds: [B:51:0x00d5, B:49:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e5 A[PHI: r13 r14
      0x00e5: PHI (r13v2 java.lang.String) = (r13v1 java.lang.String), (r13v4 java.lang.String), (r13v4 java.lang.String) binds: [B:51:0x00d5, B:53:0x00db, B:55:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v3 java.lang.String), (r14v3 java.lang.String) binds: [B:51:0x00d5, B:53:0x00db, B:55:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fa A[PHI: r18
      0x00fa: PHI (r18v5 java.lang.String) = (r18v0 java.lang.String), (r18v6 java.lang.String) binds: [B:63:0x00f8, B:61:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0120 A[PHI: r18 r20
      0x0120: PHI (r18v2 java.lang.String) = (r18v1 java.lang.String), (r18v4 java.lang.String), (r18v4 java.lang.String), (r18v4 java.lang.String) binds: [B:76:0x0148, B:68:0x010a, B:70:0x0112, B:72:0x011e] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r20v1 int) = (r20v0 int), (r20v3 int), (r20v3 int), (r20v3 int) binds: [B:76:0x0148, B:68:0x010a, B:70:0x0112, B:72:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0146 A[PHI: r18
      0x0146: PHI (r18v1 java.lang.String) = (r18v0 java.lang.String), (r18v5 java.lang.String) binds: [B:63:0x00f8, B:65:0x00fe] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(android.content.Context r34, com.bytedance.router.RouteIntent r35) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1104990ekg.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }
}
