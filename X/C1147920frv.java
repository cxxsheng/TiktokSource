package X;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0frv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147920frv {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str) {
        C1147990fs2.LIZLLL("LuckySchemaHelper", O.C("appendSplashFlag() called; url = ", str));
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter("polaris_is_splash", ProfileManager.VERSION);
            return builderBuildUpon.build().toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.ut.luc8", "apspfla", "java/lang/Throwable", ProfileManager.VERSION);
            C1147990fs2.LIZJ("LuckySchemaHelper", th.getLocalizedMessage(), th);
            return str;
        }
    }

    public static boolean LIZLLL(String str) {
        Uri uri;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            uri = Uri.parse(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.ut.luc8", "issel2sc", "java/lang/Throwable", ProfileManager.VERSION);
            C1147990fs2.LIZLLL("LuckySchemaHelper", th.getLocalizedMessage());
        }
        if (uri == null) {
            return false;
        }
        if (!Intrinsics.areEqual("sslocal", uri.getScheme()) && !Intrinsics.areEqual("aweme", uri.getScheme())) {
            if (!Intrinsics.areEqual("snssdk" + AppContextManager.INSTANCE.getAppId(), uri.getScheme())) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void LIZ(SmartRoute smartRoute, final String str, final IOpenSchemaCallback iOpenSchemaCallback) {
        if (smartRoute == null) {
            smartRoute = null;
        } else {
            try {
                smartRoute.withCallback(new OpenResultCallback() { // from class: X.0frw
                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onActionResult(Object obj) {
                    }

                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onIntercept(String str2) {
                    }

                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onMatched(String str2) {
                    }

                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onMissed(String str2) {
                    }

                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onSuccess() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("addRouteOpenCallBack() 成功；schema = ");
                        sb.append(str);
                        C1147990fs2.LIZLLL("LuckySchemaHelper", StringBuilderCache.release(sb));
                        IOpenSchemaCallback iOpenSchemaCallback2 = iOpenSchemaCallback;
                        if (iOpenSchemaCallback2 != null) {
                            iOpenSchemaCallback2.onSuccess();
                        }
                    }

                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onFail(String str2, String str3) {
                        String str4;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("addRouteOpenCallBack() 失败；schema = ");
                        sb.append(str);
                        C1147990fs2.LIZLLL("LuckySchemaHelper", StringBuilderCache.release(sb));
                        IOpenSchemaCallback iOpenSchemaCallback2 = iOpenSchemaCallback;
                        if (iOpenSchemaCallback2 != null) {
                            if (str3 == null) {
                                str4 = "";
                            } else {
                                str4 = str3;
                            }
                            iOpenSchemaCallback2.onFail(str4);
                        }
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("url", str2);
                            jSONObject.put("error", str3);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("Luckydog_smart_router_failed", jSONObject, "com.ss.android.ugc.aweme.aweme_luckydog_impl.utils.LuckySchemaHelper", "com.ss.android.ugc.aweme.aweme_luckydog_impl.utils.LuckySchemaHelper", "onSmartRouterFailed", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.ut.luc8", "osmarou1fai", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                });
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.ut.luc8", "arouopcalbac", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(smartRoute);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x021b  */
    /* JADX WARN: Type inference failed for: r0v93, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r1v26, types: [T, kotlin.Pair] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(android.content.Context r13, java.lang.String r14, com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback r15) {
        /*
            Method dump skipped, instructions count: 789
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1147920frv.LIZJ(android.content.Context, java.lang.String, com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback):boolean");
    }
}
