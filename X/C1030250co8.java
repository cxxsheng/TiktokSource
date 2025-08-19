package X;

import android.content.Context;
import android.net.Uri;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0co8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030250co8 implements IInterceptor {
    public static long a = -1;
    public static final /* synthetic */ int b = 0;

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "OfflineGeckoPreloadInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        Uri uri;
        Set<String> queryParameterNames;
        if (routeIntent != null) {
            try {
                uri = routeIntent.getUri();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.int2.off32", "matintrul1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return false;
            }
        } else {
            uri = null;
        }
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null && queryParameterNames.contains("channel") && Intrinsics.areEqual(uri.getQueryParameter("channel"), "poi_lynx_tickets_offline")) {
            ALog.d("OfflineGeckoPreload", "match poi_lynx_tickets_offline channel");
            return true;
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Task.call(new Callable() { // from class: X.0e4T
            @Override // java.util.concurrent.Callable
            public final Object call() {
                long j;
                String str;
                boolean zCheckIsExists = GeckoUtils.checkIsExists("poi_lynx_tickets_offline");
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = C1030250co8.a;
                if (j2 == -1) {
                    j = 0;
                } else {
                    j = jCurrentTimeMillis - j2;
                }
                Pair[] pairArr = new Pair[5];
                pairArr[0] = TuplesKt.to("channel_name", "poi_lynx_tickets_offline");
                if (zCheckIsExists) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[1] = TuplesKt.to("exist", str);
                pairArr[2] = TuplesKt.to("start_time", String.valueOf(C1030250co8.a));
                pairArr[3] = TuplesKt.to("end_time", String.valueOf(jCurrentTimeMillis));
                pairArr[4] = TuplesKt.to("duration", String.valueOf(j));
                C1002310c54.LIZJ("offline_redirect_success", MapsKt__MapsKt.mapOf(pairArr));
                C1030250co8.a = -1L;
                return Unit.INSTANCE;
            }
        }, Task.BACKGROUND_EXECUTOR);
        return false;
    }
}
