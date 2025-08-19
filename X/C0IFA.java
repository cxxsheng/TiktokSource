package X;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_disk_clean_time")
/* renamed from: X.0IFA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IFA {
    public static final float LIZ = SettingsManager.getInstance().getFloatValue("im_disk_clean_time", 7.0f);

    public static boolean LIZ(long j, File file, boolean z) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() - Files.readAttributes(file.toPath(), BasicFileAttributes.class, new LinkOption[0]).lastAccessTime().toMillis();
                if (jCurrentTimeMillis < 0) {
                    return true;
                }
                if (z) {
                    if (jCurrentTimeMillis < j) {
                        return false;
                    }
                    return true;
                }
                float f = 60;
                if (jCurrentTimeMillis <= LIZ * 24 * f * f * 1000) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.imd14", "isexp1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
        return false;
    }
}
