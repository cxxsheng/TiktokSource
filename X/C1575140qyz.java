package X;

import Y.ACallableS18S1100000_31;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qyz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1575140qyz implements InterfaceC1574900qyb {
    public static C1575150qz0 LIZ;
    public static final C1575140qyz LIZIZ = new C1575140qyz();

    @Override // X.InterfaceC1574900qyb
    public final C1575210qz6 LJIIIZ(String templateUrl) {
        C1575210qz6 c1575210qz6;
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        C1575150qz0 c1575150qz0 = LIZ;
        if (c1575150qz0 != null) {
            synchronized (c1575150qz0) {
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getCache => ");
                sb.append(templateUrl);
                LokiLogger.LIZ("PreloadCache", StringBuilderCache.release(sb));
                c1575210qz6 = c1575150qz0.LIZ.get(templateUrl);
            }
            return c1575210qz6;
        }
        return null;
    }

    public static void LJIILJJIL(String str, Map map) {
        C1519230pWo.LIZ(20, "preload_process", str, null, null, map);
    }

    public static void LJIILL(String str, C1561200qcV c1561200qcV) {
        Object objCreateFailure;
        String absolutePath;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_core.LokiPreloadService", "readResourceInfo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C1561230qcY.LIZ(new ACallableS18S1100000_31(c1561200qcV, str, 1));
            return;
        }
        InputStream inputStreamLIZIZ = c1561200qcV.LIZIZ();
        File file = c1561200qcV.LIZ;
        if (file == null || (absolutePath = file.getAbsolutePath()) == null) {
            absolutePath = c1561200qcV.LIZJ;
        }
        if (inputStreamLIZIZ != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ByteStreamsKt.copyTo$default(inputStreamLIZIZ, byteArrayOutputStream, 0, 2, null);
                    byte[] bytes = byteArrayOutputStream.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(bytes, "bytes");
                    LJIILIIL(str, absolutePath, bytes);
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    CloseableKt.closeFinally(inputStreamLIZIZ, null);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_core.LokiPreloadService", "readResourceInfo", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            th = th3;
                            CloseableKt.closeFinally(byteArrayOutputStream, th);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        th = null;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_core.LokiPreloadService", "readResourceInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        th = th6;
                        CloseableKt.closeFinally(inputStreamLIZIZ, th);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    th = null;
                }
            }
        } else {
            Lazy lazy = LokiLogger.LIZ;
            LokiLogger.LIZIZ("LokiPreloadService", "readResourceInfo result inputStream is NULL", null);
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Lazy lazy2 = LokiLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("readResourceInfo fail: ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            LokiLogger.LIZIZ("LokiPreloadService", StringBuilderCache.release(sb), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[Catch: all -> 0x0048, TryCatch #0 {, blocks: (B:6:0x0014, B:8:0x001a, B:10:0x0020, B:12:0x0026, B:14:0x002c, B:15:0x0041), top: B:23:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILIIL(java.lang.String r5, java.lang.String r6, byte[] r7) {
        /*
            X.0qz0 r4 = X.C1575140qyz.LIZ
            if (r4 == 0) goto L4c
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "byteArray"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0qz6 r1 = new X.0qz6
            r1.<init>(r5, r7, r6)
            monitor-enter(r4)
            X.0qz4 r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L48
            boolean r0 = r0.LJ     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L41
            boolean r0 = X.C1575150qz0.LIZ(r1)     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L4b
            boolean r0 = r4.LIZIZ(r1)     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L4b
        L26:
            X.0qz4 r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L48
            boolean r0 = r0.LIZJ     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L4b
            kotlin.Lazy r0 = com.bytedance.ies.android.loki_base.preload.PreloadCacheKt.LIZ     // Catch: java.lang.Throwable -> L48
            java.lang.Object r3 = r0.getValue()     // Catch: java.lang.Throwable -> L48
            android.os.Handler r3 = (android.os.Handler) r3     // Catch: java.lang.Throwable -> L48
            X.0qz3 r2 = new X.0qz3     // Catch: java.lang.Throwable -> L48
            r2.<init>()     // Catch: java.lang.Throwable -> L48
            X.0qz4 r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L48
            long r0 = r0.LIZLLL     // Catch: java.lang.Throwable -> L48
            r3.postDelayed(r2, r0)     // Catch: java.lang.Throwable -> L48
            goto L4b
        L41:
            boolean r0 = r4.LIZIZ(r1)     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L4b
            goto L26
        L48:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L4b:
            monitor-exit(r4)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1575140qyz.LJIILIIL(java.lang.String, java.lang.String, byte[]):void");
    }

    @Override // X.InterfaceC1574900qyb
    public final boolean preloadTemplateResource(List<String> list, IHostResourceLoadDepend iHostResourceLoadDepend, C1575190qz4 preloadConfig) {
        String strLIZ;
        String templateUrl;
        String scene;
        Intrinsics.checkNotNullParameter(preloadConfig, "preloadConfig");
        LJIILJJIL("预缓存开始", null);
        LIZ = new C1575150qz0(preloadConfig);
        List<LokiComponentData> listLIZ = C1574820qyT.LIZ(list, iHostResourceLoadDepend);
        if (listLIZ.isEmpty()) {
            LokiLogger.LJ("LokiPreloadService", "need preload data list is empty");
            return false;
        }
        for (LokiComponentData lokiComponentData : listLIZ) {
            if (iHostResourceLoadDepend != null) {
                if (lokiComponentData != null) {
                    scene = lokiComponentData.getScene();
                } else {
                    scene = null;
                }
                strLIZ = iHostResourceLoadDepend.LIZ(scene);
            } else {
                strLIZ = null;
            }
            if (lokiComponentData != null) {
                templateUrl = lokiComponentData.getTemplateUrl();
            } else {
                templateUrl = null;
            }
            if (!TextUtils.isEmpty(strLIZ) && !TextUtils.isEmpty(templateUrl)) {
                if (templateUrl != null) {
                    C1561230qcY.LIZ(new CallableC1575170qz2(strLIZ, templateUrl, System.currentTimeMillis(), lokiComponentData));
                }
            } else {
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current preload has empty info, url = ");
                sb.append(templateUrl);
                sb.append(", ak = ");
                sb.append(strLIZ);
                LokiLogger.LJ("LokiPreloadService", StringBuilderCache.release(sb));
            }
        }
        return true;
    }
}
