package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CQP, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CQP {
    public static void LIZ(FixedRatioFrameLayout view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
    }

    public static void LIZIZ(String key, C2234371CQm value, FixedRatioFrameLayout view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        String strLJFF = C2234381CQn.LJFF(key);
        if (Intrinsics.areEqual(strLJFF, "frMode")) {
            String str = value.LIZ;
            str.toString();
            view.setMode(!Intrinsics.areEqual(str, "fixed_height") ? 1 : 0);
        } else if (Intrinsics.areEqual(strLJFF, "whRatio")) {
            String value2 = value.LIZ;
            Intrinsics.checkNotNullExpressionValue(value2, "value");
            view.setWhRatio(Float.parseFloat(value2));
        } else {
            Context context = view.getContext();
            String simpleName = C1CQP.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            C2234381CQn.LJI(context, simpleName, key);
            throw null;
        }
    }
}
