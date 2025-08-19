package X;

import android.util.Range;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WaN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829960WaN {
    public static /* synthetic */ void LIZIZ(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
    }

    public static void LIZJ(CardContextState contextState, Range range) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(range, "range");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static View LIZ(OIDisplayListener oIDisplayListener) {
        Intrinsics.checkNotNull(oIDisplayListener, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
        View itemView = ((RecyclerView.ViewHolder) oIDisplayListener).itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }
}
