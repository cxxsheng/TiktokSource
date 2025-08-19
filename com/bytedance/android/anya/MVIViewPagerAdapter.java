package com.bytedance.android.anya;

import X.AbstractC21111417cj;
import X.C21111517ck;
import X.InterfaceC21112017cp;
import X.InterfaceC289520BGh;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.DelegatingMVIBindingImpl;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS90S0201000_43;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes39.dex */
public class MVIViewPagerAdapter<STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> extends PagerAdapter {
    public List<? extends STATE> a = CollectionsKt__CollectionsKt.emptyList();
    public final Map<STATE, DelegatingMVIBindingImpl<STATE, ACTION, AbstractC21111417cj<STATE, ACTION>>> b = new LinkedHashMap();
    public final BaseMVIView<?, ?> c;
    public final Function3<ViewGroup, Integer, Integer, AbstractC21111417cj<STATE, ACTION>> d;

    public int getItemViewType(int i) {
        return 0;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        C21111517ck c21111517ck = (C21111517ck) obj;
        Integer numValueOf = Integer.valueOf(CollectionsKt___CollectionsKt.indexOf(this.a, c21111517ck.LJ));
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return -2;
        }
        int iIntValue = numValueOf.intValue();
        if (getItemViewType(iIntValue) != c21111517ck.LJI) {
            return -2;
        }
        return iIntValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MVIViewPagerAdapter(BaseMVIView<?, ?> baseMVIView, Function3<? super ViewGroup, ? super Integer, ? super Integer, ? extends AbstractC21111417cj<STATE, ACTION>> function3) {
        this.c = baseMVIView;
        this.d = function3;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        VIEW view2 = ((DelegatingMVIBindingImpl) obj).LIZLLL;
        if (view2 != 0) {
            if (((AbstractC21111417cj) view2).LJIIJ == view) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.BaseMVIPagerItem<*, *>");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        STATE state = this.a.get(i);
        InterfaceC21112017cp<?, ACTION> interfaceC21112017cp = this.c.LIZIZ;
        if (interfaceC21112017cp != null) {
            AbstractC21111417cj<STATE, ACTION> abstractC21111417cjInvoke = this.d.invoke(viewGroup, Integer.valueOf(i), Integer.valueOf(getItemViewType(i)));
            C21111517ck c21111517ck = new C21111517ck(interfaceC21112017cp, abstractC21111417cjInvoke, state, getItemViewType(i), new ALambdaS90S0201000_43(state, i, viewGroup, 0));
            this.b.put(state, c21111517ck);
            c21111517ck.LJFF();
            abstractC21111417cjInvoke.LJIILLIIL(true);
            return c21111517ck;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.internal.MVIBindingExt<*, ACTION>");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        DelegatingMVIBindingImpl delegatingMVIBindingImpl = (DelegatingMVIBindingImpl) obj;
        STATE state = delegatingMVIBindingImpl.LJ;
        delegatingMVIBindingImpl.unbind();
        Map<STATE, DelegatingMVIBindingImpl<STATE, ACTION, AbstractC21111417cj<STATE, ACTION>>> map = this.b;
        if (map != null) {
            TypeIntrinsics.asMutableMap(map).remove(state);
            VIEW view = delegatingMVIBindingImpl.LIZLLL;
            if (view != 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, ((AbstractC21111417cj) view).LJIIJ);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.BaseMVIPagerItem<*, *>");
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
    }
}
