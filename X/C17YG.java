package X;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.live.profit.scoreboard.RegionId;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.17YG, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17YG {
    public static final String LIZ(Pair<? extends RegionId, C1478970oTs> pair) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(pair.getFirst().getId());
        sb.append('-');
        sb.append(C1479300oUP.LIZ(pair.getSecond().LIZIZ().floatValue(), 3));
        sb.append('-');
        sb.append(C1479300oUP.LIZ(pair.getSecond().LIZJ().floatValue(), 3));
        return StringBuilderCache.release(sb);
    }

    public static final void LIZIZ(Rect rect, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(rect, "rect");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(view.getTranslationX());
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(view.getTranslationY());
        rect.set(view.getLeft() + iRoundToInt, view.getTop() + iRoundToInt2, view.getRight() + iRoundToInt, view.getBottom() + iRoundToInt2);
    }
}
