package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U9P, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U9P extends PagerAdapter {
    public final FragmentActivity a;
    public final C05YM b;
    public final MutableLiveData<Pair<Integer, Integer>> c;
    public boolean d;
    public final Function2<C0U9G, Integer, Unit> e;
    public final HashMap<Integer, RecyclerView> f;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return view == object;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<C0U9H> tabList;
        C05YM c05ym = this.b;
        if (c05ym != null && (tabList = c05ym.getTabList()) != null) {
            return tabList.size();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c2  */
    @Override // androidx.viewpager.widget.PagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object instantiateItem(android.view.ViewGroup r13, int r14) throws java.lang.Throwable {
        /*
            r12 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.util.HashMap<java.lang.Integer, androidx.recyclerview.widget.RecyclerView> r1 = r12.f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            java.lang.Object r0 = r1.get(r0)
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L78
            java.util.HashMap<java.lang.Integer, androidx.recyclerview.widget.RecyclerView> r1 = r12.f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            java.lang.Object r2 = r1.get(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
        L22:
            androidx.recyclerview.widget.RecyclerView$Adapter r1 = r2.getAdapter()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.tools.infini.cover.template.CoverNewTemplateListAdapter
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.tools.infini.cover.template.CoverNewTemplateListAdapter r1 = (com.ss.android.ugc.aweme.tools.infini.cover.template.CoverNewTemplateListAdapter) r1
            if (r1 == 0) goto L76
            java.util.List<X.0U9G> r0 = r1.f
            if (r0 == 0) goto L76
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 != r4) goto L76
            android.content.Context r0 = r13.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131561140(0x7f0d0ab4, float:1.8747672E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r0, r13, r3)
            r0 = 2131375529(0x7f0a35a9, float:1.8371208E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            androidx.fragment.app.FragmentActivity r1 = r12.a
            r0 = 2131849600(0x7f117180, float:1.9332739E38)
            java.lang.String r0 = r1.getString(r0)
            r3.setText(r0)
        L5e:
            android.view.ViewParent r1 = r2.getParent()
            if (r1 == 0) goto L6f
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L6f
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L6f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r2)
        L6f:
            r13.addView(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            return r4
        L76:
            r4 = r2
            goto L5e
        L78:
            androidx.recyclerview.widget.RecyclerView r2 = new androidx.recyclerview.widget.RecyclerView
            android.content.Context r0 = r13.getContext()
            r2.<init>(r0)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0RSX r1 = r0.LJJLIIIJLJLI()
            java.lang.String r0 = "NO_ZOOM_ALL"
            r1.LJFF(r2, r0)
            androidx.viewpager.widget.ViewPager$LayoutParams r0 = new androidx.viewpager.widget.ViewPager$LayoutParams
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r0)
            boolean r0 = r12.d
            if (r0 == 0) goto Lc0
            r6 = 4
        L9b:
            androidx.recyclerview.widget.GridLayoutManager r1 = new androidx.recyclerview.widget.GridLayoutManager
            android.content.Context r0 = r13.getContext()
            r1.<init>(r0, r6, r4, r3)
            r2.setLayoutManager(r1)
            X.0UAw r5 = new X.0UAw
            r5.<init>(r6)
            X.05YM r0 = r12.b
            if (r0 == 0) goto Lbd
            java.util.List r1 = r0.getTabList()
            if (r1 == 0) goto Lbe
            int r0 = r1.size()
        Lba:
            if (r0 >= r14) goto Lc2
            return r2
        Lbd:
            r1 = 0
        Lbe:
            r0 = 0
            goto Lba
        Lc0:
            r6 = 3
            goto L9b
        Lc2:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Object r0 = r1.get(r14)
            X.0U9H r0 = (X.C0U9H) r0
            java.util.List<X.0U9G> r1 = r0.LIZJ
            com.ss.android.ugc.aweme.tools.infini.cover.template.CoverNewTemplateListAdapter r6 = new com.ss.android.ugc.aweme.tools.infini.cover.template.CoverNewTemplateListAdapter
            X.05YM r7 = r12.b
            int r8 = r0.LIZLLL
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r9 = r12.c
            boolean r10 = r12.d
            kotlin.jvm.functions.Function2<X.0U9G, java.lang.Integer, kotlin.Unit> r11 = r12.e
            r6.<init>(r7, r8, r9, r10, r11)
            if (r1 == 0) goto Le7
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Le7
            r6.setData(r1)
        Le7:
            r2.setAdapter(r6)
            r2.addItemDecoration(r5)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r14)
            java.util.HashMap<java.lang.Integer, androidx.recyclerview.widget.RecyclerView> r0 = r12.f
            r0.put(r1, r2)
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0U9P.instantiateItem(android.view.ViewGroup, int):java.lang.Object");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0U9P(FragmentActivity activity, C05YM c05ym, MutableLiveData<Pair<Integer, Integer>> selectPosition, boolean z, Function2<? super C0U9G, ? super Integer, Unit> mobFunc) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(selectPosition, "selectPosition");
        Intrinsics.checkNotNullParameter(mobFunc, "mobFunc");
        this.a = activity;
        this.b = c05ym;
        this.c = selectPosition;
        this.d = z;
        this.e = mobFunc;
        this.f = new HashMap<>();
    }
}
