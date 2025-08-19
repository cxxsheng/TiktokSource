package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.view.internal.pager.ConcatenateAdapter;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0leo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370430leo<DATA> extends PagerAdapter implements ConcatenateAdapter {
    public final List<Pair<C568500MBh<C0M99>, Function1<Boolean, Unit>>> a;
    public final Function2<C0M99, Function1<? super Boolean, Unit>, InterfaceC1360780lPF<DATA>> b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.pager.ConcatenateAdapter
    public final boolean LIZ(Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item instanceof InterfaceC1360780lPF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1370430leo(List<? extends Pair<C568500MBh<C0M99>, ? extends Function1<? super Boolean, Unit>>> localMediaList, Function2<? super C0M99, ? super Function1<? super Boolean, Unit>, ? extends InterfaceC1360780lPF<DATA>> pageViewProvider) {
        Intrinsics.checkNotNullParameter(localMediaList, "localMediaList");
        Intrinsics.checkNotNullParameter(pageViewProvider, "pageViewProvider");
        this.a = localMediaList;
        this.b = pageViewProvider;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object item) {
        InterfaceC1370450leq interfaceC1370450leq;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        if ((item instanceof InterfaceC1360780lPF) && (interfaceC1370450leq = (InterfaceC1370450leq) item) != null && interfaceC1370450leq.LIZ() == view) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Pair<C568500MBh<C0M99>, Function1<Boolean, Unit>> pair = this.a.get(i);
        C568500MBh<C0M99> first = pair.getFirst();
        InterfaceC1360780lPF<DATA> interfaceC1360780lPFInvoke = this.b.invoke(first.LIZ, pair.getSecond());
        container.addView(interfaceC1360780lPFInvoke.LIZ());
        return interfaceC1360780lPFInvoke;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object item) {
        InterfaceC1370450leq interfaceC1370450leq;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        if ((item instanceof InterfaceC1360780lPF) && (interfaceC1370450leq = (InterfaceC1370450leq) item) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, interfaceC1370450leq.LIZ());
            interfaceC1370450leq.destroy();
        }
    }
}
