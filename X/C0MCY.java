package X;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEVideoUtils;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.vesdk.VEUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MCY, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MCY {
    public static final C0MCY LIZ = new C0MCY();
    public static final LruCache<String, C0LYG> LIZIZ = new LruCache<>(100);

    static {
        new LruCache(100);
    }

    public static C0MCZ LIZIZ(String strInVideo) {
        Intrinsics.checkNotNullParameter(strInVideo, "strInVideo");
        int[] iArr = new int[16];
        int audioFileInfo = TEVideoUtils.getAudioFileInfo(strInVideo, iArr);
        if (audioFileInfo == 0) {
            C0MCZ c0mcz = new C0MCZ();
            c0mcz.LIZ = iArr[3];
            return c0mcz;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAudioFileInfo error with code=");
        sb.append(audioFileInfo);
        C1765120vvP.LIZJ("MediaUtil", StringBuilderCache.release(sb));
        return null;
    }

    @JvmStatic
    public static final boolean LJFF(String str) {
        String scheme;
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                scheme = uri.getScheme();
            } else {
                scheme = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.co.publicUtils.med5", "ismeduripat", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (Intrinsics.areEqual(MiPushMessage.KEY_CONTENT, scheme)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZJ(android.content.Context r11, java.lang.String r12) {
        /*
            java.lang.String r0 = "filepath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            r2 = 0
            if (r0 == 0) goto L12
            return r2
        L12:
            boolean r0 = LJFF(r12)     // Catch: java.lang.Exception -> La8
            if (r0 == 0) goto L3a
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> La8
            r0 = 24
            if (r1 < r0) goto L3a
            android.content.ContentResolver r3 = r11.getContentResolver()     // Catch: java.lang.Exception -> La8
            android.net.Uri r1 = android.net.Uri.parse(r12)     // Catch: java.lang.Exception -> La8
            java.lang.String r0 = "r"
            android.os.ParcelFileDescriptor r0 = r3.openFileDescriptor(r1, r0)     // Catch: java.lang.Exception -> La8
            if (r0 == 0) goto L3a
            java.io.FileDescriptor r0 = r0.getFileDescriptor()     // Catch: java.lang.Exception -> La8
            if (r0 == 0) goto L3a
            android.media.ExifInterface r9 = new android.media.ExifInterface     // Catch: java.lang.Exception -> La8
            r9.<init>(r0)     // Catch: java.lang.Exception -> La8
            goto L3f
        L3a:
            android.media.ExifInterface r9 = new android.media.ExifInterface     // Catch: java.lang.Exception -> La8
            r9.<init>(r12)     // Catch: java.lang.Exception -> La8
        L3f:
            r4 = -1
            if (r9 == 0) goto L9c
            r5 = 100022(0x186b6, float:1.4016E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9)
            java.lang.String r3 = "Orientation"
            if (r0 != 0) goto L9d
            r0 = 2
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r2] = r3
            r1 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r10[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9, r10)
            if (r0 != 0) goto L9d
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;I)I"
            r12.<init>(r2, r0)
            r0 = 2087662141(0x7c6f323d, float:4.9679116E36)
            r12.setHashTokenValue(r0)
            r12.psm = r2
            r6 = 100022(0x186b6, float:1.4016E-40)
            java.lang.String r7 = "android/media/ExifInterface"
            java.lang.String r8 = "getAttributeInt"
            java.lang.String r11 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r0.intValue()
        L90:
            r0 = 3
            if (r1 == r0) goto La5
            r0 = 6
            if (r1 == r0) goto La2
            r0 = 8
            if (r1 != r0) goto L9c
            r2 = 270(0x10e, float:3.78E-43)
        L9c:
            return r2
        L9d:
            int r1 = r9.getAttributeInt(r3, r4)
            goto L90
        La2:
            r2 = 90
            return r2
        La5:
            r2 = 180(0xb4, float:2.52E-43)
            return r2
        La8:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "1"
            java.lang.String r1 = "c.s.u.a.ed.co.publicUtils.med5"
            java.lang.String r0 = "gmedexi3int10"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MCY.LIZJ(android.content.Context, java.lang.String):int");
    }

    public final synchronized C0LYG LIZLLL(Context context, String str) {
        C0LYG c0lyg;
        C0LYG c0lyg2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String path = str;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(path);
        sb.append(new File(path).lastModified());
        String strRelease = StringBuilderCache.release(sb);
        c0lyg = LIZIZ.get(strRelease);
        if (c0lyg == null) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            if (LJ(context, options, path)) {
                c0lyg = c0lyg2;
                c0lyg2 = new C0LYG(path, options.outWidth, options.outHeight, LIZJ(context, path), ReportExperiment.REPORT_RANDOM_MAX, 0, 0, 0, 0, "image", 2016);
            } else {
                VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(path);
                if (videoFileInfo != null && videoFileInfo.width > 0 && videoFileInfo.height > 0 && videoFileInfo.maxDuration > 0) {
                    int i7 = videoFileInfo.width;
                    int i8 = videoFileInfo.height;
                    int i9 = videoFileInfo.rotation;
                    int i10 = videoFileInfo.maxDuration;
                    int i11 = videoFileInfo.bitrate;
                    int i12 = videoFileInfo.fps;
                    int i13 = videoFileInfo.codec;
                    int i14 = videoFileInfo.duration;
                    String videoEncodeTypeByID = VEUtils.getVideoEncodeTypeByID(i13);
                    Intrinsics.checkNotNullExpressionValue(videoEncodeTypeByID, "getVideoEncodeTypeByID(...)");
                    c0lyg = c0lyg2;
                    c0lyg2 = new C0LYG(path, i7, i8, i9, i10, i11, i12, i13, i14, videoEncodeTypeByID, 96);
                } else {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        try {
                            mediaMetadataRetriever.setDataSource(path);
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 18);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata != null) {
                                i = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
                            } else {
                                i = 0;
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 19);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 != null) {
                                i2 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2);
                            } else {
                                i2 = 0;
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 24);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 != null) {
                                i3 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3);
                            } else {
                                i3 = 0;
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 != null) {
                                i4 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4);
                            } else {
                                i4 = 0;
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 20);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 != null) {
                                i5 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5);
                            } else {
                                i5 = 0;
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 25);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6 != null) {
                                i6 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6);
                            } else {
                                i6 = 0;
                            }
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 12);
                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7 == null) {
                                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7 = "unknown";
                            }
                            path = path;
                            c0lyg = new C0LYG(path, i, i2, i3, i4, i5, i6, 0, 0, strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata7, 1632);
                            mediaMetadataRetriever.release();
                        } finally {
                            mediaMetadataRetriever.release();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.a.ed.co.publicUtils.med5", "grea1vimet1di", "java/lang/Exception", ProfileManager.VERSION);
                        c0lyg = new C0LYG(path, 0, 0, 0, 0, 0, 0, 0, 0, null, 4064);
                    }
                    c0lyg2 = c0lyg;
                }
            }
            LIZIZ.put(strRelease, c0lyg2);
        }
        return c0lyg;
    }

    public static boolean LJ(Context context, BitmapFactory.Options options, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        if (options == null) {
            try {
                options = new BitmapFactory.Options();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.u.a.ed.co.publicUtils.med5", "gmedfimimtyfodecbit", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        options.inJustDecodeBounds = true;
        LIZ(context, options, path);
        if (options.outMimeType != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(android.content.Context r8, android.graphics.BitmapFactory.Options r9, java.lang.String r10) throws java.lang.Throwable {
        /*
            boolean r0 = LJFF(r10)
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "decbit"
            java.lang.String r4 = "c.s.u.a.ed.co.publicUtils.med5"
            if (r0 == 0) goto L43
            r3 = 0
            android.content.ContentResolver r2 = r8.getContentResolver()     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L3a
            android.net.Uri r1 = android.net.Uri.parse(r10)     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L3a
            java.lang.String r0 = "r"
            android.os.ParcelFileDescriptor r1 = r2.openFileDescriptor(r1, r0)     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L3a
            if (r1 != 0) goto L20
            return
        L20:
            java.io.FileDescriptor r0 = r1.getFileDescriptor()     // Catch: java.lang.Exception -> L28 java.lang.Throwable -> L32
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor(r0, r3, r9)     // Catch: java.lang.Exception -> L28 java.lang.Throwable -> L32
            goto L3f
        L28:
            r0 = move-exception
            r3 = r1
            goto L2c
        L2b:
            r0 = move-exception
        L2c:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L30
            goto L3c
        L30:
            r0 = move-exception
            goto L34
        L32:
            r0 = move-exception
            r3 = r1
        L34:
            if (r3 == 0) goto L3b
            r3.close()
            throw r0
        L3a:
            r0 = move-exception
        L3b:
            throw r0
        L3c:
            if (r3 == 0) goto L4b
            r1 = r3
        L3f:
            r1.close()
            return
        L43:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r10, r9)     // Catch: java.lang.Exception -> L47
            goto L4c
        L47:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L4b:
            return
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MCY.LIZ(android.content.Context, android.graphics.BitmapFactory$Options, java.lang.String):void");
    }
}
