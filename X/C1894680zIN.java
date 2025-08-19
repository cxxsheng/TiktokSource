package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zIN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894680zIN implements Comparator<View> {
    @Override // java.util.Comparator
    public final int compare(View view, View view2) {
        View lhs = view;
        View rhs = view2;
        Intrinsics.checkNotNullParameter(lhs, "lhs");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        ViewGroup.LayoutParams layoutParams = lhs.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView.LayoutParams");
        ViewGroup.LayoutParams layoutParams2 = rhs.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView.LayoutParams");
        layoutParams.getClass();
        layoutParams2.getClass();
        return 0;
    }
}
