package X;

import android.view.View;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.opt.clarity.ClarityGear;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mal, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575400Mal {
    public static final /* synthetic */ int LIZ = 0;

    public static ClarityGear LIZIZ(ClarityGear preferSize, InterfaceC558570Loi urlChecker, String source) {
        Intrinsics.checkNotNullParameter(preferSize, "preferSize");
        Intrinsics.checkNotNullParameter(urlChecker, "urlChecker");
        Intrinsics.checkNotNullParameter(source, "source");
        ClarityGear clarityGear = ClarityGear.LONG;
        if (clarityGear == preferSize && C558560Loh.LIZ()) {
            return clarityGear;
        }
        return ClarityGear.MEDIUM;
    }

    public static ClarityGear LIZ(View view, ClarityGear preferSize, InterfaceC558570Loi urlChecker, String source) {
        Intrinsics.checkNotNullParameter(preferSize, "preferSize");
        Intrinsics.checkNotNullParameter(urlChecker, "urlChecker");
        Intrinsics.checkNotNullParameter(source, "source");
        MediaViewSizeHelper.LIZ.getClass();
        Pair pairLIZ = MediaViewSizeHelper.LIZ(view);
        if (pairLIZ != null) {
            ((Number) pairLIZ.getFirst()).intValue();
            ((Number) pairLIZ.getSecond()).intValue();
        }
        return LIZIZ(preferSize, urlChecker, source);
    }
}
