package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.discover.model.GsTab;
import com.ss.android.ugc.aweme.discover.model.GsTypeData;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ghr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180120ghr {
    public final View LIZ;
    public final RecyclerView LIZIZ;

    public final void LIZ(int i, GsTab gsTab, String str, String searchId, int i2, int i3, boolean z) {
        List<GuideSearchWord> wordList;
        List<GsTypeData> arrayList;
        DmtTabLayout dmtTabLayout;
        List<GuideSearchWord> wordList2;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        final RecyclerView recyclerView = this.LIZIZ;
        if (recyclerView != null && (recyclerView.getAdapter() instanceof C1180130ghs)) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.adapter.CommodityGuideSearchV3RycAdapter");
            final C1180130ghs c1180130ghs = (C1180130ghs) adapter;
            c1180130ghs.getClass();
            c1180130ghs.e = i;
            c1180130ghs.i = i2;
            c1180130ghs.k = i3;
            c1180130ghs.l = str;
            c1180130ghs.f3000m = gsTab;
            c1180130ghs.n = z;
            c1180130ghs.j = searchId;
            C1179850ghQ c1179850ghQ = c1180130ghs.d;
            if (gsTab != null) {
                wordList = gsTab.getWordList();
            } else {
                wordList = null;
            }
            c1179850ghQ.LIZIZ = wordList;
            GsTab gsTab2 = c1180130ghs.f3000m;
            if (gsTab2 == null || (wordList2 = gsTab2.getWordList()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) wordList2)) == null) {
                arrayList = new ArrayList<>();
            }
            c1180130ghs.h = arrayList;
            if (c1180130ghs.e == 1 && c1180130ghs.i != c1180130ghs.k - 1) {
                arrayList.add(new GsTypeData(2));
            }
            c1180130ghs.f.clear();
            c1180130ghs.g.clear();
            if (c1180130ghs.e == 1 && (dmtTabLayout = c1180130ghs.b) != null) {
                dmtTabLayout.addOnTabSelectedListener(new DmtTabLayout.OnTabSelectedListener() { // from class: X.0ghy
                    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                    public final void onTabReselected(DmtTabLayout.Tab tab) {
                    }

                    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                    public final void onTabUnselected(DmtTabLayout.Tab tab) {
                    }

                    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                    public final void onTabSelected(DmtTabLayout.Tab tab) {
                        int selectedTabPosition = c1180130ghs.b.getSelectedTabPosition();
                        C1180130ghs c1180130ghs2 = c1180130ghs;
                        if (selectedTabPosition == c1180130ghs2.i) {
                            Iterator<Pair<GuideSearchWord, Integer>> it = c1180130ghs2.g.iterator();
                            while (it.hasNext()) {
                                Pair<GuideSearchWord, Integer> next = it.next();
                                c1180130ghs2.LLLLIL(next.getFirst(), next.getSecond().intValue());
                            }
                            c1180130ghs.g.clear();
                        }
                    }
                });
            }
            c1180130ghs.notifyDataSetChanged();
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0QSC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (recyclerView.getChildCount() > 0) {
                        recyclerView.scrollToPosition(0);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1180120ghr(androidx.fragment.app.Fragment r6, android.view.ViewGroup r7, com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r8, java.lang.String r9, X.InterfaceC1180260gi5 r10, X.InterfaceC1180350giE r11, X.InterfaceC1179700ghB r12, boolean r13, int r14, int r15) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5.<init>()
            android.content.Context r0 = r6.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131570633(0x7f0d2fc9, float:1.8766926E38)
            r3 = 0
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r0, r7, r3)
            r5.LIZ = r1
            r4 = 0
            if (r1 == 0) goto L64
            r0 = 2131379707(0x7f0a45fb, float:1.8379682E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.customview.OverScrollLayout r0 = (com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.customview.OverScrollLayout) r0
            if (r0 == 0) goto L31
            r0.setOverScrollListener(r10)
            r0.setLayoutListener(r11)
            r0.setPosition(r14)
        L31:
            if (r1 == 0) goto L64
            r0 = 2131379708(0x7f0a45fc, float:1.8379684E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
        L3c:
            android.content.Context r1 = r6.getContext()
            if (r1 == 0) goto L5e
            if (r13 == 0) goto L61
            if (r2 == 0) goto L5d
            r2.setNestedScrollingEnabled(r3)
        L49:
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            r0.<init>(r1, r3, r3)
            r2.setLayoutManager(r0)
            X.0ghs r0 = new X.0ghs
            r0.<init>(r1, r8, r9, r15)
            r0.p = r6
            r0.o = r12
            r2.setAdapter(r0)
        L5d:
            r4 = r2
        L5e:
            r5.LIZIZ = r4
            return
        L61:
            if (r2 == 0) goto L5d
            goto L49
        L64:
            r2 = r4
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1180120ghr.<init>(androidx.fragment.app.Fragment, android.view.ViewGroup, com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout, java.lang.String, X.0gi5, X.0giE, X.0ghB, boolean, int, int):void");
    }
}
