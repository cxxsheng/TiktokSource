package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.collection.RenamedArrayMap;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723450SJg extends PagerAdapter {
    public final AppCompatActivity a;
    public final List<EffectCategoryResponse> b;
    public final Function1<String, Unit> c;
    public final C0SJ6 d;
    public final RenamedArrayMap<Integer, View> e;
    public C723390SJa f;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.b.size() + 1;
    }

    public final C723390SJa LJJ() {
        if (!this.e.isEmpty()) {
            return (C723390SJa) this.e.get(0);
        }
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(container, "container");
        View view = this.e.get(Integer.valueOf(i));
        if (view != null) {
            ViewParent parent = view.getParent();
            if (!Intrinsics.areEqual(parent, container)) {
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
                container.addView(view);
            }
            return view;
        }
        if (i == 0) {
            C723390SJa c723390SJa = new C723390SJa(this.a, i, null, true, this.c, this.d);
            container.addView(c723390SJa);
            this.e.put(Integer.valueOf(i), c723390SJa);
            return c723390SJa;
        }
        C723390SJa c723390SJa2 = new C723390SJa(this.a, i, this.b.get(i - 1), false, this.c, this.d);
        container.addView(c723390SJa2);
        this.e.put(Integer.valueOf(i), c723390SJa2);
        return c723390SJa2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        View view;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if ((object instanceof View) && (view = (View) object) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object object) {
        C723390SJa c723390SJa;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        super.setPrimaryItem(container, i, object);
        if ((object instanceof C723390SJa) && (c723390SJa = (C723390SJa) object) != null) {
            this.f = c723390SJa;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C723450SJg(AppCompatActivity context, List<? extends EffectCategoryResponse> categoryEffectList, Function1<? super String, Unit> function1, C0SJ6 uiActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(categoryEffectList, "categoryEffectList");
        Intrinsics.checkNotNullParameter(uiActions, "uiActions");
        this.a = context;
        this.b = categoryEffectList;
        this.c = function1;
        this.d = uiActions;
        this.e = new RenamedArrayMap<>();
    }
}
