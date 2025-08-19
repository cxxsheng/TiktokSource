package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NDa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594430NDa implements OpenResultCallback {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;
    public final Set<String> LIZJ = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast_webview", "webcast_lynxview"});

    @Override // com.bytedance.router.OpenResultCallback
    public final void onMissed(String str) {
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onSuccess() {
        String str = this.LIZ;
        if (str != null && str.length() != 0) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C587570MuO c587570MuO = C587570MuO.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("route success schema is ");
            sb.append(this.LIZ);
            ECMallLogUtil.LIZLLL(c587570MuO, StringBuilderCache.release(sb));
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.028T
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String string;
                    String string2;
                    Object objLJ;
                    Object objLJ2;
                    String queryParameter;
                    C594430NDa c594430NDa = this.a;
                    try {
                        Uri uri = Uri.parse(c594430NDa.LIZ);
                        String host = uri.getHost();
                        String str2 = "";
                        if (host == null) {
                            host = "";
                        }
                        String path = uri.getPath();
                        if (c594430NDa.LIZJ.contains(host) && ((queryParameter = uri.getQueryParameter("url")) != null || (queryParameter = uri.getQueryParameter("surl")) != null)) {
                            Uri uri2 = Uri.parse(queryParameter);
                            host = uri2.getHost();
                            if (host == null) {
                                host = "";
                            }
                            path = uri2.getPath();
                        }
                        Map<String, Object> map = c594430NDa.LIZIZ;
                        Object obj = null;
                        if (map != null && (objLJ2 = C589700Mxp.LJ("", "mall_schema", map)) != null) {
                            string = objLJ2.toString();
                        } else {
                            string = null;
                        }
                        Map<String, Object> map2 = c594430NDa.LIZIZ;
                        if (map2 != null && (objLJ = C589700Mxp.LJ("0", "auto_half_page", map2)) != null) {
                            string2 = objLJ.toString();
                        } else {
                            string2 = null;
                        }
                        if (TextUtils.equals(string2, "true")) {
                            string2 = ProfileManager.VERSION;
                        }
                        c594430NDa.LIZ(true, Intrinsics.areEqual(string2, ProfileManager.VERSION));
                        if (path == null) {
                            path = "";
                        }
                        String str3 = c594430NDa.LIZ;
                        if (string == null) {
                            string = "";
                        }
                        if (string2 != null) {
                            str2 = string2;
                        }
                        Map<String, Object> map3 = c594430NDa.LIZIZ;
                        if (map3 != null) {
                            obj = map3.get("enter_from");
                        }
                        new C028R(path, host, str3, "success", string, str2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", obj)), 16).LIZ();
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hos1.ro.MallRouteCallback$onSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
            return;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C587570MuO.LIZIZ, "route failed schema is null or empty");
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onIntercept(String str) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C587570MuO c587570MuO = C587570MuO.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("route intercept schema is ");
        sb.append(this.LIZ);
        ECMallLogUtil.LIZLLL(c587570MuO, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onMatched(String str) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C587570MuO c587570MuO = C587570MuO.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("route matched schema is ");
        sb.append(this.LIZ);
        ECMallLogUtil.LIZLLL(c587570MuO, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onActionResult(Object obj) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C587570MuO c587570MuO = C587570MuO.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("route action result schema is ");
        sb.append(this.LIZ);
        sb.append(", result is ");
        sb.append(obj);
        ECMallLogUtil.LIZLLL(c587570MuO, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onFail(String str, final String str2) {
        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.028U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                String string2;
                Object objLJ;
                Object objLJ2;
                String queryParameter;
                Lazy lazy = ECMallLogUtil.LIZ;
                C587570MuO c587570MuO = C587570MuO.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("route failed schema is ");
                sb.append(this.a.LIZ);
                sb.append(", error is ");
                sb.append(str2);
                ECMallLogUtil.LIZLLL(c587570MuO, StringBuilderCache.release(sb));
                C594430NDa c594430NDa = this.a;
                String str3 = str2;
                try {
                    Uri uri = Uri.parse(c594430NDa.LIZ);
                    String host = uri.getHost();
                    String str4 = "";
                    if (host == null) {
                        host = "";
                    }
                    String path = uri.getPath();
                    if (c594430NDa.LIZJ.contains(host) && ((queryParameter = uri.getQueryParameter("url")) != null || (queryParameter = uri.getQueryParameter("surl")) != null)) {
                        Uri uri2 = Uri.parse(queryParameter);
                        host = uri2.getHost();
                        if (host == null) {
                            host = "";
                        }
                        path = uri2.getPath();
                    }
                    Map<String, Object> map = c594430NDa.LIZIZ;
                    Object obj = null;
                    if (map != null && (objLJ2 = C589700Mxp.LJ("", "mall_schema", map)) != null) {
                        string = objLJ2.toString();
                    } else {
                        string = null;
                    }
                    Map<String, Object> map2 = c594430NDa.LIZIZ;
                    if (map2 != null && (objLJ = C589700Mxp.LJ("0", "auto_half_page", map2)) != null) {
                        string2 = objLJ.toString();
                    } else {
                        string2 = null;
                    }
                    if (TextUtils.equals(string2, "true")) {
                        string2 = ProfileManager.VERSION;
                    }
                    c594430NDa.LIZ(false, Intrinsics.areEqual(string2, ProfileManager.VERSION));
                    if (path == null) {
                        path = "";
                    }
                    String str5 = c594430NDa.LIZ;
                    if (str3 == null) {
                        str3 = "";
                    }
                    if (string == null) {
                        string = "";
                    }
                    if (string2 != null) {
                        str4 = string2;
                    }
                    Map<String, Object> map3 = c594430NDa.LIZIZ;
                    if (map3 != null) {
                        obj = map3.get("enter_from");
                    }
                    new C028R(path, host, str5, "failed", str3, string, str4, (Map<String, ? extends Object>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", obj))).LIZ();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hos1.ro.MallRouteCallback$onFail$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }

    public final void LIZ(boolean z, boolean z2) {
        String str;
        Object obj;
        String str2;
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL;
        MallDeliveryMonitor mallDeliveryMonitorLJ;
        if (z2) {
            str = "halfpage";
        } else {
            str = "fullScreen";
        }
        Map<String, Object> map = this.LIZIZ;
        Object obj2 = null;
        if (map != null) {
            obj = map.get("open_type");
        } else {
            obj = null;
        }
        String str3 = "native";
        if (!Intrinsics.areEqual(obj, "native")) {
            str3 = "lynx";
        }
        Map<String, Object> map2 = this.LIZIZ;
        if (map2 != null) {
            obj2 = map2.get("deliverySessionId");
        }
        if ((obj2 instanceof String) && (str2 = (String) obj2) != null && (iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL()) != null && (mallDeliveryMonitorLJ = iECNativeHomeServiceLJIILJJIL.LJ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(str3);
            mallDeliveryMonitorLJ.LIZIZ(str2, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("handle_type", StringBuilderCache.release(sb))), z);
        }
    }

    public C594430NDa(String str, Map<String, Object> map) {
        String str2;
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL;
        MallDeliveryMonitor mallDeliveryMonitorLJ;
        MallDeliveryMonitor mallDeliveryMonitorLJ2;
        this.LIZ = str;
        this.LIZIZ = map;
        Object obj = null;
        if (map != null) {
            try {
                obj = map.get("deliverySessionId");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.ro.MallRouteCallback", "<i", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                Result.m1866constructorimpl(ResultKt.createFailure(e));
                return;
            }
        }
        if ((obj instanceof String) && (str2 = (String) obj) != null && (iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL()) != null && (mallDeliveryMonitorLJ = iECNativeHomeServiceLJIILJJIL.LJ()) != null) {
            IECNativeHomeService iECNativeHomeServiceLJIILJJIL2 = IECNativeMallHomePageServiceImpl.LJIILJJIL();
            if (iECNativeHomeServiceLJIILJJIL2 != null && (mallDeliveryMonitorLJ2 = iECNativeHomeServiceLJIILJJIL2.LJ()) != null) {
                mallDeliveryMonitorLJ2.LJFF(str2, "router_time");
            }
            mallDeliveryMonitorLJ.LJIIIIZZ(new C595080NFn("router", str2));
            if (str != null && str.length() != 0) {
                Uri uri = Uri.parse(str);
                if (uri.isHierarchical()) {
                    String queryParameter = uri.getQueryParameter("delivery_session_id");
                    if (Intrinsics.areEqual(queryParameter, str2) && queryParameter != null && uri.getQueryParameter("mall_homepage_popup") != null && Intrinsics.areEqual(uri.getQueryParameter("type"), "fullscreen")) {
                        mallDeliveryMonitorLJ.LJI(queryParameter);
                    }
                }
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }
}
