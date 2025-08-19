package X;

import android.net.Uri;
import bytedance.io.BdFileSystem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imageformat.ImageFormatChecker;
import java.io.FileInputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z9y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889470z9y {
    public static boolean LIZIZ(String str) {
        if (!Intrinsics.areEqual(LIZ(str), DefaultImageFormats.GIF) && !Intrinsics.areEqual(LIZ(str), DefaultImageFormats.WEBP_ANIMATED)) {
            return false;
        }
        return true;
    }

    public static ImageFormat LIZ(String str) {
        if (C1900090zR6.LJIILL(str)) {
            return ImageFormatChecker.getImageFormat(str);
        }
        try {
            return ImageFormatChecker.getImageFormat(new FileInputStream(BdFileSystem.LJIIIIZZ(C1740710vI2.LIZJ(), Uri.parse(str)).getFileDescriptor()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ut.imi9", "gimfor", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
