package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.arch.ext.list.differ.JediAsyncListDiffer;
import com.bytedance.jedi.arch.ext.list.differ.JediListPrefetcher;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.discover.absettings.SearchLoadMoreRemainsAB;
import com.ss.android.ugc.aweme.discover.adapter.music.SearchMusicPlayAllViewHolder;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.CardName;
import com.ss.android.ugc.aweme.discover.model.CardType;
import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.MusicSearchFeedbackShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YpR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C890260YpR extends AbstractC882860YdV<SearchMusic> implements DiffableAdapter<SearchMusic>, C0YR9 {
    public final MusicPlayHelper G;
    public final RecyclerView H;
    public final DynamicDocument I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f2640J;
    public final JediAsyncListDiffer<SearchMusic> K;
    public final C781720Uel L;

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final void submitList(List<? extends SearchMusic> list, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final JediAsyncListDiffer<SearchMusic> getMDiffer() {
        return this.K;
    }

    @Override // X.C0YR9
    public final int LLLIILIL() {
        return super.getItemCount();
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final List<SearchMusic> getCurrentList() {
        return DiffableAdapter.DefaultImpls.getCurrentList(this);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return super.getItemCount();
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLLLLLL() {
        super.LLLLLLLLLL();
        MusicSearchFeedbackShowMobEvent musicSearchFeedbackShowMobEvent = new MusicSearchFeedbackShowMobEvent();
        musicSearchFeedbackShowMobEvent.LJJIJIIJI("music_search_result");
        musicSearchFeedbackShowMobEvent.post();
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final void submitList(List<? extends SearchMusic> list) {
        DiffableAdapter.DefaultImpls.submitList(this, list);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        EventBusWrapper.register(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder holder) throws JSONException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof C889980Yoz) {
            ((C889980Yoz) holder).onViewRecycled();
        } else {
            if (!(holder instanceof C893560Yul)) {
                return;
            }
            ((C893560Yul) holder).onViewRecycled();
        }
    }

    @Subscribe
    public final void updateRawData(C890230YpO event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == 2) {
            C781720Uel c781720Uel = this.L;
            int i = event.LIZ;
            JSONObject storageData = event.LIZJ;
            c781720Uel.getClass();
            Intrinsics.checkNotNullParameter(storageData, "storageData");
            c781720Uel.LIZIZ(i, "storage_data", storageData);
        }
    }

    @Override // X.AbstractC882860YdV, com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public void setData(List<? extends SearchMusic> list) {
        MusicPlayHelper musicPlayHelper = this.G;
        if (musicPlayHelper != null && !musicPlayHelper.g.LIZIZ.LIZ && musicPlayHelper != null) {
            musicPlayHelper.ul1(true, true);
        }
        C884720YgV c884720YgV = this.D;
        if (c884720YgV != null) {
            c884720YgV.LJFF = Integer.MIN_VALUE;
        }
        C781720Uel c781720Uel = this.L;
        c781720Uel.LIZLLL.clear();
        c781720Uel.LIZJ.clear();
        super.setData(list);
    }

    @Override // X.C0YR9
    public final int LLLL(Music music) {
        Intrinsics.checkNotNullParameter(music, "music");
        if (CollectionUtils.isEmpty(this.mItems)) {
            return -1;
        }
        int size = -1;
        for (T t2 : this.mItems) {
            if (music == t2.music) {
                return size + 1;
            }
            int i = t2.cardType;
            CardType cardType = CardType.TYPE_MUSICIAN;
            if (i == cardType.getValue() && !CollectionUtils.isEmpty(t2.musicList)) {
                List<Music> list = t2.musicList;
                Intrinsics.checkNotNull(list);
                if (music == CollectionsKt___CollectionsKt.first((List) list)) {
                    return size + 1;
                }
            }
            if (t2.cardType == cardType.getValue()) {
                if (!CollectionUtils.isEmpty(t2.musicList)) {
                    List<Music> list2 = t2.musicList;
                    Intrinsics.checkNotNull(list2);
                    size += list2.size();
                }
                if (t2.hasMore) {
                }
            }
            size++;
        }
        return -1;
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public int getBasicItemViewType(int i) {
        if (i == 0 && LLLLZIL()) {
            return AbstractC1331840keZ.A;
        }
        if (LLLLZIL()) {
            i--;
        }
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        SearchMusic searchMusic = (SearchMusic) obj;
        if (searchMusic.cardType == 999) {
            C781720Uel c781720Uel = this.L;
            SearchDynamicPatch searchDynamicPatch = searchMusic.dynamicPatch;
            Intrinsics.checkNotNull(searchDynamicPatch);
            String schema = searchDynamicPatch.getSchema();
            if (schema == null) {
                schema = "";
            }
            return c781720Uel.LIZ(i, schema) + 999;
        }
        if (Intrinsics.areEqual(searchMusic.cardName, CardName.PLAY_ALL_BUTTON.getValue())) {
            return CardType.TYPE_PLAY_ALL_BUTTON.getValue();
        }
        return 16;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.discover.model.SearchMusic, java.lang.Object] */
    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final SearchMusic getItem(int i, boolean z) {
        return DiffableAdapter.DefaultImpls.getItem(this, i, z);
    }

    public static ItemMobParam LLLZIIL(SearchMusic data, int i) {
        String str;
        String str2;
        String imprId;
        Intrinsics.checkNotNullParameter(data, "data");
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        int iLIZIZ = C1165780gKj.LIZIZ("music");
        String str3 = "";
        if (iSearchCommonMobParamProviderLIZ == null) {
            str = "";
            str2 = "";
        } else {
            str2 = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZ;
            str = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZIZ;
        }
        LogPbBean logPbBean = data.logPb;
        if (logPbBean == null) {
            logPbBean = new LogPbBean();
        }
        LogPbBean logPbBean2 = data.logPb;
        if (logPbBean2 != null && (imprId = logPbBean2.getImprId()) != null) {
            str3 = imprId;
        }
        String strLJFF = C1972707hK.LIZ.LJFF(str3);
        C0Y5X.LIZ.getClass();
        String strLIZ = C0YEU.LIZ(1);
        ISearchContext.LIZ.getClass();
        String strLIZ2 = C0YET.LIZ(1);
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LJII = "search_result";
        itemMobParam.LIZ = false;
        itemMobParam.LJIIZILJ(str2);
        itemMobParam.LJIILJJIL = str3;
        Intrinsics.checkNotNull(strLJFF);
        itemMobParam.LJIILL(strLJFF);
        itemMobParam.LJIILL = logPbBean;
        itemMobParam.LJIIZILJ = i;
        itemMobParam.LJIJ(str);
        itemMobParam.LIZIZ = 1;
        itemMobParam.LJJ(strLIZ);
        itemMobParam.LJIJI(strLIZ2);
        return itemMobParam;
    }

    @Override // X.AbstractC1331840keZ
    public RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup parent) {
        RecyclerView.ViewHolder viewHolderLIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            C0Z8G.LJIIJJI(i, "music");
            if (i == CardType.TYPE_PLAY_ALL_BUTTON.getValue()) {
                int i2 = SearchMusicPlayAllViewHolder.f9338m;
                viewHolderLIZ = C890280YpT.LIZ(parent);
            } else if (i >= 999) {
                DynamicDocument dynamicDocument = this.I;
                if (dynamicDocument != null) {
                    viewHolderLIZ = dynamicDocument.i.LIZ();
                    Intrinsics.checkNotNull(viewHolderLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.business.vh.GenericDynamicCard");
                } else {
                    int i3 = C889980Yoz.s;
                    viewHolderLIZ = C889990Yp0.LIZ(this.H, parent, null, true);
                }
            } else {
                String keyword = getKeyword();
                Intrinsics.checkNotNullExpressionValue(keyword, "getKeyword(...)");
                viewHolderLIZ = C878450YRk.LIZ(parent, keyword, this);
            }
            return viewHolderLIZ;
        } finally {
            C0Z8G.LJIIL(i, "music");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0104  */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r19v0, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object] */
    @Override // X.AbstractC882860YdV, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r19, int r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C890260YpR.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public final void LLLZI(C893560Yul c893560Yul, SearchMusic searchMusic, int i) {
        DynamicCardData dynamicCardData = new DynamicCardData();
        dynamicCardData.setDynamicPatch(searchMusic.dynamicPatch);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("position", Integer.valueOf(i));
        linkedHashMap.put("itemMobParam", c893560Yul.LJJJIL());
        linkedHashMap.put("logPbBean", searchMusic.logPb);
        linkedHashMap.put("search_result_params", this.B);
        c893560Yul.t2(new C893960YvP(dynamicCardData, null, null, linkedHashMap, null, 109), i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C890260YpR(MusicPlayHelper musicPlayHelper, SearchResultParam searchResultParam, ISearchKeywordContract$IKeywordPresenter keywordReader, C0YWK c0ywk, RecyclerView mRecyclerView, Lifecycle lifecycle, DynamicDocument dynamicDocument) {
        super(searchResultParam, keywordReader, c0ywk, SearchLoadMoreRemainsAB.LIZ("music"));
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        Intrinsics.checkNotNullParameter(keywordReader, "keywordReader");
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.G = musicPlayHelper;
        this.H = mRecyclerView;
        this.I = dynamicDocument;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 168));
        this.f2640J = lazy;
        if (musicPlayHelper != null) {
            AbstractC786980UnF observer = (AbstractC786980UnF) lazy.getValue();
            Intrinsics.checkNotNullParameter(observer, "observer");
            musicPlayHelper.b.observeForever(observer, false);
        }
        final C891380YrF c891380YrF = (C891380YrF) this;
        lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0YpS
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                EventBusWrapper.unregister(c891380YrF);
                C890260YpR c890260YpR = c891380YrF;
                MusicPlayHelper musicPlayHelper2 = c890260YpR.G;
                if (musicPlayHelper2 != null) {
                    musicPlayHelper2.rl1((AbstractC786980UnF) c890260YpR.f2640J.getValue());
                }
            }
        });
        this.K = new JediAsyncListDiffer<>(this, new DiffUtil.ItemCallback<SearchMusic>() { // from class: X.0YpU
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(SearchMusic p0, SearchMusic p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(SearchMusic p0, SearchMusic p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return false;
            }
        }, (JediListPrefetcher.Fetcher) null);
        this.L = new C781720Uel();
    }
}
