package X;

import android.view.View;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08uH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2307808uH {
    public static final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.performHapticFeedback(0, 1);
    }

    public static final void LIZ(Query query, int i) {
        Intrinsics.checkNotNullParameter(query, "<this>");
        query.expandTouchSize(i, i, i, i);
    }
}
