package X;

import com.ss.android.ugc.aweme.log.ReportType;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dNa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052230dNa {
    @JvmStatic
    public static final void LIZ(String str) {
        C1064340dh7.LIZIZ.LIZIZ("commentlog_publish", new C1052580dO9(str, null), ReportType.ERROR);
    }

    @JvmStatic
    public static final void LIZIZ(C1052580dO9 c1052580dO9) {
        C1064340dh7.LIZIZ.LIZIZ("commentlog_publish", c1052580dO9, ReportType.NORMAL);
    }

    @JvmStatic
    public static final void LIZJ(String str) {
        C1064340dh7.LIZIZ.LIZIZ("commentlog_publish", new C1052580dO9(str, null), ReportType.NORMAL);
    }
}
