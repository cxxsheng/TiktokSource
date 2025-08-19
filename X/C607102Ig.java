package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C607102Ig {
    public static final void LIZ(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        file.createNewFile();
    }

    public static final Long LIZIZ(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf = null;
        if (z) {
            return null;
        }
        try {
            lValueOf = Long.valueOf(Long.parseLong(str));
            return lValueOf;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ve.liv219.MotionPhotoUtilsKt", "saftlon", "java/lang/Throwable", ProfileManager.VERSION);
            return lValueOf;
        }
    }
}
