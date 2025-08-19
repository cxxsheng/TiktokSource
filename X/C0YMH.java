package X;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YMH, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YMH {
    public final ViewGroup LIZ;
    public final RecommendListener LIZIZ;
    public final Integer LIZJ;
    public final Lazy LIZLLL;
    public final List<C0YK6> LJ;

    public final FrameLayout LIZ() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public C0YMH(ViewGroup container, CommodityContentRecommendListener listener, Integer num) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = container;
        this.LIZIZ = listener;
        this.LIZJ = num;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 271));
        this.LJ = new ArrayList();
    }
}
