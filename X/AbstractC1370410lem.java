package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1370410lem<DATA> extends PagerAdapter implements InterfaceC1360770lPE<C568500MBh<DATA>> {
    public final Function2<Integer, DATA, InterfaceC1370420len<DATA>> a;
    public final List<C568500MBh<DATA>> b;
    public final HashMap<Integer, InterfaceC1370420len<DATA>> c;

    @Override // X.InterfaceC1360770lPE
    public final PagerAdapter LIZIZ() {
        return this;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.b).size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1370410lem(Function2<? super Integer, ? super DATA, ? extends InterfaceC1370420len<DATA>> pageViewProvider) {
        Intrinsics.checkNotNullParameter(pageViewProvider, "pageViewProvider");
        this.a = pageViewProvider;
        this.b = new ArrayList();
        this.c = new HashMap<>();
    }

    @Override // X.InterfaceC1360770lPE
    public final void LJI(List<C568500MBh<DATA>> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.b).clear();
        ((ArrayList) this.b).addAll(list);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object item) {
        InterfaceC1370420len interfaceC1370420len;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        if ((item instanceof InterfaceC1370420len) && (interfaceC1370420len = (InterfaceC1370420len) item) != null && interfaceC1370420len.getContentView() == view) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        InterfaceC1370420len<DATA> interfaceC1370420lenInvoke = this.a.invoke(Integer.valueOf(i), ((C568500MBh) ((ArrayList) this.b).get(i)).LIZ);
        container.addView(interfaceC1370420lenInvoke.getContentView());
        return interfaceC1370420lenInvoke;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object item) {
        InterfaceC1370420len interfaceC1370420len;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        if ((item instanceof InterfaceC1370420len) && (interfaceC1370420len = (InterfaceC1370420len) item) != null) {
            this.c.remove(Integer.valueOf(i));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, interfaceC1370420len.getContentView());
            interfaceC1370420len.destroy();
        }
    }
}
