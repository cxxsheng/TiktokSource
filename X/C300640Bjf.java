package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bjf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300640Bjf {
    public static final View LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        FragmentActivity fragmentActivityLIZ = LIZ(context);
        if (fragmentActivityLIZ != null) {
            return fragmentActivityLIZ.findViewById(R.id.vv5);
        }
        return null;
    }

    public static final FragmentActivity LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            return LIZ(baseContext);
        }
        return null;
    }
}
