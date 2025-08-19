package X;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance_protection_business_api.common.ComplianceProtectionBusinessServiceProvider;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0k8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312080k8h implements IInterceptor {
    public static final C1312080k8h a = new C1312080k8h();

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "TeenRouterInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String originUrl;
        boolean z;
        String host;
        if (!C2405091Iym.LIZ().LIZ() || !ComplianceProtectionBusinessServiceProvider.LIZ.getTeenModeBusinessService().isTeenModeOn() || routeIntent == null || (originUrl = routeIntent.getOriginUrl()) == null || StringsKt__StringsKt.isBlank(originUrl)) {
            return false;
        }
        List<String> listLJ = C2405091Iym.LIZ().LJ();
        if (listLJ != null) {
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) originUrl, (CharSequence) it.next(), false, 2, (Object) null)) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InWhiteList: ");
            sb.append(originUrl);
            CrashlyticsWrapper.log(4, "TeenRouterInterceptor", StringBuilderCache.release(sb));
            C821360W3v.LIZJ("teen_white_router_url", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", originUrl)));
            return false;
        }
        Uri uri = routeIntent.getUri();
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        if (TextUtils.equals(host, "teen_mode_only")) {
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("not TeenSchema: ");
        sb2.append(originUrl);
        CrashlyticsWrapper.log(6, "TeenRouterInterceptor", StringBuilderCache.release(sb2));
        if (!C2405091Iym.LIZ().LIZJ()) {
            List<String> listLIZIZ = C2405091Iym.LIZ().LIZIZ();
            if (listLIZIZ != null) {
                Iterator<T> it2 = listLIZIZ.iterator();
                while (it2.hasNext()) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) originUrl, (CharSequence) it2.next(), false, 2, (Object) null)) {
                        LIZ("teen_black_router_url", originUrl);
                        return true;
                    }
                }
            }
            LIZ("teen_illegal_router_url", originUrl);
            return false;
        }
        return true;
    }

    public static void LIZ(String str, String str2) {
        String localClassName;
        ArrayList arrayList = new ArrayList();
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
        for (Activity activity : activityStack) {
            String name = activity.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            arrayList.add(name);
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null || (localClassName = topActivity.getLocalClassName()) == null) {
            localClassName = "";
        }
        Throwable th = new Throwable();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("stack_track", th.getStackTrace());
        eventMapBuilderNewBuilder.appendParam("activity_stack", FormatExtensionKtKt.toJSONString(arrayList));
        eventMapBuilderNewBuilder.appendParam("top_activity", localClassName);
        eventMapBuilderNewBuilder.appendParam("type", str);
        eventMapBuilderNewBuilder.appendParam("value", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_illegal_view", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.host.service.TeenRouterInterceptor", "com.ss.android.ugc.aweme.teen.host.service.TeenRouterInterceptor", "mobIllegalView", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
    
        if (kotlin.text.StringsKt__StringsKt.contains$default((java.lang.CharSequence) r1, (java.lang.CharSequence) "com.ss.android.ugc.aweme.teen", false, 2, (java.lang.Object) null) != false) goto L24;
     */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(android.content.Context r8, com.bytedance.router.RouteIntent r9) {
        /*
            r7 = this;
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            r0 = 2131855611(0x7f1188fb, float:1.934493E38)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
            r0.show()
            r4 = 0
            if (r9 == 0) goto L63
            java.lang.String r3 = r9.getOriginUrl()
        L17:
            r5 = 0
            r6 = 1
            if (r3 == 0) goto L62
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 != 0) goto L62
            X.1Iyn r0 = X.C2405091Iym.LIZ()
            java.util.List r0 = r0.LIZLLL()
            r2 = 2
            if (r0 == 0) goto L62
            java.util.Iterator r1 = r0.iterator()
        L30:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L62
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = kotlin.text.StringsKt.contains$default(r3, r0, r5, r2, r4)
            if (r0 == 0) goto L30
            android.app.Activity[] r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getActivityStack()
            if (r1 == 0) goto L65
            int r0 = r1.length
            if (r0 == 0) goto L65
            r0 = r1[r5]
            if (r0 == 0) goto L65
            java.lang.Class r0 = r0.getClass()
            java.lang.String r1 = r0.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = "com.ss.android.ugc.aweme.teen"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r5, r2, r4)
            if (r0 == 0) goto L65
        L62:
            return r6
        L63:
            r3 = r4
            goto L17
        L65:
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            r0.restartApp()
            java.lang.String r0 = "url"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r3)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            java.lang.String r0 = "teen_router_redirected"
            X.C821360W3v.LIZJ(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1312080k8h.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }
}
