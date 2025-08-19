package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.creativex.mediaimport.view.internal.pager.ConcatenateAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370440lep<DATA> extends C0B8E<InterfaceC1360780lPF<DATA>> implements ConcatenateAdapter {
    public static final Object e = new Object();
    public final List<Pair<C568500MBh<C0M99>, Function1<Boolean, Unit>>> c;
    public final Function2<C0M99, Function1<? super Boolean, Unit>, InterfaceC1360780lPF<DATA>> d;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object item) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.c.size();
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.pager.ConcatenateAdapter
    public final boolean LIZ(Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item instanceof InterfaceC1360780lPF;
    }

    public final String makeTag(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Lazy Attached ");
        sb.append(i);
        sb.append(" to ViewPager");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1370440lep(List<? extends Pair<C568500MBh<C0M99>, ? extends Function1<? super Boolean, Unit>>> localMediaList, Function2<? super C0M99, ? super Function1<? super Boolean, Unit>, ? extends InterfaceC1360780lPF<DATA>> pageViewProvider) {
        Intrinsics.checkNotNullParameter(localMediaList, "localMediaList");
        Intrinsics.checkNotNullParameter(pageViewProvider, "pageViewProvider");
        this.c = localMediaList;
        this.d = pageViewProvider;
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

    @Override // X.C0B8E
    public final Object addLazyItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        View viewFindViewWithTag = container.findViewWithTag(makeTag(i));
        Object tag = null;
        if (viewFindViewWithTag != null) {
            tag = viewFindViewWithTag.getTag(R.id.qos);
        }
        if (!(tag instanceof InterfaceC1360780lPF) || tag == null) {
            InterfaceC1370450leq interfaceC1370450leq = (InterfaceC1370450leq) this.a.get(i);
            View viewLIZ = interfaceC1370450leq.LIZ();
            viewLIZ.setTag(makeTag(i));
            viewLIZ.setTag(R.id.qos, interfaceC1370450leq);
            container.addView(viewLIZ);
            this.a.remove(i);
            return interfaceC1370450leq;
        }
        return tag;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (container.findViewWithTag(makeTag(i)) == null) {
            Pair<C568500MBh<C0M99>, Function1<Boolean, Unit>> pair = this.c.get(i);
            C568500MBh<C0M99> first = pair.getFirst();
            InterfaceC1360780lPF<DATA> interfaceC1360780lPFInvoke = this.d.invoke(first.LIZ, pair.getSecond());
            this.a.put(i, interfaceC1360780lPFInvoke);
            return interfaceC1360780lPFInvoke;
        }
        return e;
    }
}
