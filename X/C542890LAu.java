package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LAu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542890LAu {
    public static final Canvas LIZIZ(Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        return canvas;
    }

    public static final void LJ(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    public static final boolean LIZLLL(String str) {
        String scheme;
        if (str.length() == 0) {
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.ut.bit7", "ismeduripat", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (Intrinsics.areEqual(MiPushMessage.KEY_CONTENT, scheme)) {
            return true;
        }
        return false;
    }

    public static final ExifInterface LIZJ(Context context, String str) throws FileNotFoundException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FileDescriptor fileDescriptor;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (LIZLLL(str) && Build.VERSION.SDK_INT >= 24) {
                Uri uri = Uri.parse(str);
                if (uri != null) {
                    parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                } else {
                    parcelFileDescriptorOpenFileDescriptor = null;
                }
                if (parcelFileDescriptorOpenFileDescriptor == null || (fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()) == null) {
                    return null;
                }
                return new ExifInterface(fileDescriptor);
            }
            return new ExifInterface(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.ut.bit7", "gmedexi3int10", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r1 == null) goto L35;
     */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0042: MOVE (r3 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:50659394), block:B:24:0x0042 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.Bitmap LIZ(android.content.Context r8, android.graphics.BitmapFactory.Options r9, java.lang.String r10) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = LIZLLL(r10)
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "decbit"
            java.lang.String r4 = "c.b.a.l.ef.ut.bit7"
            r3 = 0
            if (r0 == 0) goto L4f
            android.net.Uri r2 = android.net.Uri.parse(r10)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            if (r2 != 0) goto L1b
            goto L26
        L1b:
            android.content.ContentResolver r1 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            java.lang.String r0 = "r"
            android.os.ParcelFileDescriptor r1 = r1.openFileDescriptor(r2, r0)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            goto L27
        L26:
            r1 = r3
        L27:
            if (r1 == 0) goto L2a
            goto L2c
        L2a:
            r0 = r3
            goto L30
        L2c:
            java.io.FileDescriptor r0 = r1.getFileDescriptor()     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L41
        L30:
            android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor(r0, r3, r9)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L41
            if (r1 == 0) goto L58
            goto L4b
        L37:
            r0 = move-exception
            goto L3d
        L39:
            r0 = move-exception
            goto L43
        L3b:
            r0 = move-exception
            r1 = r3
        L3d:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L41
            goto L49
        L41:
            r0 = move-exception
            r3 = r1
        L43:
            if (r3 == 0) goto L48
            r3.close()
        L48:
            throw r0
        L49:
            if (r1 == 0) goto L58
        L4b:
            r1.close()
            return r3
        L4f:
            android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r10, r9)     // Catch: java.lang.Exception -> L54
            return r3
        L54:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L58:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C542890LAu.LIZ(android.content.Context, android.graphics.BitmapFactory$Options, java.lang.String):android.graphics.Bitmap");
    }
}
