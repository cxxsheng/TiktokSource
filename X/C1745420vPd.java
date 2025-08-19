package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLongCoverRatioExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImWebpEmojiSetting;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.vivo.push.BuildConfig;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

/* renamed from: X.0vPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745420vPd {
    public static final HashMap<Integer, Integer> LIZ;

    public static int LJI(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt("Orientation", 0);
        }
        Object[] objArr = {"Orientation", 0};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt("Orientation", 0);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(-471926448);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt("Orientation", 0);
    }

    static {
        HashMap<Integer, Integer> map = new HashMap<>();
        LIZ = map;
        map.put(70, 29);
        map.put(80, 27);
        map.put(85, 25);
        map.put(90, 22);
    }

    public static boolean LJIJ(String str) {
        return "gif".equalsIgnoreCase(str);
    }

    public static void LJFF(File file) {
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
    }

    public static boolean LJIJJ(String str) {
        if (!LiveAudienceAvatarConfig.V2.equalsIgnoreCase(str)) {
            if (((Boolean) ImWebpEmojiSetting.LIZ.getValue()).booleanValue() && "awebp".equalsIgnoreCase(str)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static int LJII(BitmapFactory.Options options) {
        int i = options.outWidth;
        int i2 = options.outHeight;
        if (i % 2 == 1) {
            i++;
        }
        if (i2 % 2 == 1) {
            i2++;
        }
        int iMax = Math.max(i, i2);
        float fMin = Math.min(i, i2) / iMax;
        if (fMin <= 1.0f && fMin > 0.5625d) {
            if (iMax < 1664) {
                return 1;
            }
            if (iMax < 4990) {
                return 2;
            }
            if (iMax > 4990 && iMax < 10240) {
                return 4;
            }
            int i3 = iMax / OpenOptimizeTakePhotoMaxH.OPTION_H;
            if (i3 == 0) {
                return 1;
            }
            return i3;
        }
        double d = fMin;
        if (d <= 0.5625d && d > 0.5d) {
            int i4 = iMax / OpenOptimizeTakePhotoMaxH.OPTION_H;
            if (i4 == 0) {
                return 1;
            }
            return i4;
        }
        return (int) Math.ceil(iMax / (1280.0d / d));
    }

    public static Bitmap LJIIIZ(String str) throws IOException {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            if (C1900090zR6.LJIILL(str)) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
            }
            try {
                InputStream inputStream = BdFileSystem.getInputStream(C1740710vI2.LIZJ(), Uri.parse(str));
                try {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStream, null, options);
                    if (inputStream != null) {
                        try {
                            try {
                                inputStream.close();
                                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                            } catch (FileNotFoundException e) {
                                e = e;
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ima38", "gbit", "java/io/FileNotFoundException", ProfileManager.VERSION);
                                C559630LqQ.LJ(e);
                                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ima38", "gbit", "java/lang/Exception", ProfileManager.VERSION);
                            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream != null) {
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.recycle();
                            }
                            C559630LqQ.LJ(e);
                            return null;
                        }
                    }
                } finally {
                }
            } catch (FileNotFoundException e3) {
                e = e3;
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
        } catch (Exception e4) {
            e = e4;
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
        }
    }

    public static String LJIIJJI(String str) {
        if (!C1900090zR6.LJIILL(str)) {
            if (!TextUtils.isEmpty(str) && BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(str))) {
                String strLJIILL = LJIILL(str);
                if (!TextUtils.isEmpty(strLJIILL)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()).getPath());
                    sb.append("/check/");
                    sb.append(strLJIILL);
                    sb.append(".jpg");
                    return StringBuilderCache.release(sb);
                }
                return str;
            }
            return str;
        }
        if (!TextUtils.isEmpty(str) && FileUtils.exists(str)) {
            String strLJIILL2 = LJIILL(str);
            if (!TextUtils.isEmpty(strLJIILL2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()).getPath());
                sb2.append("/check/");
                sb2.append(strLJIILL2);
                sb2.append(".jpg");
                return StringBuilderCache.release(sb2);
            }
            return str;
        }
        return str;
    }

    public static String LJIILL(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("0");
                    sb.append(hexString);
                    hexString = StringBuilderCache.release(sb);
                }
                stringBuffer.append(hexString);
            }
            String string = stringBuffer.toString();
            File file = new File(str);
            return string + "_" + file.getTotalSpace() + "_" + file.lastModified();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ima38", "getUniqueFileName", "java/lang/Exception", ProfileManager.VERSION);
            return C0IF4.LIZIZ(str);
        }
    }

    public static int LJIIJ(String str) {
        ExifInterface exifInterface;
        int i = 0;
        InputStream inputStream = null;
        try {
            if (C1900090zR6.LJIILL(str)) {
                exifInterface = new ExifInterface(str);
            } else {
                try {
                    inputStream = BdFileSystem.getInputStream(C1740710vI2.LIZJ(), Uri.parse(str));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ima38", "getBitmapDegree", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJ(e);
                }
                if (inputStream != null && Build.VERSION.SDK_INT >= 24) {
                    exifInterface = new ExifInterface(inputStream);
                } else {
                    exifInterface = new ExifInterface(C1900090zR6.LJIIJ(C1740710vI2.LIZJ(), str));
                }
            }
            int iLJI = LJI(exifInterface);
            if (iLJI != 3) {
                if (iLJI != 6) {
                    if (iLJI == 8) {
                        i = 270;
                    }
                } else {
                    i = 90;
                }
            } else {
                i = 180;
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.ima38", "getBitmapDegree", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJ(th);
                if (inputStream != null) {
                }
            } catch (Throwable th2) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        throw th2;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.ima38", "getBitmapDegree", "java/io/IOException", ProfileManager.VERSION);
                        C559630LqQ.LJ(e2);
                        throw th2;
                    }
                }
                throw th2;
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
                return i;
            } catch (IOException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.sd.ut.ima38", "getBitmapDegree", "java/io/IOException", ProfileManager.VERSION);
                C559630LqQ.LJ(e3);
            }
        }
        return i;
    }

    public static boolean LJIJI(int i, int i2) {
        if (i > 0 && i2 > 0) {
            float f = i;
            float f2 = i2;
            if (ImLongCoverRatioExperiment.LIZ(f, f2) || ImLongCoverRatioExperiment.LIZIZ(f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String LJIIZILJ(String str, boolean z) {
        String extension = FileUtils.getExtension(str);
        if (!TextUtils.isEmpty(extension)) {
            if (!z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(".");
                sb.append(extension);
                return StringBuilderCache.release(sb);
            }
            return ".heic";
        }
        if (!z) {
            return ".jpg";
        }
        return ".heic";
    }

    public static File LJJ(String str, String str2) throws IOException {
        Bitmap bitmapLJIIIZ = LJIIIZ(str);
        if (bitmapLJIIIZ == null) {
            return null;
        }
        int iLJIIJ = LJIIJ(str);
        if (iLJIIJ > 0) {
            Bitmap bitmapRotateBitmap = BitmapUtils.rotateBitmap(bitmapLJIIIZ, iLJIIJ);
            if (bitmapRotateBitmap != bitmapLJIIIZ) {
                bitmapLJIIIZ.recycle();
            }
            bitmapLJIIIZ = bitmapRotateBitmap;
        }
        File fileLIZIZ = LIZIZ(82, str2, bitmapLJIIIZ);
        bitmapLJIIIZ.recycle();
        return fileLIZIZ;
    }

    public static void LIZ(RemoteImageView remoteImageView, UrlModel urlModel) {
        if (remoteImageView != null && remoteImageView.getContext() != null) {
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(remoteImageView.getContext().getResources());
            genericDraweeHierarchyBuilder.setPlaceholderImage(R.drawable.im_share_sticker_cover_opt);
            genericDraweeHierarchyBuilder.setFailureImage(R.drawable.im_share_sticker_cover_opt);
            remoteImageView.setHierarchy(genericDraweeHierarchyBuilder.build());
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cause_");
            sb.append("ShareStickerSimpleViewHolder");
            c555440Ljf.LIZ(StringBuilderCache.release(sb));
            c555440Ljf.LIZ.setUrlModel(urlModel);
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
    }

    public static boolean LJIIIIZZ(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str2);
        if (C1900090zR6.LJIILL(str)) {
            return FileUtils.copyFile(str, file.getParent(), file.getName());
        }
        try {
            return C1900090zR6.LJ(C1740710vI2.LIZJ().getContentResolver().openInputStream(Uri.parse(str)), file.getParent(), file.getName());
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ima38", "copyFilePath", "java/io/FileNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static String LJIIL(String str, boolean z) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!C1900090zR6.LJIILL(str)) {
            if (!TextUtils.isEmpty(str) && BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(str))) {
                String strLJIILL = LJIILL(str);
                if (!TextUtils.isEmpty(strLJIILL)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()).getPath());
                    sb.append("/thumb/");
                    sb.append(strLJIILL);
                    sb.append(".jpg");
                    return StringBuilderCache.release(sb);
                }
                return str;
            }
            return str;
        }
        if (new File(str).exists()) {
            String strLJIILL2 = LJIILL(str);
            if (!TextUtils.isEmpty(strLJIILL2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()).getPath());
                sb2.append("/thumb/");
                sb2.append(strLJIILL2);
                String strRelease = StringBuilderCache.release(sb2);
                if (z) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(".jpg");
                    return StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append(".");
                sb4.append(FileUtils.getExtension(str));
                return StringBuilderCache.release(sb4);
            }
            return str;
        }
        return str;
    }

    public static File LIZJ(int i, String str, Bitmap bitmap) {
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        File file = new File(str);
        LJFF(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(compressFormat, i, fileOutputStream);
                fileOutputStream.close();
                return file;
            } finally {
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ima38", "bit3imfi", "java/io/IOException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return file;
        }
    }

    public static boolean LJIL(int i, int i2, int[] iArr) {
        if (i <= 504 && i >= 360 && i2 <= 504 && i2 > 360) {
            return false;
        }
        float f = i / i2;
        if (i >= i2) {
            if (i > 504) {
                i = BuildConfig.VERSION_CODE;
            } else if (i < 360) {
                i = 360;
            }
            i2 = (int) (i / f);
        } else {
            if (i2 > 504) {
                i2 = BuildConfig.VERSION_CODE;
            } else if (i2 < 360) {
                i2 = 360;
            }
            i = (int) (i2 * f);
        }
        iArr[0] = i;
        iArr[1] = i2;
        return true;
    }

    public static File LIZIZ(int i, String str, Bitmap bitmap) {
        File file = new File(str);
        LJFF(file);
        boolean zLIZ = false;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                zLIZ = PlatformAbility.LIZIZ.getEncoder().LIZ(bitmap, i, fileOutputStream);
                if (!zLIZ && file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bitmap2HeifImageFile result ");
                sb.append(zLIZ);
                IMLog.i("ImageUtils-im-media", StringBuilderCache.release(sb));
                fileOutputStream.close();
            } finally {
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.ima38", "bitmap2HeifImageFile", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bitmap2HeifImageFile error ");
            sb2.append(th.getMessage());
            IMLog.i("ImageUtils-im-media", StringBuilderCache.release(sb2));
            C559630LqQ.LJ(th);
            CrashlyticsWrapper.logException(th);
        }
        if (zLIZ) {
            return file;
        }
        return null;
    }

    public static String LJIILLIIL(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!C1900090zR6.LJIILL(str)) {
            if (!TextUtils.isEmpty(str) && BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(str))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LJIILL(str));
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                if (!TextUtils.isEmpty(strRelease)) {
                    String strLJIIZILJ = LJIIZILJ(str, z);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()).getPath());
                    sb2.append("/thumb/");
                    sb2.append(strRelease);
                    sb2.append(strLJIIZILJ);
                    return StringBuilderCache.release(sb2);
                }
                return str;
            }
            return str;
        }
        if (new File(str).exists()) {
            String strLJIILL = LJIILL(str);
            if (!TextUtils.isEmpty(strLJIILL)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()).getPath());
                sb3.append("/thumb/");
                sb3.append(strLJIILL);
                sb3.append(str2);
                String strRelease2 = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease2);
                sb4.append(LJIIZILJ(str, z));
                return StringBuilderCache.release(sb4);
            }
            return str;
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00b5 A[EXC_TOP_SPLITTER, PHI: r11
      0x00b5: PHI (r11v2 java.io.InputStream) = (r11v1 java.io.InputStream), (r11v5 java.io.InputStream) binds: [B:37:0x00b3, B:33:0x00a7] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJ(java.lang.String r13, java.lang.String r14, com.ss.android.ugc.aweme.im.service.callbacks.ISimpleCallback<java.lang.String> r15) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1745420vPd.LJ(java.lang.String, java.lang.String, com.ss.android.ugc.aweme.im.service.callbacks.ISimpleCallback):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r2v12, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.graphics.Bitmap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap LJIILIIL(java.lang.String r7, android.graphics.BitmapFactory.Options r8, int r9, int r10) {
        /*
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r6 = "1"
            java.lang.String r5 = "gsca1bit"
            java.lang.String r4 = "c.s.a.u.aw.i.sd.ut.ima38"
            r0 = 0
            r3 = 0
            r8.inJustDecodeBounds = r0     // Catch: java.lang.Exception -> L5c
            int r0 = LJII(r8)     // Catch: java.lang.Exception -> L5c
            r8.inSampleSize = r0     // Catch: java.lang.Exception -> L5c
            boolean r0 = X.C1900090zR6.LJIILL(r7)     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L1d
            android.graphics.Bitmap r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r7, r8)     // Catch: java.lang.Exception -> L5c
            goto L51
        L1d:
            android.content.Context r1 = X.C1740710vI2.LIZJ()     // Catch: java.io.FileNotFoundException -> L47 java.lang.Exception -> L5c
            android.net.Uri r0 = android.net.Uri.parse(r7)     // Catch: java.io.FileNotFoundException -> L47 java.lang.Exception -> L5c
            java.io.InputStream r0 = bytedance.io.BdFileSystem.getInputStream(r1, r0)     // Catch: java.io.FileNotFoundException -> L47 java.lang.Exception -> L5c
            android.graphics.Bitmap r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(r0, r3, r8)     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L51
            r0.close()     // Catch: java.io.FileNotFoundException -> L33 java.lang.Exception -> L5f
            goto L51
        L33:
            r1 = move-exception
            goto L49
        L35:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r2, r6)     // Catch: java.io.FileNotFoundException -> L47 java.lang.Exception -> L5c
            if (r0 == 0) goto L46
            r0.close()     // Catch: java.lang.Throwable -> L3f
            goto L46
        L3f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r2, r6)     // Catch: java.io.FileNotFoundException -> L47 java.lang.Exception -> L5c
            r1.addSuppressed(r0)     // Catch: java.io.FileNotFoundException -> L47 java.lang.Exception -> L5c
        L46:
            throw r1     // Catch: java.io.FileNotFoundException -> L47 java.lang.Exception -> L5c
        L47:
            r1 = move-exception
            r2 = r3
        L49:
            java.lang.String r0 = "java/io/FileNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)     // Catch: java.lang.Exception -> L5f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Exception -> L5f
        L51:
            if (r2 == 0) goto L5b
            r0 = 1
            android.graphics.Bitmap r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r2, r9, r10, r0)     // Catch: java.lang.Exception -> L59
            goto L5b
        L59:
            r1 = move-exception
            goto L60
        L5b:
            return r2
        L5c:
            r1 = move-exception
            r2 = r3
            goto L60
        L5f:
            r1 = move-exception
        L60:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            if (r2 == 0) goto L6a
            r2.recycle()
        L6a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1745420vPd.LJIILIIL(java.lang.String, android.graphics.BitmapFactory$Options, int, int):android.graphics.Bitmap");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0064 A[Catch: Exception -> 0x0069, TRY_LEAVE, TryCatch #4 {Exception -> 0x0069, blocks: (B:24:0x0054, B:26:0x005a, B:31:0x0064), top: B:50:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r7v12, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v8, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r7v9, types: [android.graphics.Bitmap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap LJIILJJIL(java.lang.String r8, android.graphics.BitmapFactory.Options r9, int r10, int r11) throws java.io.IOException {
        /*
            java.lang.String r7 = "java/lang/Throwable"
            java.lang.String r5 = "1"
            java.lang.String r4 = "getScaleBitmapV2"
            java.lang.String r3 = "c.s.a.u.aw.i.sd.ut.ima38"
            r6 = 0
            r2 = 0
            r9.inJustDecodeBounds = r6     // Catch: java.lang.Exception -> L6c
            int r0 = LJII(r9)     // Catch: java.lang.Exception -> L6c
            r9.inSampleSize = r0     // Catch: java.lang.Exception -> L6c
            boolean r0 = X.C1900090zR6.LJIILL(r8)     // Catch: java.lang.Exception -> L6c
            if (r0 == 0) goto L1d
            android.graphics.Bitmap r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r8, r9)     // Catch: java.lang.Exception -> L6c
            goto L51
        L1d:
            android.content.Context r1 = X.C1740710vI2.LIZJ()     // Catch: java.io.FileNotFoundException -> L47 java.lang.Exception -> L6c
            android.net.Uri r0 = android.net.Uri.parse(r8)     // Catch: java.io.FileNotFoundException -> L47 java.lang.Exception -> L6c
            java.io.InputStream r0 = bytedance.io.BdFileSystem.getInputStream(r1, r0)     // Catch: java.io.FileNotFoundException -> L47 java.lang.Exception -> L6c
            android.graphics.Bitmap r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(r0, r2, r9)     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L51
            r0.close()     // Catch: java.io.FileNotFoundException -> L33 java.lang.Exception -> L6f
            goto L51
        L33:
            r1 = move-exception
            goto L49
        L35:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r7, r5)     // Catch: java.io.FileNotFoundException -> L47 java.lang.Exception -> L6c
            if (r0 == 0) goto L46
            r0.close()     // Catch: java.lang.Throwable -> L3f
            goto L46
        L3f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r7, r5)     // Catch: java.io.FileNotFoundException -> L47 java.lang.Exception -> L6c
            r1.addSuppressed(r0)     // Catch: java.io.FileNotFoundException -> L47 java.lang.Exception -> L6c
        L46:
            throw r1     // Catch: java.io.FileNotFoundException -> L47 java.lang.Exception -> L6c
        L47:
            r1 = move-exception
            r7 = r2
        L49:
            java.lang.String r0 = "java/io/FileNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)     // Catch: java.lang.Exception -> L6f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Exception -> L6f
        L51:
            r1 = 1
            if (r7 == 0) goto L62
            int r0 = r7.getWidth()     // Catch: java.lang.Exception -> L69
            if (r0 > r10) goto L61
            int r0 = r7.getHeight()     // Catch: java.lang.Exception -> L69
            if (r0 > r11) goto L61
            goto L62
        L61:
            r6 = 1
        L62:
            if (r6 == 0) goto L6b
            android.graphics.Bitmap r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r7, r10, r11, r1)     // Catch: java.lang.Exception -> L69
            goto L6b
        L69:
            r1 = move-exception
            goto L70
        L6b:
            return r7
        L6c:
            r1 = move-exception
            r7 = r2
            goto L70
        L6f:
            r1 = move-exception
        L70:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            if (r7 == 0) goto L7a
            r7.recycle()
        L7a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1745420vPd.LJIILJJIL(java.lang.String, android.graphics.BitmapFactory$Options, int, int):android.graphics.Bitmap");
    }

    public static int LIZLLL(int i, int i2, String str, String str2) {
        Bitmap bitmapLJIILIIL;
        InputStream inputStreamOpenInputStream;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
        if (!C1900090zR6.LJIILL(str)) {
            if (!TextUtils.isEmpty(str) && BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(str))) {
                if (C1900090zR6.LJIILJJIL(str)) {
                    if (LJIIIIZZ(str, str2)) {
                        return 3;
                    }
                    return 1;
                }
                try {
                    inputStreamOpenInputStream = C1740710vI2.LIZJ().getContentResolver().openInputStream(Uri.parse(str));
                } catch (FileNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ima38", "checkCompressImageByUri", "java/io/FileNotFoundException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    inputStreamOpenInputStream = null;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream, null, options);
                int[] iArr = new int[2];
                if (!LJIJJLI(options.outWidth, options.outHeight, i, i2, iArr)) {
                    try {
                        inputStreamOpenInputStream = C1740710vI2.LIZJ().getContentResolver().openInputStream(Uri.parse(str));
                    } catch (FileNotFoundException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.ima38", "checkCompressImageByUri", "java/io/FileNotFoundException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream, null, null);
                } else {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = LJIILIIL(str, options, iArr[0], iArr[1]);
                }
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream != null && !TextUtils.isEmpty(str2)) {
                    File fileLIZJ = LIZJ(80, str2, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.recycle();
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.sd.ut.ima38", "checkCompressImageByUri", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        }
                    }
                    if (fileLIZJ.exists()) {
                        return 3;
                    }
                    return 2;
                }
                return 2;
            }
            return 1;
        }
        if (!FileUtils.exists(str)) {
            return 1;
        }
        if (FileUtils.isGif(new File(str))) {
            if (!LJIIIIZZ(str, str2)) {
                return 1;
            }
            return 3;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options2);
        int[] iArr2 = new int[2];
        if (!LJIJJLI(options2.outWidth, options2.outHeight, i, i2, iArr2)) {
            bitmapLJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
        } else {
            bitmapLJIILIIL = LJIILIIL(str, options2, iArr2[0], iArr2[1]);
        }
        if (bitmapLJIILIIL != null && !TextUtils.isEmpty(str2)) {
            File fileLIZJ2 = LIZJ(80, str2, bitmapLJIILIIL);
            bitmapLJIILIIL.recycle();
            if (fileLIZJ2.exists()) {
                return 3;
            }
            return 2;
        }
        return 2;
    }

    public static boolean LJIJJLI(int i, int i2, int i3, int i4, int[] iArr) {
        if (i <= i3 && i2 <= i4) {
            iArr[0] = i;
            iArr[1] = i2;
            return false;
        }
        float f = i / i2;
        float f2 = i3;
        float f3 = i4;
        if (f > f2 / f3) {
            i4 = (int) (f2 / f);
        } else {
            i3 = (int) (f3 * f);
        }
        iArr[0] = i3;
        iArr[1] = i4;
        return true;
    }
}
