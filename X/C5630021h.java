package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.021h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5630021h {
    public static final String LIZ(String str) {
        boolean z;
        if (str != null) {
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                try {
                    Integer numValueOf = null;
                    for (int length = str.length() - 1; -1 < length && str.charAt(length) == ' '; length--) {
                        numValueOf = Integer.valueOf(length);
                    }
                    if (numValueOf != null) {
                        String strSubstring = str.substring(0, numValueOf.intValue());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        return strSubstring;
                    }
                    return str;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set1.rem25", "rempublasspa6", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return str;
    }
}
