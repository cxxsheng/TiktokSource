package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IIE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IIE {
    public static final String LIZ(boolean z) {
        return z ? ProfileManager.VERSION : "0";
    }

    public static final String LIZIZ(boolean z) {
        return z ? "success" : "failed";
    }

    public static final Matcher LIZJ(Pattern pattern, CharSequence input) {
        Intrinsics.checkNotNullParameter(pattern, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            return pattern.matcher(input);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.bas229", "safmat3", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
