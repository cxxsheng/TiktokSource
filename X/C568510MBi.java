package X;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MBi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568510MBi {
    public static int LIZ(String filepath) {
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        if (TextUtils.isEmpty(filepath)) {
            C721270SAw.LIZIZ("ExifUtils", "filepath is null or nil");
            return 0;
        }
        if (!C568520MBj.LIZ(filepath)) {
            String str = String.format("file not exist:[%s]", Arrays.copyOf(new Object[]{filepath}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            C721270SAw.LIZIZ("ExifUtils", str);
            return 0;
        }
        try {
            ExifInterface exifInterface = new ExifInterface(filepath);
            if (exifInterface != null) {
                int attributeInt = exifInterface.getAttributeInt("Orientation", -1);
                if (attributeInt != 3) {
                    if (attributeInt != 6) {
                        if (attributeInt == 8) {
                            return 270;
                        }
                    } else {
                        return 90;
                    }
                } else {
                    return 180;
                }
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.ba.ut.exi5", "gexi3ori2", "java/io/IOException", ProfileManager.VERSION);
            C721270SAw.LIZLLL("ExifUtils", "cannot read exif " + e);
        }
        return 0;
    }
}
