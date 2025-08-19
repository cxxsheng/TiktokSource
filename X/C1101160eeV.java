package X;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eeV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1101160eeV {
    public static final C1101160eeV LIZ = new C1101160eeV();

    public static boolean LIZIZ(Bitmap.CompressFormat compressFormat, Bitmap bitmap, File file) throws Throwable {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
        Throwable th = null;
        try {
            Intrinsics.checkNotNull(compressFormat);
            bitmap.compress(compressFormat, 100, bufferedOutputStream);
            bufferedOutputStream.flush();
            CloseableKt.closeFinally(bufferedOutputStream, null);
            return true;
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.mv.cut1.cut4", "saimbit", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th2;
                } catch (Throwable th3) {
                    th = th3;
                    th = th2;
                    CloseableKt.closeFinally(bufferedOutputStream, th);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public static String LIZ(String sourcePath, String prefix, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (z) {
            str = ".mp4";
        } else {
            str = ".png";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1097480eYZ.LIZ);
        sb.append(File.separator);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(prefix);
        sb2.append(C0HJ8.LIZIZ(sourcePath));
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(str);
        return StringBuilderCache.release(sb3);
    }
}
