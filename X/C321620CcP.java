package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CcP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321620CcP extends PagerAdapter {
    public final InterfaceC321630CcQ a;
    public List<? extends AbstractC321330Cbw> b;
    public final Map<View, AbstractC321330Cbw> c;
    public int d;
    public AbstractC321330Cbw e;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.b.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) this.b, ((LinkedHashMap) this.c).get(object));
        if (iIndexOf == -1) {
            return -2;
        }
        return iIndexOf;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object specific) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(specific, "specific");
        return Intrinsics.areEqual(view, specific);
    }

    public C321620CcP(InterfaceC321630CcQ viewPagerCallback, List<? extends AbstractC321330Cbw> holders) {
        Intrinsics.checkNotNullParameter(viewPagerCallback, "viewPagerCallback");
        Intrinsics.checkNotNullParameter(holders, "holders");
        this.a = viewPagerCallback;
        this.b = holders;
        this.c = new LinkedHashMap();
        this.d = -1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        AbstractC321330Cbw abstractC321330Cbw = this.b.get(i);
        View viewLIZJ = abstractC321330Cbw.LIZJ();
        container.addView(viewLIZJ);
        this.c.put(viewLIZJ, abstractC321330Cbw);
        abstractC321330Cbw.LJ();
        return viewLIZJ;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        C0CUR c0cur;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        View view = (View) object;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
        Object obj = ((LinkedHashMap) this.c).get(view);
        if ((obj instanceof C0CUR) && (c0cur = (C0CUR) obj) != null) {
            c0cur.LJII();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object object) {
        boolean z;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        super.setPrimaryItem(container, i, object);
        AbstractC321330Cbw abstractC321330Cbw = (AbstractC321330Cbw) ((LinkedHashMap) this.c).get(object);
        int i2 = this.d;
        AbstractC321330Cbw abstractC321330Cbw2 = this.e;
        this.d = i;
        this.e = abstractC321330Cbw;
        if (i2 != i && abstractC321330Cbw != null) {
            InterfaceC321630CcQ interfaceC321630CcQ = this.a;
            if (i2 == -1) {
                z = true;
            } else {
                z = false;
            }
            interfaceC321630CcQ.LIZLLL(i, z, abstractC321330Cbw.LJII());
        }
        if (i2 != i && abstractC321330Cbw2 != null) {
            this.a.LJ(abstractC321330Cbw2.LJII());
        }
    }
}
