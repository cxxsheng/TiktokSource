package X;

import Y.AConsumerS116S0100000_29;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.StickerCategoryPagerView;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826690xWi extends FragmentStatePagerAdapter {
    public final C0RSW a;
    public final C1825260xUP b;
    public final Map<Integer, InterfaceC1826730xWm<Fragment>> c;
    public final List<EffectCategoryModel> d;
    public final InterfaceC1825350xUY<?, Fragment> e;
    public final RecyclerView.RecycledViewPool f;
    public final Map<Integer, Disposable> g;
    public final /* synthetic */ StickerCategoryPagerView h;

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
        InterfaceC1826730xWm<Fragment> interfaceC1826730xWmLIZIZ = this.e.get(this.d.get(i).getKey()).LIZIZ(i, this.a, this.b, this.f);
        StickerCategoryPagerView stickerCategoryPagerView = this.h;
        this.c.put(Integer.valueOf(i), interfaceC1826730xWmLIZIZ);
        Disposable disposableSubscribe = interfaceC1826730xWmLIZIZ.LLLLZI().subscribe(new AConsumerS116S0100000_29(stickerCategoryPagerView, 114), C567970M9g.LIZ);
        this.g.put(Integer.valueOf(i), disposableSubscribe);
        interfaceC1826730xWmLIZIZ.asView();
        return (Fragment) interfaceC1826730xWmLIZIZ;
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
    public C1826690xWi(StickerCategoryPagerView stickerCategoryPagerView, FragmentManager fm, C0RSW requiredDependency, C1825260xUP optionalDependency, Map<Integer, InterfaceC1826730xWm<Fragment>> currentPages, List<EffectCategoryModel> categoryList, InterfaceC1825350xUY<?, Fragment> categoryProvider) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(currentPages, "currentPages");
        Intrinsics.checkNotNullParameter(categoryList, "categoryList");
        Intrinsics.checkNotNullParameter(categoryProvider, "categoryProvider");
        this.h = stickerCategoryPagerView;
        this.a = requiredDependency;
        this.b = optionalDependency;
        this.c = currentPages;
        this.d = categoryList;
        this.e = categoryProvider;
        this.f = new RecyclerView.RecycledViewPool();
        this.g = new LinkedHashMap();
    }
}
