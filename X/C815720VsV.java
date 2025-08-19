package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VsV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815720VsV implements IInterceptor {
    public static final C815720VsV a = new C815720VsV();

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final /* synthetic */ String getName() {
        return getClass().getName();
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String url;
        if (routeIntent != null && (url = routeIntent.getUrl()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parseRouteOutCertIdFromRouteUrl() called with: url = ");
            sb.append(url);
            CrashlyticsWrapper.log(4, "RouteUrlRouteOutCertListener", StringBuilderCache.release(sb));
            LinkedHashMap linkedHashMap = null;
            try {
                Uri uri = Uri.parse(url);
                if (uri != null && !uri.isOpaque()) {
                    String queryParameter = uri.getQueryParameter("ug_route_out_customs_info");
                    CrashlyticsWrapper.log(4, "RouteUrlRouteOutCertListener", "parseRouteOutCertIdFromRouteUrl() called with: routeOutInfoJson = " + queryParameter);
                    if (queryParameter != null && queryParameter.length() != 0) {
                        try {
                            JSONObject jSONObject = new JSONObject(Uri.decode(queryParameter));
                            String strOptString = jSONObject.optString("cert_id");
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("biz_report_params");
                            if (strOptString != null && strOptString.length() != 0) {
                                RouteOutCertDataHelper routeOutCertDataHelper = RouteOutCertDataHelper.INSTANCE;
                                if (jSONObjectOptJSONObject != null) {
                                    linkedHashMap = new LinkedHashMap();
                                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        Object objOpt = jSONObjectOptJSONObject.opt(next);
                                        if (objOpt instanceof Long) {
                                            Intrinsics.checkNotNull(next);
                                            linkedHashMap.put(next, objOpt);
                                        } else if (objOpt instanceof Double) {
                                            Intrinsics.checkNotNull(next);
                                            linkedHashMap.put(next, objOpt);
                                        } else if (objOpt instanceof Float) {
                                            Intrinsics.checkNotNull(next);
                                            linkedHashMap.put(next, objOpt);
                                        } else if (objOpt instanceof Integer) {
                                            Intrinsics.checkNotNull(next);
                                            linkedHashMap.put(next, objOpt);
                                        } else if (objOpt instanceof String) {
                                            Intrinsics.checkNotNull(next);
                                            linkedHashMap.put(next, objOpt);
                                        } else if (objOpt instanceof Boolean) {
                                            Intrinsics.checkNotNull(next);
                                            linkedHashMap.put(next, objOpt);
                                        }
                                    }
                                }
                                routeOutCertDataHelper.notifyRouteOutCertId(strOptString, linkedHashMap, (Activity) null, (Map<String, ? extends Object>) null);
                                return false;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rou1.sdk.rou2.rou12", "parououceridfrouur", "java/lang/Throwable", ProfileManager.VERSION);
                            return false;
                        }
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.rou1.sdk.rou2.rou12", "parououceridfrouur", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
