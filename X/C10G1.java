package X;

import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.pad_impl.homepage.grid.PadHomepageGridServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10G1, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10G1 implements OnBreakPointChangeListener {
    public BreakPointUpdate a;
    public final /* synthetic */ PadHomepageGridServiceImpl b;
    public final /* synthetic */ FeedItemFragmentVM c;
    public final /* synthetic */ Function1<Integer, Unit> d;

    @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
    public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
        Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
        if (Intrinsics.areEqual(this.a, windowSizeWithPageSize)) {
            return;
        }
        this.a = windowSizeWithPageSize;
        if (this.b.LJII().LJII || Intrinsics.areEqual(this.c.b.getValue(), Boolean.FALSE)) {
            return;
        }
        this.d.invoke(Integer.valueOf(this.b.LJI()));
    }

    public C10G1(FeedItemFragmentVM feedItemFragmentVM, PadHomepageGridServiceImpl padHomepageGridServiceImpl, Function1 function1) {
        this.b = padHomepageGridServiceImpl;
        this.c = feedItemFragmentVM;
        this.d = function1;
    }
}
