package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategorySelectFragment;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.widget.LivePagerSlidingTabStrip;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445550nby extends PagerAdapter {
    public final ArrayList<CategoryNode> a = new ArrayList<>();
    public final /* synthetic */ PreviewCategorySelectFragment b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    public C1445550nby(PreviewCategorySelectFragment previewCategorySelectFragment) {
        this.b = previewCategorySelectFragment;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return this.a.get(i).title;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View p0, Object p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Intrinsics.areEqual(p0, p1);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d385e, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        recyclerView.setOverScrollMode(2);
        SSGridLayoutManager sSGridLayoutManager = new SSGridLayoutManager(container.getContext(), 2);
        recyclerView.setLayoutManager(sSGridLayoutManager);
        C849740XEz c849740XEz = new C849740XEz();
        PreviewCategorySelectFragment previewCategorySelectFragment = this.b;
        c849740XEz.LLLLJI(CategoryNode.class, new C1433905cc(previewCategorySelectFragment.getMCategoryViewModel(), previewCategorySelectFragment.getMCategoryScene()));
        c849740XEz.LLLLJI(C1470005iR.class, new C0XF0<C1470005iR, C1469905iQ>() { // from class: X.05iP
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3860, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                return new C1469905iQ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1470005iR item) {
                C1469905iQ holder = (C1469905iQ) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                if (holder.a) {
                    int[] iArr = {R.id._0kt_res_0x7f0aad19, R.id._0kv_res_0x7f0aad1b, R.id._0kw_res_0x7f0aad1c};
                    int i2 = 0;
                    do {
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, iArr[i2]);
                        if (textView != null) {
                            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e81));
                        }
                        i2++;
                    } while (i2 < 3);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3y1_res_0x7f0ac24d);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(holder, 174));
                }
            }
        });
        List<CategoryNode> list = this.a.get(i).subCategories;
        final ArrayList arrayList = new ArrayList();
        if (list != null) {
            PreviewCategorySelectFragment previewCategorySelectFragment2 = this.b;
            List gameCategories = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            C1448600ngt mInstalledAppsManager = previewCategorySelectFragment2.getMInstalledAppsManager();
            mInstalledAppsManager.getClass();
            Intrinsics.checkNotNullParameter(gameCategories, "gameCategories");
            if (!gameCategories.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                ListIterator listIterator = gameCategories.listIterator();
                while (listIterator.hasNext()) {
                    CategoryNode category = (CategoryNode) listIterator.next();
                    Intrinsics.checkNotNullParameter(category, "category");
                    if (mInstalledAppsManager.LIZ(category) != null) {
                        listIterator.remove();
                        arrayList2.add(category);
                    }
                }
                arrayList2.isEmpty();
                gameCategories.addAll(0, arrayList2);
            }
            arrayList.addAll(gameCategories);
            if (i == 0 && previewCategorySelectFragment2.getMLiveMode() == LiveMode.SCREEN_RECORD) {
                arrayList.add(new Object() { // from class: X.05iR
                });
            }
            c849740XEz.a = arrayList;
        }
        recyclerView.setAdapter(c849740XEz);
        if (((LivePagerSlidingTabStrip) this.b._$_findCachedViewById(R.id.c8j)).getPager() == null) {
            ((LivePagerSlidingTabStrip) this.b._$_findCachedViewById(R.id.c8j)).setViewPager((ViewPager) this.b._$_findCachedViewById(R.id.c8u));
        }
        if (this.a.get(i).isNewCategory) {
            ((LivePagerSlidingTabStrip) this.b._$_findCachedViewById(R.id.c8j)).showRedPoint(i);
        } else {
            ((LivePagerSlidingTabStrip) this.b._$_findCachedViewById(R.id.c8j)).hideRedPoint(i);
        }
        sSGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.05iT
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i2) {
                if (arrayList.get(i2) instanceof C1470005iR) {
                    return 2;
                }
                return 1;
            }
        });
        container.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
    }
}
