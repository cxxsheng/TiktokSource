package X;

import android.app.Activity;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qVc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1556930qVc {
    public static FrameLayout LIZ(Activity activity) {
        ViewStub viewStub = (ViewStub) activity.findViewById(R.id.zm);
        if (viewStub != null) {
            if (viewStub.getLayoutResource() == 0) {
                CrashlyticsWrapper.log("AdConvertFeedbackWebPage ViewStub layoutResId is Illegal");
            }
            if (viewStub.getLayoutResource() != 0) {
                View viewInflate = viewStub.inflate();
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
                return (FrameLayout) viewInflate;
            }
        }
        return (FrameLayout) activity.findViewById(R.id.e);
    }
}
