package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchLoadMoreRemainsAB;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.SearchBullet;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.monitor.card.RenderType;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YpL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C890200YpL extends AbstractC882860YdV<SearchUser> implements C0Z5O {
    public final C0YIW G;
    public AbsSearchViewHolder H;
    public final RecyclerView I;

    /* renamed from: J, reason: collision with root package name */
    public final Object f2639J;
    public C890210YpM K;
    public final C781720Uel L;
    public final DynamicDocument M;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) throws JSONException {
        super.onViewRecycled(viewHolder);
        if (viewHolder instanceof C889980Yoz) {
            ((C889980Yoz) viewHolder).onViewRecycled();
        } else {
            if (!(viewHolder instanceof C893560Yul)) {
                return;
            }
            ((C893560Yul) viewHolder).onViewRecycled();
        }
    }

    @Subscribe
    public void updateRawData(C890230YpO c890230YpO) {
        if (c890230YpO.LIZIZ == 1) {
            C781720Uel c781720Uel = this.L;
            int i = c890230YpO.LIZ;
            JSONObject storageData = c890230YpO.LIZJ;
            c781720Uel.getClass();
            Intrinsics.checkNotNullParameter(storageData, "storageData");
            c781720Uel.LIZIZ(i, "storage_data", storageData);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.H = (AbsSearchViewHolder) LLLLZLLIL(0, recyclerView);
        Context context = recyclerView.getContext();
        if (context instanceof FragmentActivity) {
            C870870XzG.LIZ((FragmentActivity) context, this);
        }
        recyclerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0YpN
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                Context context2 = view.getContext();
                if (context2 instanceof FragmentActivity) {
                    C870870XzG.LIZIZ((FragmentActivity) context2, this.a);
                }
            }
        });
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public int getBasicItemViewType(int i) {
        int i2;
        int iLIZ;
        if (i == 0 && LLLLZIL()) {
            return AbstractC1331840keZ.A;
        }
        if (LLLLZIL()) {
            i2 = i - 1;
        } else {
            i2 = i;
        }
        SearchUser searchUser = (SearchUser) this.mItems.get(i2);
        if (searchUser.getType() == 999) {
            if (searchUser.getDynamicPatch() != null && !TextUtils.isEmpty(searchUser.getDynamicPatch().getSchema())) {
                iLIZ = this.L.LIZ(i2, searchUser.getDynamicPatch().getSchema());
            } else {
                iLIZ = 0;
            }
            return iLIZ + 999;
        }
        return super.getBasicItemViewType(i);
    }

    @Override // X.C0Z5O
    public final void xQ(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.K == null) {
                int i = C890210YpM.i;
                RecyclerView parent = this.I;
                Intrinsics.checkNotNullParameter(parent, "parent");
                this.K = new C890210YpM(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d306e, parent));
            }
            C890210YpM c890210YpM = this.K;
            c890210YpM.getClass();
            if (TextUtils.isEmpty(str)) {
                c890210YpM.itemView.setVisibility(8);
            } else {
                c890210YpM.itemView.setVisibility(0);
                c890210YpM.h.setText(str);
            }
            if (!LLLLZIL()) {
                LLLZ(this.K.itemView);
                return;
            }
            return;
        }
        LLLLZLLLI();
    }

    @Override // X.AbstractC882860YdV, com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public void setData(List<SearchUser> list) {
        C884720YgV c884720YgV = this.D;
        if (c884720YgV != null) {
            c884720YgV.LJFF = Integer.MIN_VALUE;
        }
        if (C769102sg.LIZ && !CollectionUtils.isEmpty(list)) {
            ArrayList arrayList = new ArrayList();
            for (SearchUser searchUser : list) {
                if (searchUser.getDynamicPatch() != null && searchUser.getDynamicPatch().getRawData() != null) {
                    arrayList.add(new C14CY("mix_list", GeckoXAdapter.INVALID_BUCKET_ID, -1, searchUser.getDynamicPatch().getRawData(), ""));
                }
            }
            if (LiveOuterService.LLLLLLIL() != null && LiveOuterService.LLLLLLIL().getLive() != null && LiveOuterService.LLLLLLIL().getLive().getUserSearchService() != null) {
                LiveOuterService.LLLLLLIL().getLive().getUserSearchService().LIZIZ(arrayList);
            }
        }
        C781720Uel c781720Uel = this.L;
        c781720Uel.LIZLLL.clear();
        c781720Uel.LIZJ.clear();
        super.setData(list);
    }

    @Override // X.AbstractC882860YdV, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int basicItemViewType = getBasicItemViewType(i);
        if (basicItemViewType == AbstractC1331840keZ.A) {
            return;
        }
        if (basicItemViewType >= 999) {
            if (LLLLZIL() && i != 0) {
                i--;
            }
            LLLLZLL(i, viewHolder);
            return;
        }
        super.onBindBasicViewHolder(viewHolder, i);
    }

    public static ItemMobParam LLLZIIL(SearchUser searchUser, int i) {
        String str;
        String str2;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        int iLIZIZ = C1165780gKj.LIZIZ("user");
        if (iSearchCommonMobParamProviderLIZ == null) {
            str = "";
            str2 = "";
        } else {
            str2 = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZ;
            str = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZIZ;
        }
        LogPbBean logPb = searchUser.getLogPb();
        if (logPb == null) {
            logPb = new LogPbBean();
            logPb.setImprId("");
        }
        String imprId = logPb.getImprId();
        String strLJFF = C1972707hK.LIZ.LJFF(imprId);
        C0Y5X.LIZ.getClass();
        String strLIZ = C0YEU.LIZ(0);
        ISearchContext.LIZ.getClass();
        String strLIZ2 = C0YET.LIZ(0);
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LJII = "search_result";
        itemMobParam.LIZ = false;
        itemMobParam.LJIIZILJ(str2);
        itemMobParam.LJIIJ(imprId);
        itemMobParam.LJIILL(strLJFF);
        itemMobParam.LJIILL = logPb;
        itemMobParam.LJIIZILJ = i;
        itemMobParam.LJIJ(str);
        itemMobParam.LIZIZ = 0;
        itemMobParam.LJJ(strLIZ);
        itemMobParam.LJIJI(strLIZ2);
        return itemMobParam;
    }

    @Override // X.AbstractC1331840keZ
    public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup parent) {
        C0YII c0yii;
        RecyclerView.ViewHolder viewHolderLIZ;
        try {
            C0Z8G.LJIIJJI(i, "user");
            if (i >= 999) {
                DynamicDocument dynamicDocument = this.M;
                if (dynamicDocument != null) {
                    viewHolderLIZ = dynamicDocument.i.LIZ();
                } else {
                    RecyclerView recyclerView = this.I;
                    int i2 = C889980Yoz.s;
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    viewHolderLIZ = C889990Yp0.LIZ(recyclerView, parent, null, true);
                }
                return viewHolderLIZ;
            }
            AbsSearchViewHolder absSearchViewHolder = this.H;
            if (absSearchViewHolder != null) {
                c0yii = (C0YII) absSearchViewHolder;
                this.H = null;
            } else {
                C0YIW c0yiw = this.G;
                int i3 = C0YII.y;
                c0yii = new C0YII(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d30c3, parent), c0yiw);
                c0yii.s = null;
                c0yii.x = this.f2639J;
            }
            return c0yii;
        } finally {
            C0Z8G.LJIIL(i, "user");
        }
    }

    @Override // X.AbstractC1331840keZ
    public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) throws Throwable {
        boolean z;
        Map map;
        RenderType renderType;
        Map map2;
        C0Z8H c0z8h;
        Map map3;
        SearchUser searchUser = (SearchUser) this.mItems.get(i);
        int basicItemViewType = getBasicItemViewType((LLLLZIL() ? 1 : 0) + i);
        String schema = "";
        try {
            C0Z8G.LJIIIZ(basicItemViewType, i, "user");
            if (basicItemViewType >= 999) {
                SearchDynamicPatch dynamicPatch = searchUser.getDynamicPatch();
                if (this.M == null) {
                    ((C889980Yoz) viewHolder).LJJII(LLLZIIL(searchUser, i));
                    ((C889980Yoz) viewHolder).t2(new SearchBullet(dynamicPatch, i, searchUser.getLogPb(), null), this.L.LIZJ, "user");
                } else {
                    LLLZI((C893560Yul) viewHolder, searchUser, i);
                }
                try {
                    schema = dynamicPatch.getSchema();
                    C884720YgV c884720YgV = this.D;
                    if (c884720YgV != null) {
                        c884720YgV.LIZ(i, getBasicItemCount());
                    }
                    if (TextUtils.isEmpty(schema)) {
                        map3 = Collections.emptyMap();
                    } else {
                        map3 = new HashMap();
                    }
                    if (!TextUtils.isEmpty(schema)) {
                        map3.put("lynx_schema", schema);
                    }
                    c0z8h = new C0Z8H("user", viewHolder.getItemViewType(), i, RenderType.LYNX, viewHolder, this.E ? 1 : 0, 0L, map3);
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    C884720YgV c884720YgV2 = this.D;
                    if (c884720YgV2 != null) {
                        c884720YgV2.LIZ(i, getBasicItemCount());
                    }
                    if (TextUtils.isEmpty(schema)) {
                        map = Collections.emptyMap();
                    } else {
                        map = new HashMap();
                    }
                    if (!TextUtils.isEmpty(schema)) {
                        map.put("lynx_schema", schema);
                    }
                    int itemViewType = viewHolder.getItemViewType();
                    if (z) {
                        renderType = RenderType.LYNX;
                    } else {
                        renderType = RenderType.NATIVE;
                    }
                    C0Z8G.LJIIJ(new C0Z8H("user", itemViewType, i, renderType, viewHolder, this.E ? 1 : 0, 0L, map));
                    throw th;
                }
            } else {
                C0YII c0yii = (C0YII) viewHolder;
                c0yii.s = null;
                c0yii.LJJII(LLLZIIL(searchUser, i));
                c0yii.s2(searchUser);
                C884720YgV c884720YgV3 = this.D;
                if (c884720YgV3 != null) {
                    c884720YgV3.LIZ(i, getBasicItemCount());
                }
                if (TextUtils.isEmpty("")) {
                    map2 = Collections.emptyMap();
                } else {
                    map2 = new HashMap();
                }
                if (!TextUtils.isEmpty("")) {
                    map2.put("lynx_schema", "");
                }
                c0z8h = new C0Z8H("user", viewHolder.getItemViewType(), i, RenderType.NATIVE, viewHolder, this.E ? 1 : 0, 0L, map2);
            }
            C0Z8G.LJIIJ(c0z8h);
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
    }

    public final void LLLZI(C893560Yul c893560Yul, SearchUser searchUser, int i) {
        ItemMobParam itemMobParamLLLZIIL = LLLZIIL(searchUser, i);
        c893560Yul.LJJII(itemMobParamLLLZIIL);
        DynamicCardData dynamicCardData = new DynamicCardData();
        dynamicCardData.setDynamicPatch(searchUser.getDynamicPatch());
        C893960YvP c893960YvP = new C893960YvP(null, dynamicCardData, null, null, null, null, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c893960YvP.LJ = linkedHashMap;
        linkedHashMap.put("position", Integer.valueOf(i));
        linkedHashMap.put("itemMobParam", itemMobParamLLLZIIL);
        linkedHashMap.put("logPbBean", searchUser.getLogPb());
        linkedHashMap.put("search_result_params", this.B);
        c893560Yul.t2(c893960YvP, i);
    }

    public C890200YpL(SearchResultParam searchResultParam, ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenter, C0YRG c0yrg, C0YWK c0ywk, RecyclerView recyclerView, DynamicDocument dynamicDocument) {
        super(searchResultParam, iSearchKeywordContract$IKeywordPresenter, c0ywk, SearchLoadMoreRemainsAB.LIZ("user"));
        this.f2639J = new Object();
        this.L = new C781720Uel();
        this.I = recyclerView;
        this.G = c0yrg;
        this.M = dynamicDocument;
    }
}
