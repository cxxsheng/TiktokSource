package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Lb9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550160Lb9 {
    public static final String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    public static final Long LIZIZ(String str) {
        Long lValueOf = null;
        if (str != null) {
            try {
                lValueOf = Long.valueOf(Long.parseLong(str));
                return lValueOf;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.uti.StringUtilKt", "tlonornu", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return lValueOf;
    }
}
