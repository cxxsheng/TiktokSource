package X;

import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.imagepipeline.common.Priority;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11U6, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11U6 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2 A[PHI: r8
      0x00c2: PHI (r8v1 boolean) = (r8v0 boolean), (r8v3 boolean), (r8v3 boolean), (r8v3 boolean), (r8v3 boolean), (r8v3 boolean) binds: [B:32:0x0084, B:22:0x0061, B:24:0x0067, B:26:0x0071, B:38:0x00b4, B:35:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C19548611Tl LIZIZ() {
        /*
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostContext r0 = r0.getHostContext()
            android.content.Context r2 = r0.getAppContext()
            boolean r0 = com.ss.android.socialbase.appdownloader.util.RomUtils.isMiui()
            r6 = 1
            java.lang.String r5 = ""
            r7 = 0
            if (r0 == 0) goto L2e
            int r0 = com.ss.android.socialbase.appdownloader.util.MIUIUtils.readPureModeState(r2)
            if (r0 == r6) goto L1d
            r6 = 0
        L1d:
            r7 = r6
            r6 = 0
        L1f:
            X.11Tl r2 = new X.11Tl
            java.lang.String r1 = com.ss.android.socialbase.appdownloader.util.RomUtils.getOs()
            java.lang.String r0 = "getOs(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.<init>(r1, r5, r7, r6)
            return r2
        L2e:
            boolean r0 = com.ss.android.socialbase.appdownloader.util.RomUtils.isHarmony()
            if (r0 == 0) goto Lc6
            java.lang.String r5 = X.C11U7.LIZIZ()
            if (r2 == 0) goto L83
            java.lang.String r0 = X.C11U7.LIZIZ()
            boolean r0 = X.C11U7.LIZLLL(r0)
            java.lang.String r1 = "pure_mode_state"
            if (r0 == 0) goto L78
            android.content.ContentResolver r0 = r2.getContentResolver()
            int r0 = android.provider.Settings.Secure.getInt(r0, r1, r6)
            if (r0 != 0) goto L83
        L50:
            boolean r0 = X.C11U7.LIZ()
            if (r0 == 0) goto L83
            r8 = 1
        L57:
            android.content.ContentResolver r1 = r2.getContentResolver()
            java.lang.String r0 = "pure_enhanced_mode_state"
            int r0 = android.provider.Settings.Secure.getInt(r1, r0, r6)
            if (r0 != 0) goto Lc2
            boolean r0 = X.C11U7.LIZ()
            if (r0 == 0) goto Lc2
            java.lang.String r0 = X.C11U7.LIZIZ()
            boolean r0 = X.C11U7.LIZLLL(r0)
            if (r0 == 0) goto Lc2
            int r4 = android.os.Process.myUid()
            goto L87
        L78:
            android.content.ContentResolver r0 = r2.getContentResolver()
            int r0 = android.provider.Settings.Secure.getInt(r0, r1, r7)
            if (r0 != 0) goto L83
            goto L50
        L83:
            r8 = 0
            if (r2 == 0) goto Lc2
            goto L57
        L87:
            java.lang.String r0 = "com.huawei.android.os.UserHandleEx"
            java.lang.Class r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r2 = "getUserId"
            java.lang.Class[] r1 = new java.lang.Class[r6]     // Catch: java.lang.Throwable -> Lb3
            java.lang.Class r0 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> Lb3
            r1[r7] = r0     // Catch: java.lang.Throwable -> Lb3
            java.lang.reflect.Method r2 = r3.getMethod(r2, r1)     // Catch: java.lang.Throwable -> Lb3
            java.lang.Object[] r1 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> Lb3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> Lb3
            r1[r7] = r0     // Catch: java.lang.Throwable -> Lb3
            java.lang.Object r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r3, r1)     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Throwable -> Lb3
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> Lb3
            int r0 = r1.intValue()     // Catch: java.lang.Throwable -> Lb3
            if (r0 != 0) goto Lc2
            goto Lc3
        Lb3:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.g.bu.har1"
            java.lang.String r0 = "ushexg"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        Lc2:
            r6 = 0
        Lc3:
            r7 = r8
            goto L1f
        Lc6:
            r6 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11U6.LIZIZ():X.11Tl");
    }

    public static int LJI(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        if (C192182100j.LIZ.getValue().booleanValue()) {
            return progressData.getDisguisedProgress();
        }
        return progressData.getProgress();
    }

    public static boolean LJII(Long l) {
        if (l == null || (l.longValue() & 2) > 0) {
            return true;
        }
        return false;
    }

    public static int LJIIIIZZ(String str) {
        if (str != null) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam57", "safcon1str7int3", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return 0;
            }
        }
        return 0;
    }

    public static String LJ(int i) {
        String str;
        String str2;
        if (i != 0) {
            if (i == 1) {
                C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
                if (!(c1627510sLSLJFF instanceof C19602311fu)) {
                    c1627510sLSLJFF = null;
                }
                C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
                if (c19602311fu != null && (str2 = c19602311fu.j) != null) {
                    return str2;
                }
            }
        } else {
            Map mapLIZIZ = C19552811Vb.LIZIZ("Room");
            if (mapLIZIZ != null && (str = (String) mapLIZIZ.get("request_id")) != null) {
                return str;
            }
        }
        return "";
    }

    public static String LJFF(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return "live";
            }
            if (num.intValue() == 1) {
                return UGCMonitor.TYPE_VIDEO;
            }
            if (num.intValue() == 2) {
                return "official";
            }
            if (num.intValue() == 3) {
                return "saas";
            }
            return "";
        }
        return "";
    }

    public static String LIZJ(int i) {
        String strLIZLLL;
        C19604711gI c19604711gI;
        String str;
        String str2;
        C1627510sLS c1627510sLS = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
                    if (!(c1627510sLSLJFF instanceof C19602311fu)) {
                        c1627510sLSLJFF = null;
                    }
                    C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
                    if (c19602311fu != null && (str2 = c19602311fu.r) != null && str2.length() > 0) {
                        return str2;
                    }
                }
            } else {
                C1627510sLS c1627510sLSLJFF2 = C183P.LJFF(C19602311fu.class);
                if (c1627510sLSLJFF2 instanceof C19602311fu) {
                    c1627510sLS = c1627510sLSLJFF2;
                }
                C19602311fu c19602311fu2 = (C19602311fu) c1627510sLS;
                if (c19602311fu2 != null && (str = c19602311fu2.r) != null) {
                    return str;
                }
            }
            return "0";
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        C0IQF c0iqfLJIIIIZZ = GamecpTracker.LJIIIIZZ(C19712811xj.class);
        if (!(c0iqfLJIIIIZZ instanceof C19604711gI) || (c19604711gI = (C19604711gI) c0iqfLJIIIIZZ) == null || (strLIZLLL = c19604711gI.LIZLLL()) == null) {
            strLIZLLL = "0";
        }
        if (strLIZLLL.length() == 0) {
            return "0";
        }
        return strLIZLLL;
    }

    public static void LIZ(HSImageView view, GameImageBundler imageBundler, C1884260z1Z c1884260z1Z, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(imageBundler, "imageBundler");
        if (C1884240z1X.LIZ) {
            C1884240z1X.LIZ(view, imageBundler, Priority.IMMEDIATE, c1884260z1Z);
            return;
        }
        ImageModel imageModel = new ImageModel();
        imageModel.setUrls(CollectionsKt__CollectionsKt.arrayListOf(str));
        C1618880s7X.LIZIZ(view, imageModel);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0210 A[PHI: r17
      0x0210: PHI (r17v2 java.lang.String) = (r17v0 java.lang.String), (r17v3 java.lang.String) binds: [B:111:0x01fa, B:118:0x0208] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.gamecp.base.core.service.depend.ProgressData LIZLLL(long r27, long r29, long r31, X.C19545211Sd r33, org.json.JSONObject r34) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11U6.LIZLLL(long, long, long, X.11Sd, org.json.JSONObject):com.bytedance.android.gamecp.base.core.service.depend.ProgressData");
    }
}
