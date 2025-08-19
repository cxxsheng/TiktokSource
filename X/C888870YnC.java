package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YnC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888870YnC {
    public static final int LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() == 0) {
            return 1;
        }
        return 0;
    }

    public static void LIZ(int i) {
        RuntimeException throwable;
        if ((i & 1) != 0) {
            throwable = new RuntimeException("stacktrace");
        } else {
            throwable = null;
        }
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    public static int LIZJ(String colorString) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(colorString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.uti.mis1", "safpacol", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }
}
