package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aicreation.utils.AIGCUgcFusionToolsImageUtils$clearFiles$1;
import com.ss.android.ugc.aweme.aicreation.utils.AIGCUgcFusionToolsImageUtils$processHeifImage$2;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.io.File;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0GZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421900GZl {
    public static final C421900GZl LIZ = new C421900GZl();

    public static File LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FNK.LJI.LIZ);
        sb.append("/resize");
        return C1898770zOy.LJIIJ(StringBuilderCache.release(sb));
    }

    public static int LJ(String str) {
        int iLJ = FileMetaInfoQueryManager.LJ(6, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("degree ");
        sb.append(iLJ);
        C417920GKd.LJI("FusionToolsPage", StringBuilderCache.release(sb));
        return iLJ;
    }

    public static boolean LJFF(File file) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!StringsKt__StringsJVMKt.endsWith$default(lowerCase, ".heic", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(lowerCase, ".heif", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(lowerCase, ".hif", false, 2, null)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(java.lang.String r7) {
        /*
            r5 = 0
            com.ss.android.ugc.effectmanager.common.utils.FileUtils r0 = com.ss.android.ugc.effectmanager.common.utils.FileUtils.INSTANCE     // Catch: java.lang.Throwable -> L6e
            boolean r0 = r0.checkFileExists(r7)     // Catch: java.lang.Throwable -> L6e
            if (r0 == 0) goto L41
            android.graphics.BitmapFactory$Options r6 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Throwable -> L6e
            r6.<init>()     // Catch: java.lang.Throwable -> L6e
            r4 = 1
            r6.inJustDecodeBounds = r4     // Catch: java.lang.Throwable -> L6e
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r7, r6)     // Catch: java.lang.Throwable -> L6e
            int r3 = LJ(r7)     // Catch: java.lang.Throwable -> L6e
            int r0 = r6.outWidth     // Catch: java.lang.Throwable -> L6e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L6e
            int r0 = r6.outHeight     // Catch: java.lang.Throwable -> L6e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L6e
            kotlin.Pair r2 = kotlin.TuplesKt.to(r1, r0)     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r0 = r2.getFirst()     // Catch: java.lang.Throwable -> L6e
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L6e
            int r1 = r0.intValue()     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r0 = r2.getSecond()     // Catch: java.lang.Throwable -> L6e
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L6e
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L6e
            if (r1 <= 0) goto L6a
            if (r0 <= 0) goto L6a
            goto L43
        L41:
            r7 = r5
            goto L6a
        L43:
            int r0 = java.lang.Math.max(r1, r0)     // Catch: java.lang.Throwable -> L6e
            int r0 = LIZIZ(r6, r0)     // Catch: java.lang.Throwable -> L6e
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Throwable -> L6e
            r1.<init>()     // Catch: java.lang.Throwable -> L6e
            r1.inSampleSize = r0     // Catch: java.lang.Throwable -> L6e
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.Throwable -> L6e
            r1.inPreferredConfig = r0     // Catch: java.lang.Throwable -> L6e
            r1.inMutable = r4     // Catch: java.lang.Throwable -> L6e
            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r7, r1)     // Catch: java.lang.Throwable -> L6e
            if (r0 == 0) goto L41
            android.graphics.Bitmap r2 = LIZ(r3, r0)     // Catch: java.lang.Throwable -> L6e
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> L6e
            java.lang.String r0 = ".png"
            java.lang.String r7 = LJIIJ(r2, r1, r7, r0)     // Catch: java.lang.Throwable -> L6e
        L6a:
            kotlin.Result.m1866constructorimpl(r7)     // Catch: java.lang.Throwable -> L6e
            goto L81
        L6e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.aic.ut.AIGCUgcFusionToolsImageUtils"
            java.lang.String r2 = "convertHeifToPng"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r7)
        L81:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r7)
            if (r0 != 0) goto L88
            r5 = r7
        L88:
            java.lang.String r5 = (java.lang.String) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C421900GZl.LIZJ(java.lang.String):java.lang.String");
    }

    public static Object LJI(String str, Continuation continuation) {
        if (str == null) {
            return null;
        }
        if (LJFF(C1898770zOy.LIZ(str, true))) {
            return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AIGCUgcFusionToolsImageUtils$processHeifImage$2(str, null), continuation);
        }
        return str;
    }

    public static Bitmap LIZ(int i, Bitmap bitmap) {
        if (i == 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        C540660L2f.LJI(bitmap);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static int LIZIZ(BitmapFactory.Options options, int i) {
        Pair pair = TuplesKt.to(Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        int i2 = 1;
        if (iIntValue > i || iIntValue2 > i) {
            int i3 = iIntValue / 2;
            int i4 = iIntValue2 / 2;
            while (i3 / i2 >= i && i4 / i2 >= i) {
                i2 *= 2;
            }
        }
        return i2;
    }

    public static String LJII(int i, String str, boolean z) {
        Object obj;
        Object objLJIIJ;
        try {
            boolean zLJFF = LJFF(C1898770zOy.LIZ(str, z));
            Object obj2 = str;
            if (zLJFF) {
                objLJIIJ = LIZJ(str);
                obj2 = str;
                if (objLJIIJ != null) {
                    obj2 = objLJIIJ;
                }
                Result.m1866constructorimpl(obj2);
                obj = obj2;
            } else {
                if (i != 0) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inPreferredConfig = Bitmap.Config.RGB_565;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
                    obj2 = str;
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                        objLJIIJ = LJIIJ(LIZ(i, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile), Bitmap.CompressFormat.JPEG, str, "_no_resize.jpg");
                        obj2 = objLJIIJ;
                    }
                }
                Result.m1866constructorimpl(obj2);
                obj = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aic.ut.AIGCUgcFusionToolsImageUtils", "processWithoutScaling", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj3 = obj;
        if (zM1872isFailureimpl) {
            obj3 = null;
        }
        return (String) obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0116  */
    /* JADX WARN: Type inference failed for: r7v3, types: [float] */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.graphics.Bitmap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIIIZZ(int r16, java.lang.String r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C421900GZl.LJIIIIZZ(int, java.lang.String, boolean):java.lang.String");
    }

    public static String LJIIJ(Bitmap bitmap, Bitmap.CompressFormat compressFormat, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        File fileLIZLLL = LIZLLL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(Md5Utils.hexDigest(strRelease));
        sb2.append(str2);
        File fileLIZJ = C1898770zOy.LIZJ(fileLIZLLL, StringBuilderCache.release(sb2));
        C540660L2f.LJII(100, compressFormat, bitmap, fileLIZJ);
        C540660L2f.LJI(bitmap);
        File fileLIZLLL2 = LIZLLL();
        if (fileLIZLLL2.isDirectory()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIGCUgcFusionToolsImageUtils$clearFiles$1(fileLIZLLL2, null), 3, null);
        }
        return fileLIZJ.getAbsolutePath();
    }
}
