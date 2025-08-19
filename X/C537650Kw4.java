package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission.storage.manager.TimonMediaManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Kw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537650Kw4 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, C538250Kx2 c538250Kx2, Uri uri) throws Throwable {
        Bitmap.CompressFormat compressFormat;
        if (c538250Kx2.LIZJ == null) {
            return false;
        }
        OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri);
        if (outputStreamOpenOutputStream != null) {
            Throwable th = null;
            try {
                Bitmap bitmap = c538250Kx2.LIZJ;
                if (bitmap != null) {
                    String str = C538150Kws.LIZ;
                    String str2 = c538250Kx2.LIZIZ;
                    if (str2 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (StringsKt__StringsJVMKt.endsWith$default(str2, ".png", false, 2, null)) {
                        compressFormat = Bitmap.CompressFormat.PNG;
                    } else if (!StringsKt__StringsJVMKt.endsWith$default(str2, ".jpg", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(str2, ".jpeg", false, 2, null)) {
                        if (StringsKt__StringsJVMKt.endsWith$default(str2, ".webp", false, 2, null)) {
                            if (Build.VERSION.SDK_INT >= 30) {
                                compressFormat = Bitmap.CompressFormat.WEBP_LOSSLESS;
                            } else {
                                compressFormat = Bitmap.CompressFormat.WEBP;
                            }
                        } else {
                            compressFormat = Bitmap.CompressFormat.PNG;
                        }
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 100, outputStreamOpenOutputStream);
                }
                outputStreamOpenOutputStream.close();
                CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                return true;
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.tim.per.sto1.co.MediaSaveImpl", "saveOneImageByBitmap", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(outputStreamOpenOutputStream, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } else {
            return true;
        }
    }

    public static boolean LIZIZ(Context context, C538250Kx2 c538250Kx2, Uri uri) throws FileNotFoundException {
        FileInputStream fileInputStream;
        File file = c538250Kx2.LIZLLL;
        if (file == null || !file.exists()) {
            return false;
        }
        OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri);
        if (outputStreamOpenOutputStream != null) {
            Throwable th = null;
            try {
                File file2 = c538250Kx2.LIZLLL;
                if (file2 != null) {
                    fileInputStream = new FileInputStream(file2);
                } else {
                    fileInputStream = null;
                }
                String str = C538150Kws.LIZ;
                if (fileInputStream != null) {
                    try {
                        byte[] bArr = new byte[8192];
                        new Ref.IntRef();
                        while (true) {
                            int i = fileInputStream.read(bArr);
                            if (i <= 0) {
                                break;
                            }
                            outputStreamOpenOutputStream.write(bArr, 0, i);
                        }
                        fileInputStream.close();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.tim.per.sto1.uti.TimonMediaUtils", "copfi", "java/lang/Exception", ProfileManager.VERSION);
                        TimonMediaManager.LIZLLL.invoke(e, "TimonMedia copyFile 执行失败", MapsKt__MapsKt.emptyMap());
                    }
                }
                CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
            } finally {
            }
        }
        return true;
    }
}
