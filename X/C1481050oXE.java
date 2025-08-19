package X;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oXE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481050oXE {
    public static InputStream LIZIZ(Context context, Uri uri) {
        String path;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (Intrinsics.areEqual(MiPushMessage.KEY_CONTENT, uri.getScheme())) {
            return context.getContentResolver().openInputStream(uri);
        }
        String scheme = uri.getScheme();
        if ((scheme == null || scheme.length() == 0 || Intrinsics.areEqual("file", uri.getScheme())) && (path = uri.getPath()) != null) {
            return new FileInputStream(new File(path));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Long LIZ(android.content.Context r6, android.net.Uri r7) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = r7.getScheme()
            if (r0 == 0) goto L30
            int r0 = r0.length()
            if (r0 == 0) goto L30
            r0 = 0
        L12:
            r5 = 0
            if (r0 != 0) goto L73
            java.lang.String r1 = "file"
            java.lang.String r0 = r7.getScheme()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L73
            java.lang.String r1 = "content"
            java.lang.String r0 = r7.getScheme()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L72
            if (r6 == 0) goto L44
            goto L32
        L30:
            r0 = 1
            goto L12
        L32:
            android.content.ContentResolver r1 = r6.getContentResolver()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            if (r1 == 0) goto L44
            java.lang.String r0 = "r"
            android.content.res.AssetFileDescriptor r6 = r1.openAssetFileDescriptor(r7, r0)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            goto L45
        L3f:
            r0 = move-exception
            goto L67
        L41:
            r4 = move-exception
            r6 = r5
            goto L51
        L44:
            r6 = r5
        L45:
            if (r6 == 0) goto L6d
            long r0 = r6.getLength()     // Catch: java.lang.Exception -> L50 java.lang.Throwable -> L65
            java.lang.Long r5 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L50 java.lang.Throwable -> L65
            goto L6d
        L50:
            r4 = move-exception
        L51:
            java.lang.String r3 = "c.b.a.li.w.cro2.cus10"
            java.lang.String r2 = "gfisi"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L62
            if (r6 == 0) goto L61
            r6.close()
        L61:
            return r5
        L62:
            r0 = move-exception
            r5 = r6
            goto L67
        L65:
            r0 = move-exception
            r5 = r6
        L67:
            if (r5 == 0) goto L6c
            r5.close()
        L6c:
            throw r0
        L6d:
            if (r6 == 0) goto L72
            r6.close()
        L72:
            return r5
        L73:
            java.lang.String r1 = r7.getPath()
            if (r1 == 0) goto L86
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            long r0 = r0.length()
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
        L86:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1481050oXE.LIZ(android.content.Context, android.net.Uri):java.lang.Long");
    }

    public static boolean LIZJ(Context context, Uri uri) throws Throwable {
        InputStream fileInputStream;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            if (Intrinsics.areEqual(MiPushMessage.KEY_CONTENT, uri.getScheme())) {
                fileInputStream = context.getContentResolver().openInputStream(uri);
            } else {
                String scheme = uri.getScheme();
                if (scheme != null && scheme.length() != 0 && !Intrinsics.areEqual("file", uri.getScheme())) {
                    return false;
                }
                String path = uri.getPath();
                if (path != null) {
                    fileInputStream = new FileInputStream(new File(path));
                } else {
                    fileInputStream = null;
                }
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
            if (307 <= options.outWidth && 512 <= options.outHeight) {
                Long lLIZ = LIZ(context, uri);
                if (lLIZ == null) {
                    return false;
                }
                if (lLIZ.longValue() <= C1481040oXD.LIZ.getValue().intValue() * 1024) {
                    return true;
                }
                ToastUtil.centerToast(R.string.__res_0x7f11aa36);
                return false;
            }
            ToastUtil.centerToast(R.string.__res_0x7f11aa37);
            return false;
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.cus10", "isvalim", "java/lang/Error", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error when check selected Image: ");
            sb.append(e.getMessage());
            ALogger.e("CustomVipGiftNPCropFragment", StringBuilderCache.release(sb));
            ToastUtil.centerToast(R.string.__res_0x7f11aa33);
            return false;
        }
    }
}
