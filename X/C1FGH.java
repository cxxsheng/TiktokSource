package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.collection.RenamedArrayMap;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FGH, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FGH extends PagerAdapter {
    public final AppCompatActivity a;
    public final IEditDataDelegate b;
    public final List<EffectCategoryResponse> c;
    public final Function2<String, String, Boolean> d;
    public final Function1<String, Unit> e;
    public final Function1<String, Unit> f;
    public final Function0<Unit> g;
    public final Function0<String> h;
    public final Function1<Boolean, Unit> i;
    public final String j;
    public final C1ATG k;
    public final C1FGD l;

    /* renamed from: m, reason: collision with root package name */
    public final RenamedArrayMap<Integer, View> f4870m;
    public C1FGF n;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.c.size() + 1;
    }

    public final C1FGF LJJI() {
        if (!this.f4870m.isEmpty()) {
            return (C1FGF) this.f4870m.get(0);
        }
        return null;
    }

    public final C1FGF LJJ(int i) {
        if (this.f4870m.size() > i) {
            return (C1FGF) this.f4870m.get(Integer.valueOf(i));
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
        View view = this.f4870m.get(Integer.valueOf(i));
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
            C1FGF c1fgf = new C1FGF(this.a, this.b, i, null, this.d, true, this.e, this.f, this.g, this.h, this.i, null, this.k, this.l);
            container.addView(c1fgf);
            this.f4870m.put(Integer.valueOf(i), c1fgf);
            return c1fgf;
        }
        C1FGF c1fgf2 = new C1FGF(this.a, this.b, i, this.c.get(i - 1), this.d, false, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
        container.addView(c1fgf2);
        this.f4870m.put(Integer.valueOf(i), c1fgf2);
        return c1fgf2;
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
        C1FGF c1fgf;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        super.setPrimaryItem(container, i, object);
        if ((object instanceof C1FGF) && (c1fgf = (C1FGF) object) != null) {
            this.n = c1fgf;
        }
    }

    public C1FGH(AppCompatActivity context, IEditDataDelegate editData, List categoryEffectList, Function2 function2, Function1 function1, Function1 function12, Function0 function0, Function0 function02, Function1 function13, String str, C1ATG viewModelProvider, C1FGR advMobDataGetter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editData, "editData");
        Intrinsics.checkNotNullParameter(categoryEffectList, "categoryEffectList");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(advMobDataGetter, "advMobDataGetter");
        this.a = context;
        this.b = editData;
        this.c = categoryEffectList;
        this.d = function2;
        this.e = function1;
        this.f = function12;
        this.g = function0;
        this.h = function02;
        this.i = function13;
        this.j = str;
        this.k = viewModelProvider;
        this.l = advMobDataGetter;
        this.f4870m = new RenamedArrayMap<>();
    }
}
