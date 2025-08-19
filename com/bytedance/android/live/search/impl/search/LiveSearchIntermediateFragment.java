package com.bytedance.android.live.search.impl.search;

import X.C04YA;
import X.C08TT;
import X.C0B6O;
import X.C0B6S;
import X.C0BB1;
import X.C0BB2;
import X.C0BB4;
import X.C2359291HGy;
import X.C286110B3e;
import X.C288140BAz;
import Y.AObjectS146S0100000_6;
import Y.ASListenerS2S0000000_6;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.search.impl.search.model.LiveSearchResultParam;
import com.bytedance.android.live.search.impl.search.viewmodel.LiveSearchIntermediateViewModel;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveSearchIntermediateFragment extends C04YA implements C08TT, C0BB4 {
    public RecyclerView c;
    public C0B6O d;
    public C0B6S e;
    public LiveSearchIntermediateViewModel f;
    public String g = "";
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(198));
    public C0BB1 j;

    @Override // X.C0BB4
    public final void D1() {
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/search/impl/search/LiveSearchIntermediateFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveSearchIntermediateFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a217";
    }

    @Override // X.C08TT
    public final void fb(C288140BAz entity) {
        LiveData liveData;
        Intrinsics.checkNotNullParameter(entity, "entity");
        LiveSearchIntermediateViewModel liveSearchIntermediateViewModel = this.f;
        if (liveSearchIntermediateViewModel != null && (liveData = (LiveData) liveSearchIntermediateViewModel.e.getValue()) != null) {
            liveData.setValue(entity.LIZ());
        }
    }

    @Override // X.C0BB4
    public final void lj(C0BB2 response) {
        int size;
        Intrinsics.checkNotNullParameter(response, "response");
        C0B6O c0b6o = this.d;
        if (c0b6o != null) {
            List<C288140BAz> listLIZIZ = response.LIZIZ();
            if (listLIZIZ == null) {
                listLIZIZ = new ArrayList<>();
            }
            c0b6o.LLLLIL(response.LIZ(), response.LIZJ, listLIZIZ);
        }
        C0B6O c0b6o2 = this.d;
        if (c0b6o2 != null) {
            c0b6o2.notifyDataSetChanged();
        }
        String keyword = response.LIZJ;
        String rid = response.LIZ();
        List<C288140BAz> listLIZIZ2 = response.LIZIZ();
        if (listLIZIZ2 != null) {
            size = listLIZIZ2.size();
        } else {
            size = 0;
        }
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(rid, "rid");
        HashMap map = new HashMap();
        map.put("raw_query", keyword);
        map.put("query_id", rid);
        map.put("words_num", String.valueOf(size));
        map.put("search_position", "live_square");
        map.put("word_source", "sug");
        map.put("rank", GeckoXAdapter.INVALID_BUCKET_ID);
        C2359291HGy.LIZLLL().sendLogWithPrefixCheck("trending_show", false, map, new Object[0]);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        NextLiveData<Integer> nextLiveDataYk1;
        LiveData liveData;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.f = (LiveSearchIntermediateViewModel) ViewModelProviders.of(activity).get(LiveSearchIntermediateViewModel.class);
            this.d = new C0B6O(activity);
            this.j = new C0BB1(activity, this);
            this.e = new C0B6S(activity);
        }
        LiveSearchIntermediateViewModel liveSearchIntermediateViewModel = this.f;
        if (liveSearchIntermediateViewModel != null && (liveData = (LiveData) liveSearchIntermediateViewModel.a.getValue()) != null) {
            liveData.observe(this, new AObjectS146S0100000_6(this, 61));
        }
        LiveSearchIntermediateViewModel liveSearchIntermediateViewModel2 = this.f;
        if (liveSearchIntermediateViewModel2 != null && (nextLiveDataYk1 = liveSearchIntermediateViewModel2.Yk1()) != null) {
            nextLiveDataYk1.observe(this, new AObjectS146S0100000_6(this, 62), true);
        }
    }

    @Override // X.C08TT
    public final void om(C288140BAz entity, String requestId, int i) {
        String str;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        LiveSearchResultParam liveSearchResultParam = new LiveSearchResultParam();
        liveSearchResultParam.setKeyword(entity.LIZ());
        if (entity.LIZLLL()) {
            str = "search_history";
        } else {
            str = "search_sug";
        }
        liveSearchResultParam.setEnterMethod(str);
        liveSearchResultParam.setRankInList(i);
        LiveSearchIntermediateViewModel liveSearchIntermediateViewModel = this.f;
        if (liveSearchIntermediateViewModel != null && !TextUtils.isEmpty(liveSearchResultParam.getKeyword())) {
            ((LiveData) liveSearchIntermediateViewModel.c.getValue()).setValue(liveSearchResultParam);
            liveSearchIntermediateViewModel.Yk1().setValue(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4143, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o_j_res_0x7f0a65d5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.recycler_view);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#f3000000"));
        if (C286110B3e.LIZIZ() && OrientationUtils.LJIIL()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(0);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.recycler_view);
        this.c = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            final Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f0854cf);
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration(drawable) { // from class: X.0BLD
                public final Drawable a;

                {
                    Intrinsics.checkNotNullParameter(drawable, "drawable");
                    this.a = drawable;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(c, "c");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildCount() < 2) {
                        return;
                    }
                    RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    if ((linearLayoutManager.findLastVisibleItemPosition() - linearLayoutManager.findFirstVisibleItemPosition()) - 1 < 0) {
                        return;
                    }
                    this.a.draw(c);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    outRect.set(0, 0, 0, this.a.getIntrinsicHeight());
                }
            });
        }
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener(new ASListenerS2S0000000_6(0));
        }
        C0B6O c0b6o = this.d;
        if (c0b6o != null) {
            c0b6o.d = this;
        }
        C0B6S c0b6s = this.e;
        if (c0b6s != null) {
            c0b6s.c = this;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
