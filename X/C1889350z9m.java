package X;

import android.net.Uri;
import bytedance.io.BdFileSystem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imageformat.ImageFormatChecker;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.FileInputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889350z9m {
    public static boolean LIZ(String str) throws Throwable {
        ImageFormat imageFormat;
        if (FileAdapterUtils.LJIJJLI(str)) {
            try {
                imageFormat = ImageFormatChecker.getImageFormat(new FileInputStream(BdFileSystem.LJIIIIZZ(C2268221DjV.LIZIZ(), Uri.parse(str)).getFileDescriptor()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ut.ImageFormatUtils", "gimfor", "java/lang/Exception", ProfileManager.VERSION);
                imageFormat = null;
            }
        } else {
            imageFormat = ImageFormatChecker.getImageFormat(str);
        }
        if (!Intrinsics.areEqual(imageFormat, DefaultImageFormats.WEBP_SIMPLE) && !Intrinsics.areEqual(imageFormat, DefaultImageFormats.WEBP_LOSSLESS) && !Intrinsics.areEqual(imageFormat, DefaultImageFormats.WEBP_EXTENDED) && !Intrinsics.areEqual(imageFormat, DefaultImageFormats.WEBP_EXTENDED_WITH_ALPHA)) {
            return false;
        }
        return true;
    }
}
