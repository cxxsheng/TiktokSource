package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniluna.util.TimePattern;
import java.text.ParseException;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777880wFz {
    public static final long LIZ(String str) throws ParseException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            Date date = TimePattern.Day.INSTANCE.parse(str);
            if (date != null) {
                return date.getTime();
            }
            return 0L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.uti.DateUtilKt", "toTimeMillis", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }
}
