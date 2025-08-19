package X;

import Y.AConsumerS116S0100000_29;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Optional;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericEffectCategoryViewProvider;
import com.ss.android.ugc.aweme.sticker.generic.view.page.GenericEffectCategoryPagerView;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xWh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826680xWh extends FragmentStatePagerAdapter {
    public final GenericEffectDependency$Required a;
    public final GenericEffectDependency$Optional b;
    public final Map<Integer, InterfaceC1826720xWl<Fragment>> c;
    public final List<GenericEffectCategoryModel> d;
    public final IGenericEffectCategoryViewProvider<?, Fragment> e;
    public final RecyclerView.RecycledViewPool f;
    public final Map<Integer, Disposable> g;
    public final /* synthetic */ GenericEffectCategoryPagerView h;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object objectObj) {
        Intrinsics.checkNotNullParameter(objectObj, "objectObj");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.d.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public final Fragment getItem(int i) {
        InterfaceC1826720xWl<Fragment> interfaceC1826720xWlLIZIZ = this.e.get(this.d.get(i).getName()).LIZIZ(i, this.a, this.b, this.f);
        GenericEffectCategoryPagerView genericEffectCategoryPagerView = this.h;
        this.c.put(Integer.valueOf(i), interfaceC1826720xWlLIZIZ);
        Disposable disposableSubscribe = interfaceC1826720xWlLIZIZ.LLLLZI().subscribe(new AConsumerS116S0100000_29(genericEffectCategoryPagerView, 113), C567970M9g.LIZ);
        this.g.put(Integer.valueOf(i), disposableSubscribe);
        interfaceC1826720xWlLIZIZ.asView();
        return (Fragment) interfaceC1826720xWlLIZIZ;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        super.destroyItem(container, i, obj);
        Disposable disposableRemove = this.g.remove(Integer.valueOf(i));
        if (disposableRemove != null && !disposableRemove.isDisposed()) {
            disposableRemove.dispose();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1826680xWh(GenericEffectCategoryPagerView genericEffectCategoryPagerView, FragmentManager fm, GenericEffectDependency$Required requiredDependency, GenericEffectDependency$Optional optionalDependency, Map<Integer, InterfaceC1826720xWl<Fragment>> currentPages, List<GenericEffectCategoryModel> categoryList, IGenericEffectCategoryViewProvider<?, Fragment> categoryProvider) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(currentPages, "currentPages");
        Intrinsics.checkNotNullParameter(categoryList, "categoryList");
        Intrinsics.checkNotNullParameter(categoryProvider, "categoryProvider");
        this.h = genericEffectCategoryPagerView;
        this.a = requiredDependency;
        this.b = optionalDependency;
        this.c = currentPages;
        this.d = categoryList;
        this.e = categoryProvider;
        this.f = new RecyclerView.RecycledViewPool();
        this.g = new LinkedHashMap();
    }
}
