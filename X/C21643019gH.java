package X;

import android.widget.TextView;
import com.ss.android.ugc.aweme.im.abtest.IMFeedGuideBigFontV2Exp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19gH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21643019gH {
    public static final void LIZLLL(TextView textView) {
        if (!IMFeedGuideBigFontV2Exp.LIZ()) {
            return;
        }
        textView.setTextSize(1, Math.round(13 * C21620319cc.LIZIZ.LJFF().getValue()));
    }

    public static final void LIZ(IMLog iMLog, String text) {
        Intrinsics.checkNotNullParameter(iMLog, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    public static final void LIZIZ(IMLog iMLog, String text) {
        Intrinsics.checkNotNullParameter(iMLog, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    public static final void LIZJ(IMLog iMLog, String text) {
        Intrinsics.checkNotNullParameter(iMLog, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
    }
}
