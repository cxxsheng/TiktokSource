package X;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tag.controller.TagStickerController;
import com.ss.android.ugc.aweme.tag.widget.panel.TagStickerPanel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G4E, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G4E extends PagerAdapter implements ViewPager.OnPageChangeListener {
    public final /* synthetic */ TagStickerPanel a;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.a.getConfigHelper().LIZ).size();
    }

    public C1G4E(TagStickerPanel tagStickerPanel) {
        this.a = tagStickerPanel;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return ((C1919460zwL) ((ArrayList) this.a.getConfigHelper().LIZ).get(i)).LIZIZ;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        KeyEvent.Callback callback = (View) this.a.getTagViewPagerHelper().LIZLLL.get(i);
        if (callback instanceof ViewPager.OnPageChangeListener) {
            ((ViewPager.OnPageChangeListener) callback).onPageSelected(0);
        }
        KeyEvent.Callback callback2 = (View) this.a.getTagViewPagerHelper().LIZLLL.get(i);
        if (callback2 instanceof C1G48) {
            C1G48 c1g48 = (C1G48) callback2;
            if (c1g48.LJJJZ()) {
                c1g48.LJIILLIIL();
            }
        }
        Object tag = this.a.getTagViewPagerHelper().LIZLLL.get(i).getTag(R.id.bb2);
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
        String str = (String) tag;
        TagStickerPanel tagStickerPanel = this.a;
        if (!tagStickerPanel.f12887m) {
            TagStickerController tagStickerController = tagStickerPanel.a;
            C1G4J.LJ(tagStickerController.f12886t, tagStickerController.LJIJI(), str);
        }
        this.a.h = i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(obj, "obj");
        return Intrinsics.areEqual(view, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        View view = this.a.getTagViewPagerHelper().LIZLLL.get(i);
        container.addView(view);
        return view;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        this.a.a.LJJ();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) obj);
    }
}
