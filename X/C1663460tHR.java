package X;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.ugc.aweme.category.view.vp.BreakUpPagerAdapter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext;
import com.ss.ugc.aweme.PhotoModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tHR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663460tHR extends BreakUpPagerAdapter<AbstractC1662280tFX> {
    public final C1661240tDr f;
    public final ISlidesContext g;
    public final List<PhotoModel> h;
    public final Map<AbstractC1662280tFX, Integer> i;
    public boolean j;
    public final HunterCachePool k;
    public AbstractC1662280tFX l;

    /* renamed from: m, reason: collision with root package name */
    public AbstractC1662280tFX f3596m;

    @Override // X.AbstractC1663970tIG
    public final AbstractC1664180tIb LJJ() {
        return this.l;
    }

    @Override // X.AbstractC1663970tIG
    public final AbstractC1664180tIb LJJIFFI() {
        return this.f3596m;
    }

    @Override // X.AbstractC1663970tIG
    public final int LJJI() {
        return ((ArrayList) this.h).size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated(message = "由于存在无限循环case,此处获取数量不准确, 使用SlidesPhotoItemViewModel.currentPosition")
    public final int getCount() {
        if (this.f.LIZJ.getEnableLoopPlay()) {
            return 10000;
        }
        return ((ArrayList) this.h).size();
    }

    @Override // X.AbstractC1663970tIG
    public final void onDestroy() {
        Iterator<Runnable> it = this.d.iterator();
        while (it.hasNext()) {
            QmiHandler.removeCallbacks2((Handler) this.e.getValue(), it.next());
        }
        this.d.clear();
        this.b = false;
        Iterator it2 = ((LinkedHashMap) this.i).keySet().iterator();
        while (it2.hasNext()) {
            ((AbstractC1662280tFX) it2.next()).LJI(true);
        }
    }

    @Override // X.AbstractC1663970tIG, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        LJJIJ(i);
    }

    @Override // X.AbstractC1663970tIG
    public final void LJJIIJ(AbstractC1664180tIb abstractC1664180tIb) {
        AbstractC1662280tFX holder = (AbstractC1662280tFX) abstractC1664180tIb;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.LJI(false);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        if (!this.j) {
            return -1;
        }
        return -2;
    }

    public final void LJJIJ(int i) {
        for (Map.Entry entry : ((LinkedHashMap) this.i).entrySet()) {
            AbstractC1662280tFX abstractC1662280tFX = (AbstractC1662280tFX) entry.getKey();
            if (((Number) entry.getValue()).intValue() == i && abstractC1662280tFX.j && !Intrinsics.areEqual(this.l, abstractC1662280tFX)) {
                this.f3596m = this.l;
                this.l = abstractC1662280tFX;
                return;
            }
        }
    }

    @Override // X.AbstractC1663970tIG, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        Iterator it = ((LinkedHashMap) this.i).entrySet().iterator();
        while (it.hasNext()) {
            ((AbstractC1662280tFX) ((Map.Entry) it.next()).getKey()).onPageScrollStateChanged(i);
        }
    }

    @Override // X.AbstractC1663970tIG
    public final void LJJIIZ(List<PhotoModel> list, boolean z) {
        ((ArrayList) this.h).clear();
        if (list != null) {
            ((ArrayList) this.h).addAll(list);
        }
        this.j = z;
        notifyDataSetChanged();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1663460tHR(C1661240tDr params, ISlidesContext slidesContext) {
        super(params.LIZJ.getNeedBreakUpVH());
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(slidesContext, "slidesContext");
        this.f = params;
        this.g = slidesContext;
        this.h = new ArrayList();
        this.i = new LinkedHashMap();
        this.j = true;
        this.k = new HunterCachePool(0, 3, 0);
    }

    @Override // X.AbstractC1663970tIG
    public final void LJJII(AbstractC1664180tIb abstractC1664180tIb, int i) {
        int iLJJI;
        int iLJJI2;
        AbstractC1662280tFX holder = (AbstractC1662280tFX) abstractC1664180tIb;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<PhotoModel> list = this.h;
        if (LJJI() > 0) {
            iLJJI = i % LJJI();
        } else {
            iLJJI = i;
        }
        PhotoModel photoModel = (PhotoModel) CollectionsKt___CollectionsKt.getOrNull(list, iLJJI);
        if (LJJI() > 0) {
            iLJJI2 = i % LJJI();
        } else {
            iLJJI2 = i;
        }
        holder.LIZLLL(photoModel, iLJJI2);
        this.i.put(holder, Integer.valueOf(i));
    }

    public final View LJJIIZI(int i, ViewGroup viewGroup) throws Throwable {
        View viewInvoke;
        Function3<? super Integer, ? super ViewGroup, ? super Boolean, ? extends View> function3 = this.f.LJIIJ;
        if (function3 == null || (viewInvoke = function3.invoke(Integer.valueOf(i), viewGroup, Boolean.FALSE)) == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), i, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return viewInvoke;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    @Override // X.AbstractC1663970tIG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC1664180tIb LJJIII(int r6, android.view.ViewGroup r7) {
        /*
            r5 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 1
            if (r6 == r0) goto L51
            r0 = 6666(0x1a0a, float:9.341E-42)
            if (r6 == r0) goto L3e
            r0 = 3
            if (r6 == r0) goto L51
            r0 = 4
            if (r6 == r0) goto L51
            com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.SlidesDetailPhotoItemViewHolder r4 = new com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.SlidesDetailPhotoItemViewHolder
            com.bytedance.ies.ugc.aweme.photos.service.PhotosService r0 = com.bytedance.ies.ugc.aweme.photos.service.PhotosService.LIZIZ
            int r0 = r0.getHorizonImageHolderLayoutId()
            android.view.View r2 = r5.LJJIIZI(r0, r7)
            X.0tDr r1 = r5.f
            com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext r0 = r5.g
            r4.<init>(r2, r1, r0)
        L25:
            X.0tDr r0 = r5.f
            com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosConfig r0 = r0.LIZJ
            int r1 = r0.getImportantForAccessibility()
            r0 = -1
            if (r1 == r0) goto L3d
            android.view.View r1 = r4.d
            X.0tDr r0 = r5.f
            com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosConfig r0 = r0.LIZJ
            int r0 = r0.getImportantForAccessibility()
            r1.setImportantForAccessibility(r0)
        L3d:
            return r4
        L3e:
            com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.LynxItemViewHolder r4 = new com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.LynxItemViewHolder
            com.bytedance.ies.hunter.cache.HunterCachePool r3 = r5.k
            r0 = 2131564061(0x7f0d161d, float:1.8753597E38)
            android.view.View r2 = r5.LJJIIZI(r0, r7)
            X.0tDr r1 = r5.f
            com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext r0 = r5.g
            r4.<init>(r3, r2, r1, r0)
            goto L25
        L51:
            com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.SlidesDetailVideoItemViewHolder r4 = new com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.SlidesDetailVideoItemViewHolder
            r0 = 2131568631(0x7f0d27f7, float:1.8762866E38)
            android.view.View r2 = r5.LJJIIZI(r0, r7)
            X.0tDr r1 = r5.f
            com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext r0 = r5.g
            r4.<init>(r2, r1, r0)
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1663460tHR.LJJIII(int, android.view.ViewGroup):X.0tIb");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        LJJIJ(i);
    }
}
