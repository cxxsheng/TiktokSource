package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.view.View;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534830KrW {
    public static final String LIZLLL(int i) {
        int[] iArrLIZ = C10K4.LIZ(i);
        if (iArrLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iArrLIZ[0]);
            sb.append('_');
            sb.append(iArrLIZ[1]);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                return strRelease;
            }
        }
        return "";
    }

    public static final int LJ(int i, Float f, Float f2) {
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        if (f != null) {
            fArr[1] = f.floatValue();
        }
        if (f2 != null) {
            fArr[2] = f2.floatValue();
        }
        return Color.HSVToColor(fArr);
    }

    public static final void LIZ(final Context context, String str, final View view) {
        ImageRequest imageRequestFromUri;
        Intrinsics.checkNotNullParameter(view, "view");
        if (str != null && str.length() != 0 && (imageRequestFromUri = ImageRequest.fromUri(str)) != null) {
            final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = ImagePipelineFactory.getInstance().getImagePipeline().fetchDecodedImage(imageRequestFromUri, null);
            dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0L21
                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                    dataSource.close();
                }

                /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onNewResultImpl(android.graphics.Bitmap r6) {
                    /*
                        r5 = this;
                        if (r6 == 0) goto L4a
                        android.view.View r4 = r2     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L41
                        android.content.Context r3 = r3     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L41
                        android.graphics.Bitmap$Config r0 = r6.getConfig()     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L41
                        if (r0 == 0) goto L31
                        android.graphics.Bitmap$Config r1 = r6.getConfig()     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L41
                    L10:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L41
                        r0 = 0
                        android.graphics.Bitmap r2 = r6.copy(r1, r0)     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L41
                        if (r2 == 0) goto L4a
                        boolean r0 = r2.isRecycled()     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L41
                        if (r0 != 0) goto L4a
                        android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L41
                        if (r3 == 0) goto L2f
                        android.content.res.Resources r0 = r3.getResources()     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L41
                    L28:
                        r1.<init>(r0, r2)     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L41
                        r4.setBackground(r1)     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L41
                        goto L4a
                    L2f:
                        r0 = 0
                        goto L28
                    L31:
                        android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L41
                        goto L10
                    L34:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.p.ut.ImageUtilsKt$bindImageBackground$1$1"
                        java.lang.String r2 = "oneresimp"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L41
                        goto L4f
                    L41:
                        r1 = move-exception
                        com.facebook.datasource.DataSource<com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>> r0 = r1
                        if (r0 == 0) goto L49
                        r0.close()
                    L49:
                        throw r1
                    L4a:
                        com.facebook.datasource.DataSource<com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>> r0 = r1
                        if (r0 == 0) goto L56
                        goto L53
                    L4f:
                        com.facebook.datasource.DataSource<com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>> r0 = r1
                        if (r0 == 0) goto L56
                    L53:
                        r0.close()
                    L56:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0L21.onNewResultImpl(android.graphics.Bitmap):void");
                }
            }, C438810H2m.LIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.Bitmap LIZJ(java.io.File r17, int r18, int r19) {
        /*
            android.graphics.BitmapFactory$Options r7 = new android.graphics.BitmapFactory$Options
            r7.<init>()
            r6 = 1
            r7.inJustDecodeBounds = r6
            java.lang.String r0 = r17.getAbsolutePath()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0, r7)
            int r3 = r7.outHeight
            int r2 = r7.outWidth
            r5 = 2
            r4 = r19
            r8 = r18
            if (r3 > r4) goto Lb9
            if (r2 > r8) goto Lb9
            r1 = 1
        L1d:
            r7.inSampleSize = r1
            r4 = 0
            r7.inJustDecodeBounds = r4
            java.lang.String r0 = r17.getAbsolutePath()
            android.graphics.Bitmap r13 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0, r7)
            if (r13 == 0) goto La7
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            android.media.ExifInterface r9 = new android.media.ExifInterface
            java.lang.String r0 = r17.getAbsolutePath()
            r9.<init>(r0)
            r2 = 100022(0x186b6, float:1.4016E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r9)
            java.lang.String r3 = "Orientation"
            if (r0 != 0) goto Lb4
            java.lang.Object[] r10 = new java.lang.Object[r5]
            r10[r4] = r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r10[r6] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r9, r10)
            if (r0 != 0) goto Lb4
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;I)I"
            r12.<init>(r4, r0)
            r0 = -454679692(0xffffffffe4e62374, float:-3.3962446E22)
            r12.setHashTokenValue(r0)
            r12.psm = r4
            r6 = 100022(0x186b6, float:1.4016E-40)
            java.lang.String r7 = "android/media/ExifInterface"
            java.lang.String r8 = "getAttributeInt"
            java.lang.String r11 = "int"
            com.bytedance.helios.statichook.api.Result r2 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r2.isIntercept()
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = r2.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r2 = r0.intValue()
        L86:
            r0 = 3
            if (r2 == r0) goto Lae
            r0 = 6
            if (r2 == r0) goto La8
            r0 = 8
            if (r2 != r0) goto L95
            r0 = 1132920832(0x43870000, float:270.0)
            r1.postRotate(r0)
        L95:
            r14 = 0
            int r16 = r13.getWidth()
            int r17 = r13.getHeight()
            r19 = 1
            r15 = r14
            r18 = r1
            android.graphics.Bitmap r13 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r13, r14, r15, r16, r17, r18, r19)
        La7:
            return r13
        La8:
            r0 = 1119092736(0x42b40000, float:90.0)
            r1.postRotate(r0)
            goto L95
        Lae:
            r0 = 1127481344(0x43340000, float:180.0)
            r1.postRotate(r0)
            goto L95
        Lb4:
            int r2 = r9.getAttributeInt(r3, r4)
            goto L86
        Lb9:
            int r3 = r3 / r5
            int r2 = r2 / r5
            r1 = 1
        Lbc:
            int r0 = r3 / r1
            if (r0 < r4) goto L1d
            int r0 = r2 / r1
            if (r0 < r8) goto L1d
            int r1 = r1 * 2
            goto Lbc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C534830KrW.LIZJ(java.io.File, int, int):android.graphics.Bitmap");
    }

    public static final File LIZIZ(File imageFile, int i, int i2, Bitmap.CompressFormat compressFormat, int i3, String destinationPath) throws Throwable {
        Intrinsics.checkNotNullParameter(imageFile, "imageFile");
        Intrinsics.checkNotNullParameter(destinationPath, "destinationPath");
        File parentFile = new File(destinationPath).getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(destinationPath);
            try {
                Bitmap bitmapLIZJ = LIZJ(imageFile, i, i2);
                if (bitmapLIZJ != null) {
                    if (compressFormat != null) {
                        bitmapLIZJ.compress(compressFormat, i3, fileOutputStream2);
                    }
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    return new File(destinationPath);
                }
                File file = new File(destinationPath);
                IOUtils.copyFile(imageFile, file, false);
                fileOutputStream2.flush();
                fileOutputStream2.close();
                return file;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
