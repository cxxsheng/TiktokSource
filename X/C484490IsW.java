package X;

import android.graphics.Bitmap;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.util.PictureService;
import com.tt.miniapp.util.PictureServiceUtil;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484490IsW {
    public static final C484490IsW LIZ = new C484490IsW();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.graphics.Bitmap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.io.File LIZ(android.graphics.Bitmap r12, com.bytedance.bdp.appbase.context.BdpAppContext r13) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "java/io/IOException"
            java.lang.String r4 = "ShareHelper"
            java.lang.String r6 = "1"
            java.lang.String r5 = "bit3fi"
            java.lang.String r3 = "c.b.bd.ap.m.se.sha.ShareHelper"
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.path.PathService> r0 = com.bytedance.bdp.appbase.service.protocol.path.PathService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r13.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.path.PathService r0 = (com.bytedance.bdp.appbase.service.protocol.path.PathService) r0
            java.io.File r9 = r0.getCurrentContextTempDir()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            long r0 = java.lang.System.currentTimeMillis()
            r2.append(r0)
            java.lang.String r0 = ".png"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r11 = 0
            r10 = 0
            r8 = 1
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            r2.<init>(r9, r0)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            r9.<init>(r2)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L77
            r0 = 100
            r12.compress(r1, r0, r9)     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L77
            r9.flush()     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L77
            r9.close()     // Catch: java.io.IOException -> L46
            goto L52
        L46:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r7, r6)
            java.lang.Object[] r0 = new java.lang.Object[r8]
            r0[r10] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r4, r0)
            return r2
        L52:
            return r2
        L53:
            r1 = move-exception
            goto L59
        L55:
            r2 = move-exception
            goto L79
        L57:
            r1 = move-exception
            r9 = r11
        L59:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r0, r6)     // Catch: java.lang.Throwable -> L77
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch: java.lang.Throwable -> L77
            r0[r10] = r1     // Catch: java.lang.Throwable -> L77
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r4, r0)     // Catch: java.lang.Throwable -> L77
            if (r9 == 0) goto L76
            r9.close()     // Catch: java.io.IOException -> L6b
            return r11
        L6b:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r7, r6)
            java.lang.Object[] r0 = new java.lang.Object[r8]
            r0[r10] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r4, r0)
        L76:
            return r11
        L77:
            r2 = move-exception
            r11 = r9
        L79:
            if (r11 == 0) goto L8a
            r11.close()     // Catch: java.io.IOException -> L7f
            throw r2
        L7f:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r7, r6)
            java.lang.Object[] r0 = new java.lang.Object[r8]
            r0[r10] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r4, r0)
        L8a:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C484490IsW.LIZ(android.graphics.Bitmap, com.bytedance.bdp.appbase.context.BdpAppContext):java.io.File");
    }

    public static File LIZIZ(BdpAppContext appContext, boolean z, float f) {
        boolean z2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (Build.VERSION.SDK_INT >= 26) {
            AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
            if (topNormalViewWindow != null) {
                try {
                    AppbrandSinglePage currentPage = topNormalViewWindow.getCurrentPage();
                    if (currentPage != null) {
                        Bitmap pageSnapshotByPixelCopyNoCache = ((PictureService) appContext.getService(PictureService.class)).getPageSnapshotByPixelCopyNoCache(currentPage, f);
                        if (pageSnapshotByPixelCopyNoCache == null) {
                            BdpLogger.e("ShareHelper", "get page snapshot bitmap fail,bitmap is null");
                            return null;
                        }
                        if (z) {
                            float scale = PictureServiceUtil.INSTANCE.getScale(f, currentPage.getActivity());
                            LIZ.getClass();
                            pageSnapshotByPixelCopyNoCache = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(pageSnapshotByPixelCopyNoCache, 0, (int) (currentPage.getTitleBarBottomOffset() * scale), pageSnapshotByPixelCopyNoCache.getWidth(), (int) ((pageSnapshotByPixelCopyNoCache.getWidth() / 3.0d) * 4.0d));
                            if (pageSnapshotByPixelCopyNoCache == null) {
                                BdpLogger.e("ShareHelper", "get cropBitmap fail,bitmap is null");
                                return null;
                            }
                        }
                        LIZ.getClass();
                        File fileLIZ = LIZ(pageSnapshotByPixelCopyNoCache, appContext);
                        if (fileLIZ != null && fileLIZ.exists()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            BdpLogger.e("ShareHelper", "capture page snapshot fail, file is null");
                            return null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("create snapshot image file, path = ");
                        sb.append(fileLIZ.getAbsolutePath());
                        BdpLogger.i("ShareHelper", StringBuilderCache.release(sb));
                        return fileLIZ;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sha.ShareHelper", "createPageSnapshotForImg", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("ShareHelper", e);
                    return null;
                }
            }
            BdpLogger.i("ShareHelper", "can not get current page");
            return null;
        }
        BdpLogger.i("ShareHelper", "sdk version under 26, can not can snapshot");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONArray LIZJ(com.bytedance.bdp.appbase.context.BdpAppContext r14, com.tt.option.share.ShareInfoModel r15, com.bytedance.bdp.app.miniapp.se.share.ShareRequester r16, org.json.JSONObject r17) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C484490IsW.LIZJ(com.bytedance.bdp.appbase.context.BdpAppContext, com.tt.option.share.ShareInfoModel, com.bytedance.bdp.app.miniapp.se.share.ShareRequester, org.json.JSONObject):org.json.JSONArray");
    }
}
