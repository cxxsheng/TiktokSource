package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.highperformanceview.layout.MeasureOnceFrameLayout;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332290kfI extends RecyclerView.ViewHolder {
    public final Context a;
    public final MusicDetailFragmentData b;
    public final FrameLayout c;
    public final int d;
    public boolean e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final View i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3221m;
    public final List<View> n;
    public boolean o;

    public final void h2(View view) {
        int i = 8;
        boolean z = true;
        if (!this.e) {
            for (View view2 : this.n) {
                view2.setVisibility(8);
                this.c.addView(view2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, new RecyclerView.LayoutParams(-1, -2));
            ((DmtLoadingLayout) this.l.getValue()).setStartAnimationAfterAttach(true);
            this.e = true;
        }
        for (View view3 : this.n) {
            if (Intrinsics.areEqual(view3, view)) {
                view3.setVisibility(0);
                z = false;
            } else {
                view3.setVisibility(8);
            }
        }
        FrameLayout frameLayout = this.c;
        if (!z) {
            i = 0;
        }
        frameLayout.setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1332290kfI(Context context, MusicDetailFragmentData pageData) {
        super(new MeasureOnceFrameLayout(context, null));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        this.a = context;
        this.b = pageData;
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.c = (FrameLayout) view;
        this.d = context.getResources().getDimensionPixelSize(R.dimen.default_list_loadmore_height);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 364));
        this.f = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 366));
        this.g = lazy2;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 365));
        Object value = lazy2.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        View view2 = (View) value;
        this.i = view2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 467));
        this.j = lazy3;
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 466));
        this.k = lazy4;
        Lazy lazy5 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 468));
        this.l = lazy5;
        Lazy lazy6 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 469));
        this.f3221m = lazy6;
        this.n = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{lazy.getValue(), lazy3.getValue(), lazy4.getValue(), lazy5.getValue(), view2, lazy6.getValue()});
    }
}
