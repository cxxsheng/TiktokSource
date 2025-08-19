package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0285, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0285 {
    public static final Matcher LIZ(Pattern pattern, CharSequence input) {
        Intrinsics.checkNotNullParameter(pattern, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            return pattern.matcher(input);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.tea.lau3.sch38", "mat3saf2", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
            return null;
        }
    }
}
