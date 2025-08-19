package X;

import android.content.Context;
import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.xsearch.cityhorizontal.SearchHorizontalViewV2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Y7B, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y7B extends AbstractC873230Y7i {
    public final Context d;
    public final InterfaceC872300Y3t e;
    public final a0 f;
    public final C0Y8U g;
    public final C0B3T h;
    public List<SearchHorizontalData> i;
    public String j;
    public String k;
    public ItemMobParam l;

    /* renamed from: m, reason: collision with root package name */
    public Map<String, ? extends Object> f2523m;
    public int n;
    public Integer o;

    public final ItemMobParam LLLLJI() {
        ItemMobParam itemMobParam = this.l;
        if (itemMobParam != null) {
            return itemMobParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<SearchHorizontalData> list;
        if (Intrinsics.areEqual(this.j, "poi_food_horizontal_card") && (list = this.i) != null && list.size() > 10) {
            return 10;
        }
        List<SearchHorizontalData> list2 = this.i;
        if (list2 == null) {
            return 0;
        }
        return list2.size();
    }

    @Override // X.AbstractC873230Y7i, X.C0Y11
    public final void IU(Aweme aweme) {
        C0Y11 c0y11;
        if (Intrinsics.areEqual(this.j, "music_horizontal_card")) {
            if (this.a.getLayoutManager() != null && (c0y11 = this.b) != null) {
                c0y11.IU(aweme);
                return;
            }
            return;
        }
        super.IU(aweme);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws JSONException, Resources.NotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        List<SearchHorizontalData> list = this.i;
        Intrinsics.checkNotNull(list);
        SearchHorizontalData searchHorizontalData = list.get(i);
        String str = "";
        if (viewHolder instanceof C0Y7U) {
            C0Y7U c0y7u = (C0Y7U) viewHolder;
            String str2 = this.k;
            if (str2 == null) {
                str2 = "";
            }
            Map<String, ? extends Object> map = this.f2523m;
            ItemMobParam itemMobParamLLLLJI = LLLLJI();
            if (i == getItemCount() - 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            c0y7u.p2(str2, searchHorizontalData, map, i, itemMobParamLLLLJI, z11, this.n);
            return;
        }
        if (viewHolder instanceof C873020Y6n) {
            C873020Y6n c873020Y6n = (C873020Y6n) viewHolder;
            String str3 = this.k;
            if (str3 == null) {
                str3 = "";
            }
            Map<String, ? extends Object> map2 = this.f2523m;
            ItemMobParam itemMobParamLLLLJI2 = LLLLJI();
            if (i == getItemCount() - 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            c873020Y6n.p2(str3, searchHorizontalData, map2, i, itemMobParamLLLLJI2, z10, this.n, this.o);
            return;
        }
        if (viewHolder instanceof C0Y7D) {
            C0Y7D c0y7d = (C0Y7D) viewHolder;
            String str4 = this.k;
            if (str4 == null) {
                str4 = "";
            }
            Map<String, ? extends Object> map3 = this.f2523m;
            ItemMobParam itemMobParamLLLLJI3 = LLLLJI();
            if (i == getItemCount() - 1) {
                z9 = true;
            } else {
                z9 = false;
            }
            c0y7d.p2(str4, searchHorizontalData, map3, i, itemMobParamLLLLJI3, z9, this.n, this.c);
            return;
        }
        if (viewHolder instanceof C0Y7K) {
            C0Y7K c0y7k = (C0Y7K) viewHolder;
            String str5 = this.k;
            if (str5 == null) {
                str5 = "";
            }
            Map<String, ? extends Object> map4 = this.f2523m;
            ItemMobParam itemMobParamLLLLJI4 = LLLLJI();
            if (i == getItemCount() - 1) {
                z8 = true;
            } else {
                z8 = false;
            }
            c0y7k.p2(str5, searchHorizontalData, map4, i, itemMobParamLLLLJI4, z8, this.n, this.c);
            return;
        }
        if (viewHolder instanceof C0Y78) {
            C0Y78 c0y78 = (C0Y78) viewHolder;
            Map<String, ? extends Object> map5 = this.f2523m;
            ItemMobParam itemMobParamLLLLJI5 = LLLLJI();
            if (i == getItemCount() - 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            c0y78.p2(searchHorizontalData, map5, i, itemMobParamLLLLJI5, z7, this.n, this.c);
            return;
        }
        if (viewHolder instanceof C873040Y6p) {
            C873010Y6m c873010Y6m = (C873010Y6m) viewHolder;
            Map<String, ? extends Object> map6 = this.f2523m;
            ItemMobParam itemMobParamLLLLJI6 = LLLLJI();
            if (i == getItemCount() - 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            c873010Y6m.p2(searchHorizontalData, map6, i, itemMobParamLLLLJI6, z6, this.n, this.c);
            return;
        }
        if (viewHolder instanceof C873100Y6v) {
            C873100Y6v c873100Y6v = (C873100Y6v) viewHolder;
            String str6 = this.k;
            if (str6 != null) {
                str = str6;
            }
            List<SearchHorizontalData> list2 = this.i;
            Intrinsics.checkNotNull(list2);
            Map<String, ? extends Object> map7 = this.f2523m;
            ItemMobParam itemMobParamLLLLJI7 = LLLLJI();
            if (i == getItemCount() - 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            c873100Y6v.p2(str, list2, map7, i, itemMobParamLLLLJI7, z5, this.n);
            return;
        }
        if (viewHolder instanceof C0Y70) {
            C0Y70 c0y70 = (C0Y70) viewHolder;
            List<SearchHorizontalData> list3 = this.i;
            Intrinsics.checkNotNull(list3);
            Map<String, ? extends Object> map8 = this.f2523m;
            ItemMobParam itemMobParamLLLLJI8 = LLLLJI();
            if (i == getItemCount() - 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            c0y70.p2(list3, map8, i, itemMobParamLLLLJI8, z4, this.n);
            return;
        }
        if (viewHolder instanceof C0Y75) {
            C0Y75 c0y75 = (C0Y75) viewHolder;
            List<SearchHorizontalData> list4 = this.i;
            Intrinsics.checkNotNull(list4);
            Map<String, ? extends Object> map9 = this.f2523m;
            ItemMobParam itemMobParamLLLLJI9 = LLLLJI();
            if (i == getItemCount() - 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            c0y75.p2(list4, map9, i, itemMobParamLLLLJI9, z3, this.n);
            return;
        }
        if (viewHolder instanceof C0Y7G) {
            C0Y7G c0y7g = (C0Y7G) viewHolder;
            String str7 = this.k;
            if (str7 == null) {
                str7 = "";
            }
            Map<String, ? extends Object> map10 = this.f2523m;
            ItemMobParam itemMobParamLLLLJI10 = LLLLJI();
            if (i == getItemCount() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            c0y7g.p2(str7, searchHorizontalData, map10, i, itemMobParamLLLLJI10, z2, this.n, this.c);
            return;
        }
        if (!(viewHolder instanceof C0Y7O)) {
            return;
        }
        C0Y7O c0y7o = (C0Y7O) viewHolder;
        String str8 = this.k;
        if (str8 == null) {
            str8 = "";
        }
        Map<String, ? extends Object> map11 = this.f2523m;
        ItemMobParam itemMobParamLLLLJI11 = LLLLJI();
        if (i == getItemCount() - 1) {
            z = true;
        } else {
            z = false;
        }
        c0y7o.p2(str8, searchHorizontalData, map11, i, itemMobParamLLLLJI11, z, this.n, this.c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b3, code lost:
    
        if (r4.equals("prop_single_strong") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bd, code lost:
    
        if (r4.equals("photo_multi_strong") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c7, code lost:
    
        if (r4.equals("photo_single_strong") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0144, code lost:
    
        if (r4.equals("hot_photo_strong") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x014e, code lost:
    
        if (r4.equals("prop_multi_strong") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x019d, code lost:
    
        r3 = X.C0Y70.v;
        r8 = r13.e;
        r9 = r13.f;
        r4 = r13.g;
        r3 = r13.h;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, "provider");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, "scrollStateManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, "lynxCallback");
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01c0, code lost:
    
        return new X.C0Y70(com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper.LIZJ(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d3252, r14), r8, r9, r13, r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01c1, code lost:
    
        r3 = X.C0Y75.z;
        r8 = r13.e;
        r9 = r13.f;
        r4 = r13.g;
        r3 = r13.h;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, "provider");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, "scrollStateManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, "lynxCallback");
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01e4, code lost:
    
        return new X.C0Y75(com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper.LIZJ(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d3251, r14), r8, r9, r13, r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (r4.equals("hot_prop_strong") == false) goto L6;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(android.view.ViewGroup r14, int r15) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Y7B.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y7B(Context context, InterfaceC872300Y3t mContainerStatusProvider, a0 mScrollStateManager, RecyclerView mRecyclerView, SearchHorizontalViewV2 searchHorizontalViewV2, C0B3T lynxCallback) {
        super(mRecyclerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(mScrollStateManager, "mScrollStateManager");
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        this.d = context;
        this.e = mContainerStatusProvider;
        this.f = mScrollStateManager;
        this.g = searchHorizontalViewV2;
        this.h = lynxCallback;
        this.n = -1;
    }
}
