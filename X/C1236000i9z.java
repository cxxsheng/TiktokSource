package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.ViewParent;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.security.deeplink.impl.DeeplinkPrefetchImpl;
import com.bytedance.ies.security.settings.SquirtleUnitConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.squirtle.security.ini.PingEvent;
import com.bytedance.squirtle.security.route.api.ITrafficShield;
import com.bytedance.squirtle.security.route.api.LaunchFrom;
import com.bytedance.squirtle.security.route.impl.TrafficShieldImpl;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236000i9z implements InterfaceC1241360iId {
    public static boolean LIZJ;
    public static final ITrafficShield LJFF;
    public static final C1235670i9S LJI;
    public static final C1236000i9z LIZ = new C1236000i9z();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final C1270370j3Q LIZLLL = new C1270370j3Q();
    public static final C1270760j43 LJ = new C1270760j43();

    @Override // X.InterfaceC1241360iId
    public final boolean LIZ() {
        return LJI.LJFF();
    }

    @Override // X.InterfaceC1241360iId
    public final boolean LIZJ() {
        return LJI.LJI();
    }

    public final boolean LJIIIIZZ() {
        return LJI.LIZLLL();
    }

    public final boolean LJII() {
        if (!LIZJ) {
            PingEvent.onWakeupInletShield(AppContextManager.INSTANCE.getApplicationContext());
        }
        if (!LIZJ) {
            return false;
        }
        return true;
    }

    static {
        ITrafficShield iTrafficShieldLJIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITrafficShield.class, false);
        if (serviceFromMap != null) {
            iTrafficShieldLJIIL = (ITrafficShield) serviceFromMap;
        } else {
            iTrafficShieldLJIIL = TrafficShieldImpl.LJIIL();
        }
        LJFF = iTrafficShieldLJIIL;
        C1235670i9S c1235670i9S = C1235710i9W.LIZ;
        C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
        C1235670i9S c1235670i9S2 = C1235710i9W.LIZ;
        C1235670i9S c1235670i9S3 = (C1235670i9S) c385001UvLJ.LJII("route_security_settings", "com/bytedance/ies/security/settings/InletSettingsConfig", C1235670i9S.class, c1235670i9S2, "ExpGroup3");
        if (c1235670i9S3 != null) {
            c1235670i9S2 = c1235670i9S3;
        }
        C1235920i9r c1235920i9rLIZ = C1236020iA1.LIZ("route_security");
        C1235920i9r c1235920i9rLIZ2 = C1236020iA1.LIZ("exported_mgr_security");
        c1235670i9S2.LJII(new C1235880i9n(c1235920i9rLIZ.LIZ(), c1235920i9rLIZ.LIZJ()));
        c1235670i9S2.LIZ().LIZLLL(new C1235880i9n(c1235920i9rLIZ2.LIZ(), c1235920i9rLIZ2.LIZJ()));
        LJI = c1235670i9S2;
    }

    public static String LJIIIZ(WebView webView) {
        Object objCreateFailure;
        try {
            ViewParent parent = webView.getParent();
            int i = 0;
            while (i < 5) {
                i++;
                if (parent == null) {
                    break;
                }
                if (parent instanceof BulletCardView) {
                    return ((BulletCardView) parent).getBid();
                }
                parent = parent.getParent();
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.tra6.inl", "reabidfcon4", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1235250i8m.LIZIZ("InletController", O.C("readBidFromContainer failed: ", thM1869exceptionOrNullimpl.getMessage()));
            return "";
        }
        return "";
    }

    public static String LJIIJ(WebView webView) {
        Object objCreateFailure;
        Uri originUrl;
        ISchemaData iSchemaData;
        try {
            ViewParent parent = webView.getParent();
            int i = 0;
            while (i < 5) {
                i++;
                if (parent == null) {
                    break;
                }
                if (parent instanceof BulletCardView) {
                    SchemaModelUnion schemaModelUnion = ((BulletCardView) parent).getSchemaModelUnion();
                    if (schemaModelUnion != null && (iSchemaData = schemaModelUnion.LIZ) != null) {
                        originUrl = iSchemaData.getOriginUrl();
                    } else {
                        originUrl = null;
                    }
                    return String.valueOf(originUrl);
                }
                parent = parent.getParent();
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.tra6.inl", "reaschfcon4", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1235250i8m.LIZIZ("InletController", O.C("readSchemeFromContainer failed: ", thM1869exceptionOrNullimpl.getMessage()));
            return "";
        }
        return "";
    }

    public final void LIZLLL(String str) {
        Object objCreateFailure;
        String str2 = str;
        try {
            ITrafficShield iTrafficShield = LJFF;
            if (str2 == null) {
                str2 = "";
            }
            iTrafficShield.LJ(new C1235720i9X(str2, "lynxview", "", "", LaunchFrom.valueOf("LYNX_LOAD"), null));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.tra6.inl", "hyb4lycha1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1235250i8m.LIZ("InletController", "hybirdStateChanged Checkin failed", thM1869exceptionOrNullimpl);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0iEl] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0iA0] */
    @Override // X.InterfaceC1241360iId
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1235670i9S c1235670i9S = LJI;
        if ((c1235670i9S.LIZLLL() || c1235670i9S.LIZ().LIZ()) && LIZIZ.compareAndSet(false, true)) {
            ITrafficShield iTrafficShield = LJFF;
            iTrafficShield.LJFF(new InterfaceC1235820i9h() { // from class: X.0iEl
                @Override // X.InterfaceC1235820i9h
                public final boolean LIZ(Uri uri, Boolean bool) {
                    boolean z = DeeplinkPrefetchImpl.LIZJ().LIZIZ(new C1238980iEn(uri, Boolean.FALSE), "ROUTE_TRACE").LJIIJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Do checkSchema called with: uri = ");
                    sb.append(uri);
                    sb.append(", fromPush = ");
                    sb.append(bool);
                    sb.append(", isPass=");
                    sb.append(z);
                    StringBuilderCache.release(sb);
                    return z;
                }
            });
            iTrafficShield.LJI(new InterfaceC1236160iAF() { // from class: X.0iA0
                @Override // X.InterfaceC1236160iAF
                public final String getRefer() {
                    return RouteMonitor.LJJJJLL().getReferrer();
                }

                @Override // X.InterfaceC1236160iAF
                public final Boolean isColdStart() {
                    return Boolean.valueOf(RouteMonitor.LJJJJLL().isColdBoot());
                }
            });
            iTrafficShield.LJIIIZ(SquirtleUnitConfig.LIZ("route_security", true), SquirtleUnitConfig.LIZ("route_security", false));
            iTrafficShield.LJIIJJI(SquirtleUnitConfig.LIZ("exported_mgr_security", true), SquirtleUnitConfig.LIZ("exported_mgr_security", false));
            InterfaceC1239080iEx interfaceC1239080iEx = C1239070iEw.LIZ;
            C1239070iEw.LJ(Boolean.valueOf(((Boolean) SquirtleUnitConfig.LIZIZ.getValue()).booleanValue()), "support_multi_process_with_file");
            C1236240iAN.LJ(context);
            if (c1235670i9S.LIZLLL()) {
                AppContextManager.INSTANCE.getUpdateVersionCode();
                iTrafficShield.LIZJ(context, c1235670i9S);
            }
            if (c1235670i9S.LIZ().LIZ()) {
                AppContextManager.INSTANCE.getUpdateVersionCode();
                iTrafficShield.LJIIIIZZ(c1235670i9S);
            }
            LIZJ = true;
        }
    }

    public final boolean LJIIL(String url, String bizToken) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bizToken, "bizToken");
        return LJIILIIL(url, bizToken, false);
    }

    public final boolean LJFF(Context context, RouteIntent routeIntent) {
        Activity currentActivity;
        String url;
        Object objCreateFailure;
        boolean zBooleanValue;
        if (!LJIIIIZZ()) {
            C1235250i8m.LIZIZ("InletController", "SecRoute Enable: false");
            return true;
        }
        if (!LJII()) {
            return true;
        }
        Object obj = null;
        if (!(context instanceof Activity) || (currentActivity = (Activity) context) == null) {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (routeIntent != null && (((url = routeIntent.getUrl()) != null || (url = routeIntent.getOriginUrl()) != null) && currentActivity != null)) {
            Intent extra = routeIntent.getExtra();
            if (extra != null) {
                extra.putExtra("__inlet_traffic_route_through__", url);
            }
            try {
                objCreateFailure = Boolean.valueOf(LJFF.LJII(currentActivity, url, null));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.sec.tra6.inl", "innrouche3saf2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1235250i8m.LIZ("InletController", "InnerTraffic Checkin failed", thM1869exceptionOrNullimpl);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Boolean bool = (Boolean) obj;
            StringBuilder sb = new StringBuilder("InternalRoute End url=");
            sb.append(url);
            sb.append(", result=[");
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            sb.append(zBooleanValue);
            sb.append(']');
            C1235250i8m.LIZIZ("InletController", sb.toString());
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        return true;
    }

    public final boolean LJI(Context context, String str) {
        Activity currentActivity;
        Object objCreateFailure;
        boolean zBooleanValue;
        if (!LJIIIIZZ()) {
            C1235250i8m.LIZIZ("InletController", "SecRoute Enable: false");
            return true;
        }
        if (!LJII()) {
            return true;
        }
        Object obj = null;
        if (!(context instanceof Activity) || (currentActivity = (Activity) context) == null) {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (str != null && currentActivity != null) {
            try {
                objCreateFailure = Boolean.valueOf(LJFF.LJII(currentActivity, str, "webcast"));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.sec.tra6.inl", "innrouche3saf2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1235250i8m.LIZ("InletController", "InnerTraffic Checkin failed", thM1869exceptionOrNullimpl);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Boolean bool = (Boolean) obj;
            StringBuilder sb = new StringBuilder("InternalRoute End url=");
            sb.append(str);
            sb.append(", result=[");
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            sb.append(zBooleanValue);
            sb.append(']');
            C1235250i8m.LIZIZ("InletController", sb.toString());
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        return true;
    }

    public final void LJIIJJI(int i, String url, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!LIZJ()) {
            C1235250i8m.LIZIZ("InletController", "SecHybridRoute Enable: false");
            return;
        }
        if (!LJII()) {
            return;
        }
        try {
            LJFF.LJIIJ(i, url, z);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.tra6.inl", "usec5resbursaf2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean LJIILIIL(String url, String bizToken, boolean z) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bizToken, "bizToken");
        boolean zBooleanValue = true;
        if (!LJIIIIZZ()) {
            C1235250i8m.LIZIZ("InletController", "SecRoute Enable: false");
            return true;
        }
        if (!LJII()) {
            return true;
        }
        try {
            objCreateFailure = Boolean.valueOf(LJFF.LIZLLL(url, bizToken, RouteMonitor.LJJJJLL().getReferrer(), z));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.tra6.inl", "wakrouche3saf2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        C1235250i8m.LIZIZ("InletController", "WakeRouteCheckIn End url=" + url + ", result=[" + zBooleanValue + ']');
        return zBooleanValue;
    }

    @Override // X.InterfaceC1241360iId
    public final Pair LIZIZ(WebView webView, String url, String launchFrom) {
        Object objCreateFailure;
        Boolean boolValueOf;
        boolean z;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        if (LJIIIIZZ() && LIZJ()) {
            if (!LJII()) {
                return new Pair(Boolean.TRUE, C0IQU.LIZ);
            }
            Object obj = null;
            try {
                ITrafficShield iTrafficShield = LJFF;
                String strLJIIIZ = LJIIIZ(webView);
                String strLJIIJ = LJIIJ(webView);
                LaunchFrom launchFromValueOf = LaunchFrom.valueOf(launchFrom);
                if (webView instanceof SSWebView) {
                    if (((SSWebView) webView).getLastClickTime() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolValueOf = Boolean.valueOf(z);
                } else {
                    boolValueOf = null;
                }
                objCreateFailure = iTrafficShield.LIZIZ(webView, new C1235720i9X(url, "webview", strLJIIIZ, strLJIIJ, launchFromValueOf, boolValueOf));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.sec.tra6.inl", "hyb4sta1cha1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Pair pair = (Pair) obj;
            if (pair == null) {
                pair = new Pair(Boolean.TRUE, C0IQU.LIZ);
            }
            Objects.toString(webView);
            return pair;
        }
        C1235250i8m.LIZIZ("InletController", "SecRoute Enable: false");
        return new Pair(Boolean.TRUE, C0IQU.LIZ);
    }

    public final boolean LJ(Context context, Intent intent, String str) {
        Activity currentActivity;
        Uri data;
        String string;
        Object objCreateFailure;
        boolean zBooleanValue;
        if (!LJIIIIZZ()) {
            C1235250i8m.LIZIZ("InletController", "SecRoute Enable: false");
            return true;
        }
        if (!LJII()) {
            return true;
        }
        Object obj = null;
        if (!(context instanceof Activity) || (currentActivity = (Activity) context) == null) {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (intent != null && (data = intent.getData()) != null && (string = data.toString()) != null && currentActivity != null) {
            intent.putExtra("__inlet_traffic_route_through__", string);
            try {
                objCreateFailure = Boolean.valueOf(LJFF.LJII(currentActivity, string, str));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.sec.tra6.inl", "innrouche3saf2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1235250i8m.LIZ("InletController", "InnerTraffic Checkin failed", thM1869exceptionOrNullimpl);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Boolean bool = (Boolean) obj;
            StringBuilder sb = new StringBuilder("InternalRoute End url=");
            sb.append(string);
            sb.append(", result=[");
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            sb.append(zBooleanValue);
            sb.append(']');
            C1235250i8m.LIZIZ("InletController", sb.toString());
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        return true;
    }
}
