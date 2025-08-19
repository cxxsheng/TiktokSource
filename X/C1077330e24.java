package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.dsp.playpage.widget.custom.ViewTooltip;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e24, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077330e24 {
    public static ViewTooltip LIZ(LottieAnimationView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Context baseContext = context;
        while (true) {
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
            if (baseContext instanceof Activity) {
                context = baseContext;
                break;
            }
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        }
        return new ViewTooltip(context, view);
    }
}
