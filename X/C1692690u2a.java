package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692690u2a {
    public static final IInterceptVideoPlay LIZ;

    static {
        IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
        Intrinsics.checkNotNullExpressionValue(iInterceptVideoPlayLIZJ, "getService(...)");
        LIZ = iInterceptVideoPlayLIZJ;
    }

    public static void LIZ(FragmentActivity fragmentActivity, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IInterceptVideoPlay iInterceptVideoPlay = LIZ;
        if (iInterceptVideoPlay.LIZ(fragmentActivity, str)) {
            iInterceptVideoPlay.LIZIZ(false, enterFrom, "PreviewVideoBlockStyleUtils", fragmentActivity, true, true, str);
        }
    }
}
