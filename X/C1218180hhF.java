package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hhF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218180hhF {
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c9 A[Catch: all -> 0x00e2, TryCatch #1 {all -> 0x00e2, blocks: (B:52:0x00c3, B:54:0x00c9, B:55:0x00d7), top: B:68:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap LJII(android.net.Uri r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1218180hhF.LJII(android.net.Uri):android.graphics.Bitmap");
    }

    public static final int LIZIZ(BitmapFactory.Options options, int i) {
        Intrinsics.checkNotNullParameter(options, "options");
        int i2 = options.outHeight;
        int i3 = options.outWidth;
        int screenWidth = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
        int i4 = 1;
        if (screenWidth <= 0) {
            return 1;
        }
        if (screenWidth < i) {
            screenWidth = i;
        }
        int i5 = i2 >> 1;
        for (int i6 = i3 >> 1; i5 >= i && i6 >= screenWidth; i6 >>= 1) {
            i4 <<= 1;
            i5 >>= 1;
        }
        return i4;
    }

    public static final byte[] LIZJ(int i, Bitmap bitmap) {
        float f;
        Bitmap originBitmap = bitmap;
        Intrinsics.checkNotNullParameter(originBitmap, "originBitmap");
        int width = originBitmap.getWidth();
        int height = originBitmap.getHeight();
        if (width > height) {
            f = height;
        } else {
            f = width;
        }
        float f2 = 720.0f / f;
        if (f2 <= 1.0f && f2 < 1.0f) {
            Matrix matrix = new Matrix();
            matrix.postScale(f2, f2);
            originBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(originBitmap, 0, 0, width, height, matrix, true);
            Intrinsics.checkNotNull(originBitmap);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        originBitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.facebook.datasource.DataSource] */
    public static final Bitmap LJ(Uri uri, Object obj) throws Throwable {
        DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage;
        CloseableReference closeableReference;
        CloseableBitmap closeableBitmap;
        ?? r5 = 0;
        underlyingBitmap = null;
        underlyingBitmap = null;
        underlyingBitmap = null;
        Bitmap underlyingBitmap = null;
        if (uri == null) {
            return null;
        }
        try {
            if (obj == null) {
                return null;
            }
            try {
                dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(ImageRequestBuilder.newBuilderWithSource(uri).build(), obj);
                try {
                    Object objLIZIZ = C1880780yvx.LIZIZ(dataSourceFetchDecodedImage);
                    if (objLIZIZ instanceof CloseableReference) {
                        closeableReference = (CloseableReference) objLIZIZ;
                    } else {
                        closeableReference = null;
                    }
                    if (closeableReference != null && (closeableBitmap = (CloseableBitmap) closeableReference.get()) != null) {
                        underlyingBitmap = closeableBitmap.getUnderlyingBitmap();
                    }
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.bitmap.BitmapUtilKt", "gbitfuri", "java/lang/Exception", ProfileManager.VERSION);
                    if (dataSourceFetchDecodedImage != null) {
                        dataSourceFetchDecodedImage.close();
                    }
                    return underlyingBitmap;
                }
            } catch (Exception e2) {
                e = e2;
                dataSourceFetchDecodedImage = null;
            } catch (Throwable th) {
                th = th;
                if (r5 != 0) {
                    r5.close();
                }
                throw th;
            }
            dataSourceFetchDecodedImage.close();
            return underlyingBitmap;
        } catch (Throwable th2) {
            th = th2;
            r5 = uri;
        }
    }

    public static final Bitmap LJFF(int i, int i2, Bitmap bitmap) {
        float f;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float f2 = 1.0f;
        if (fWidth > 0.0f) {
            f = (i * 1.0f) / fWidth;
        } else {
            f = 1.0f;
        }
        if (fHeight > 0.0f) {
            f2 = (i2 * 1.0f) / fHeight;
        }
        if (f > f2) {
            f = f2;
        }
        return LJI(bitmap, rectF, f);
    }

    public static final Bitmap LIZ(Context context, Bitmap inputBitmap, float f) {
        Intrinsics.checkNotNullParameter(inputBitmap, "inputBitmap");
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(inputBitmap);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            RenderScript renderScriptCreate = RenderScript.create(context);
            Intrinsics.checkNotNullExpressionValue(renderScriptCreate, "create(...)");
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            Intrinsics.checkNotNullExpressionValue(scriptIntrinsicBlurCreate, "create(...)");
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, inputBitmap);
            Intrinsics.checkNotNullExpressionValue(allocationCreateFromBitmap, "createFromBitmap(...)");
            Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Intrinsics.checkNotNullExpressionValue(allocationCreateFromBitmap2, "createFromBitmap(...)");
            scriptIntrinsicBlurCreate.setRadius(f);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.bitmap.BitmapUtilKt", "blubit", "java/lang/Exception", ProfileManager.VERSION);
            return inputBitmap;
        }
    }

    public static final Bitmap LJI(Bitmap bitmap, RectF rectF, float f) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        float fWidth = rectF.left + rectF.width();
        float fHeight = rectF.top + rectF.height();
        if (fWidth > bitmap.getWidth()) {
            rectF.right = bitmap.getWidth();
        }
        if (fHeight > bitmap.getHeight()) {
            rectF.bottom = bitmap.getHeight();
        }
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) rectF.height(), matrix, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00aa A[Catch: Exception -> 0x00af, TryCatch #0 {Exception -> 0x00af, blocks: (B:49:0x00a5, B:51:0x00aa), top: B:60:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJIIIIZZ(android.content.Context r12, android.graphics.Bitmap r13, java.lang.String r14) {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "sabittca"
            java.lang.String r3 = "c.s.a.u.aw.sea.vis.bitmap.BitmapUtilKt"
            java.lang.String r10 = "relativeFilePath: "
            java.lang.String r0 = "bitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "relativeFilePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.io.File r1 = new java.io.File
            r11 = 0
            if (r12 == 0) goto L3a
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r12)
        L1d:
            r1.<init>(r0, r14)
            boolean r0 = r1.exists()
            if (r0 != 0) goto L29
            r1.mkdirs()
        L29:
            java.io.File r8 = new java.io.File
            java.lang.String r0 = "to_be_searched_picture.jpg"
            r8.<init>(r1, r0)
            boolean r0 = r8.exists()
            if (r0 == 0) goto L3c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r8)
            goto L3c
        L3a:
            r0 = r11
            goto L1d
        L3c:
            r8.createNewFile()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6c
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6c
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6c
            java.io.BufferedOutputStream r9 = new java.io.BufferedOutputStream     // Catch: java.lang.Exception -> L65 java.lang.Throwable -> La1
            r9.<init>(r7)     // Catch: java.lang.Exception -> L65 java.lang.Throwable -> La1
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L9f
            r0 = 95
            r13.compress(r1, r0, r9)     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L9f
            r9.flush()     // Catch: java.lang.Exception -> L57
            r9.close()     // Catch: java.lang.Exception -> L57
            goto L5c
        L57:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            goto L5d
        L5c:
            r0 = r11
        L5d:
            r7.close()
            if (r0 == 0) goto L9a
            return r11
        L63:
            r0 = move-exception
            goto L6f
        L65:
            r0 = move-exception
            r9 = r11
            goto L6f
        L68:
            r1 = move-exception
            r7 = r11
            r9 = r11
            goto La3
        L6c:
            r0 = move-exception
            r7 = r11
            r9 = r11
        L6f:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L9f
            java.lang.String r2 = "saveBitmapToCache"
            java.lang.String r1 = ", "
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L9f
            java.lang.String r1 = O.O.C(r10, r14, r1, r0)     // Catch: java.lang.Throwable -> L9f
            r0 = 6
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r2, r1)     // Catch: java.lang.Throwable -> L9f
            if (r9 == 0) goto L87
            r9.flush()     // Catch: java.lang.Exception -> L8e
        L87:
            if (r9 == 0) goto L8c
            r9.close()     // Catch: java.lang.Exception -> L8e
        L8c:
            r0 = r11
            goto L92
        L8e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        L92:
            if (r7 == 0) goto L97
            r7.close()
        L97:
            if (r0 == 0) goto L9a
            return r11
        L9a:
            java.lang.String r0 = r8.getAbsolutePath()
            return r0
        L9f:
            r1 = move-exception
            goto La3
        La1:
            r1 = move-exception
            r9 = r11
        La3:
            if (r9 == 0) goto La8
            r9.flush()     // Catch: java.lang.Exception -> Laf
        La8:
            if (r9 == 0) goto Lad
            r9.close()     // Catch: java.lang.Exception -> Laf
        Lad:
            r0 = r11
            goto Lb3
        Laf:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        Lb3:
            if (r7 == 0) goto Lb8
            r7.close()
        Lb8:
            if (r0 == 0) goto Lbb
            return r11
        Lbb:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1218180hhF.LJIIIIZZ(android.content.Context, android.graphics.Bitmap, java.lang.String):java.lang.String");
    }
}
