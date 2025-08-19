package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.service.ISearchMusicDependService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicExtraInfo;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicViewHandler;
import com.ss.android.ugc.aweme.search.music.choose.bullet.SearchMusicBulletPlayerHelper;
import com.ss.android.ugc.aweme.search.music.choose.mob.SearchChooseVideoResultShowTestEvent;
import com.ss.android.ugc.aweme.search.music.video.SearchMusicMultiVideoSubHolder;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yhv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885600Yhv implements InterfaceC1344570kz6, C0Y11 {
    public final Fragment a;
    public SearchChooseMusicFragment b;
    public C0JY2 d;
    public final SearchChooseMusicViewHandler f;
    public SearchChooseMusicExtraInfo g;
    public final Set<C0Y92> c = new LinkedHashSet();
    public final C873610Y8u e = C873640Y8x.LIZ;

    @Override // X.C0Y11
    public final void jb() {
    }

    @Override // X.InterfaceC1344570kz6
    public final void LIZIZ() {
        this.e.getClass();
        this.e.LIZIZ(null, null, null, null);
    }

    @Override // X.InterfaceC1344570kz6
    public final void onPause() {
        C873610Y8u c873610Y8u = this.e;
        if (c873610Y8u.LJ) {
            c873610Y8u.LJ = false;
        } else {
            this.e.LIZIZ(null, null, null, null);
        }
        SearchChooseMusicViewHandler searchChooseMusicViewHandler = this.f;
        searchChooseMusicViewHandler.LJFF(true);
        EventBusWrapper.unregister(searchChooseMusicViewHandler);
    }

    @Override // X.InterfaceC1344570kz6
    public final void onResume() {
        if (!CollectionUtils.isEmpty(this.c)) {
            Iterator<C0Y92> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().onResume();
            }
        }
        SearchChooseMusicViewHandler searchChooseMusicViewHandler = this.f;
        searchChooseMusicViewHandler.getClass();
        EventBusWrapper.register(searchChooseMusicViewHandler);
    }

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        C0YZY.LIZ.LIZ(aweme);
    }

    @Override // X.InterfaceC1344570kz6
    public final void LIZ(FrameLayout frameLayout) {
        C1196550h8M c1196550h8M = C1196550h8M.a;
        Intrinsics.checkNotNull(frameLayout);
        ISearchFeelGoodUtils.DefaultImpls.removeFeelGoodEntrance$default(c1196550h8M, frameLayout, null, 2, null);
    }

    @Override // X.InterfaceC1344570kz6
    public final void LJI(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C0Y92) {
            this.c.remove(holder);
        }
    }

    public C885600Yhv(Fragment fragment) {
        this.a = fragment;
        this.f = new SearchChooseMusicViewHandler(fragment, this);
    }

    @Override // X.InterfaceC1344570kz6
    public final void LIZJ(C0JY2 musicActionHelper) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(musicActionHelper, "musicActionHelper");
        this.d = musicActionHelper;
        this.f.LJIIIIZZ = musicActionHelper;
        Fragment fragment = this.a;
        if (fragment != null && (activity = fragment.getActivity()) != null && (musicActionHelper instanceof C0ZGG)) {
            SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelper = (SearchMusicBulletPlayerHelper) IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getViewModelProviderCompat(activity).get(SearchMusicBulletPlayerHelper.class);
            searchMusicBulletPlayerHelper.i = (C0ZGG) musicActionHelper;
            searchMusicBulletPlayerHelper.j = this;
        }
    }

    @Override // X.InterfaceC1344570kz6
    public final void LJ(boolean z) {
        MutableLiveData<Integer> mutableLiveData;
        int i;
        SearchChooseMusicViewHandler searchChooseMusicViewHandler = this.f;
        SearchStateViewModel searchStateViewModel = (SearchStateViewModel) searchChooseMusicViewHandler.LJIIJJI.getValue();
        if (searchStateViewModel != null && (mutableLiveData = searchStateViewModel.searchState) != null) {
            if (z) {
                i = 2;
            } else {
                i = 3;
            }
            mutableLiveData.setValue(Integer.valueOf(i));
        }
        if (!z) {
            searchChooseMusicViewHandler.LJFF(false);
            LIZIZ();
        }
    }

    @Override // X.InterfaceC1344570kz6
    public final void LJFF(RecyclerView.ViewHolder holder) {
        String docId;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C0Y92) {
            this.c.add(holder);
            SearchMusicMultiVideoSubHolder searchMusicMultiVideoSubHolder = (SearchMusicMultiVideoSubHolder) ((C0Y92) holder).q.getValue();
            ItemMobParam itemMobParam = ((C873550Y8o) searchMusicMultiVideoSubHolder.n.getValue()).k;
            if (itemMobParam == null) {
                ItemMobParam.LJLIL.getClass();
                itemMobParam = new ItemMobParam();
            }
            SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(itemMobParam);
            searchResultShowMobEventLIZJ.LJZ("music_with_video");
            MusicModel musicModel = searchMusicMultiVideoSubHolder.l;
            String docId2 = null;
            if (musicModel != null) {
                docId = musicModel.getDocId();
            } else {
                docId = null;
            }
            searchResultShowMobEventLIZJ.LJLI(docId);
            searchResultShowMobEventLIZJ.LJJI("direction", "horizontal");
            Intrinsics.checkNotNull(searchResultShowMobEventLIZJ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
            searchResultShowMobEventLIZJ.post();
            ItemMobParam itemMobParam2 = ((C873550Y8o) searchMusicMultiVideoSubHolder.n.getValue()).k;
            if (itemMobParam2 == null) {
                ItemMobParam.LJLIL.getClass();
                itemMobParam2 = new ItemMobParam();
            }
            SearchChooseVideoResultShowTestEvent searchChooseVideoResultShowTestEventLIZ = C862690Xm4.LIZ(itemMobParam2);
            searchChooseVideoResultShowTestEventLIZ.LJZ("music_with_video");
            MusicModel musicModel2 = searchMusicMultiVideoSubHolder.l;
            if (musicModel2 != null) {
                docId2 = musicModel2.getDocId();
            }
            searchChooseVideoResultShowTestEventLIZ.LJLI(docId2);
            searchChooseVideoResultShowTestEventLIZ.post();
        }
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.0YpJ] */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.0YP5] */
    @Override // X.InterfaceC1344570kz6
    public final RecyclerView.ViewHolder LJII(ViewGroup parent, int i, final RecyclerView recyclerView, final RecyclerView.Adapter<RecyclerView.ViewHolder> adapter) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (i == 769) {
            ?? r11 = new InterfaceC885690Yi4() { // from class: X.0YpJ
                @Override // X.InterfaceC885690Yi4
                public final String LIZ() {
                    SearchChooseMusicFragment searchChooseMusicFragment = this.LIZ.b;
                    if (searchChooseMusicFragment != null) {
                        return searchChooseMusicFragment.d.e.LIZ;
                    }
                    return null;
                }
            };
            int i2 = C0Y92.r;
            return new C0Y92(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d30db, parent), new InterfaceC872300Y3t() { // from class: X.0YP5
                @Override // X.InterfaceC872300Y3t
                public final String getIdentifier() {
                    return "music";
                }

                @Override // X.InterfaceC872300Y3t
                public final Object getAdapter() {
                    return adapter;
                }

                @Override // X.InterfaceC872300Y3t
                public final Fragment getContainerFragment() {
                    return this.a.a;
                }

                @Override // X.InterfaceC872300Y3t
                public final boolean isActive() {
                    Fragment fragment = this.a.a;
                    if (fragment != null && !fragment.isDetached()) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC872300Y3t
                public final boolean M() {
                    Fragment fragment = this.a.a;
                    if (fragment != null && fragment.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED && this.a.a.getUserVisibleHint()) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC872300Y3t
                public final Context getContext() {
                    FragmentActivity activity;
                    Fragment fragment = this.a.a;
                    if (fragment != null && (activity = fragment.getActivity()) != null) {
                        return activity;
                    }
                    Context context = recyclerView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    return context;
                }
            }, this, this.d, this.e, r11);
        }
        SearchChooseMusicViewHandler searchChooseMusicViewHandler = this.f;
        searchChooseMusicViewHandler.getClass();
        if (i != 514) {
            C0ZGG c0zgg = null;
            if (i != 768) {
                return null;
            }
            int i3 = C0ZGV.I;
            IMusicExternalService iMusicExternalService = searchChooseMusicViewHandler.LIZJ;
            ICollectMusicManager iCollectMusicManager = searchChooseMusicViewHandler.LIZLLL;
            ISearchMusicDependService iSearchMusicDependService = searchChooseMusicViewHandler.LJ;
            C0JY2 c0jy2 = searchChooseMusicViewHandler.LJIIIIZZ;
            if (c0jy2 instanceof C0ZGG) {
                c0zgg = (C0ZGG) c0jy2;
            }
            return new C0ZGV(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3038, parent), iMusicExternalService, iCollectMusicManager, iSearchMusicDependService, c0zgg);
        }
        int i4 = C885640Yhz.b;
        C0ZG4 c0zg4 = searchChooseMusicViewHandler.LJII;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C885640Yhz(new C885610Yhw(context), c0zg4);
    }

    @Override // X.InterfaceC1344570kz6
    public final void LJIIIZ(boolean z, final String str, final String str2, final FrameLayout frameLayout, final Fragment fragment) {
        LIZ(frameLayout);
        if (!z) {
            return;
        }
        C1196550h8M c1196550h8M = C1196550h8M.a;
        Intrinsics.checkNotNull(fragment);
        c1196550h8M.LJIJJ(1, fragment, new InterfaceC970420bFd() { // from class: X.0Z6x
            @Override // X.InterfaceC970420bFd
            public final void LIZ(boolean z2, String str3, int i, C970430bFe c970430bFe) {
                if (z2 && str3 != null) {
                    C1196550h8M c1196550h8M2 = C1196550h8M.a;
                    LifecycleOwner lifecycleOwner = fragment;
                    FrameLayout frameLayout2 = frameLayout;
                    Intrinsics.checkNotNull(frameLayout2);
                    ISearchFeelGoodUtils.DefaultImpls.showFeelGoodView$default(c1196550h8M2, lifecycleOwner, frameLayout2, new FeelGoodEntranceParams(1, str3, "search_video_music", i, str, str2, null, 0, 0L, 0L, null, null, null, null, null, null, null, null, 524160), null, null, 24, null);
                }
            }
        }, null, "search_video_music", null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1344570kz6
    public final void LIZLLL(RecyclerView.ViewHolder viewHolder, int i, Object obj, boolean z, ItemMobParam itemMobParam) {
        MusicModel musicModel;
        InterfaceC885650Yi0 interfaceC885650Yi0;
        QueryCorrectInfo queryCorrectInfo;
        C885640Yhz c885640Yhz;
        C885610Yhw c885610Yhw;
        MusicModel musicModel2;
        C0Y92 c0y92;
        String strLIZ;
        String str = "";
        if (i == 769) {
            if ((obj instanceof MusicModel) && (musicModel2 = (MusicModel) obj) != null && (viewHolder instanceof C0Y92) && (c0y92 = (C0Y92) viewHolder) != null) {
                Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
                if (musicModel2.getAwemeList() != null) {
                    musicModel2.getDocId();
                    c0y92.o.getPaint().setFakeBoldText(true);
                    int i2 = 0;
                    if (C873630Y8w.LIZ == 3) {
                        TextView textView = c0y92.o;
                        Context context = c0y92.getContext();
                        Object[] objArr = new Object[1];
                        InterfaceC885690Yi4 interfaceC885690Yi4 = c0y92.f2547m;
                        if (interfaceC885690Yi4 != null) {
                            strLIZ = interfaceC885690Yi4.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        objArr[0] = strLIZ;
                        textView.setText(context.getString(R.string.__res_0x7f1160b9, objArr));
                    } else {
                        TextView textView2 = c0y92.o;
                        String title = musicModel2.getTitle();
                        if (title == null) {
                            title = c0y92.getContext().getString(R.string.__res_0x7f11793a);
                            Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
                        }
                        textView2.setText(title);
                    }
                    SearchMusicMultiVideoSubHolder searchMusicMultiVideoSubHolder = (SearchMusicMultiVideoSubHolder) c0y92.q.getValue();
                    searchMusicMultiVideoSubHolder.getClass();
                    List<Aweme> awemeList = musicModel2.getAwemeList();
                    if (awemeList == null) {
                        awemeList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    searchMusicMultiVideoSubHolder.LJIJI(awemeList);
                    C873550Y8o c873550Y8o = (C873550Y8o) searchMusicMultiVideoSubHolder.n.getValue();
                    c873550Y8o.getClass();
                    String docId = musicModel2.getDocId();
                    if (docId != null) {
                        str = docId;
                    }
                    c873550Y8o.j = str;
                    List<Aweme> value = musicModel2.getAwemeList();
                    if (value == null) {
                        value = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Intrinsics.checkNotNullParameter(value, "value");
                    c873550Y8o.c = value;
                    c873550Y8o.notifyDataSetChanged();
                    c873550Y8o.i = null;
                    c873550Y8o.k = itemMobParam;
                    List<? extends Aweme> list = searchMusicMultiVideoSubHolder.f;
                    Intrinsics.checkNotNull(list);
                    searchMusicMultiVideoSubHolder.LJIIJJI(list, (RecyclerView.Adapter) searchMusicMultiVideoSubHolder.n.getValue(), itemMobParam, false);
                    searchMusicMultiVideoSubHolder.l = musicModel2;
                    ScrollToOpenLayout scrollToOpenLayout = searchMusicMultiVideoSubHolder.a.c;
                    if (scrollToOpenLayout != null) {
                        scrollToOpenLayout.setOnScrollToEndListener(null);
                    }
                    ScrollToOpenLayout scrollToOpenLayout2 = searchMusicMultiVideoSubHolder.a.c;
                    if (scrollToOpenLayout2 != null) {
                        scrollToOpenLayout2.setEnable(false);
                    }
                    Object value2 = c0y92.q.getValue();
                    c0y92.getAdapterPosition();
                    value2.getClass();
                    View view = c0y92.p;
                    if (c0y92.getAdapterPosition() <= 0 || z) {
                        i2 = 8;
                    }
                    view.setVisibility(i2);
                    return;
                }
                return;
            }
            return;
        }
        SearchChooseMusicViewHandler searchChooseMusicViewHandler = this.f;
        searchChooseMusicViewHandler.getClass();
        if (i == 514) {
            if (!(obj instanceof QueryCorrectInfo) || (queryCorrectInfo = (QueryCorrectInfo) obj) == null || !(viewHolder instanceof C885640Yhz) || (c885640Yhz = (C885640Yhz) viewHolder) == null) {
                return;
            }
            String str2 = searchChooseMusicViewHandler.LJI;
            if (str2 != null) {
                str = str2;
            }
            View view2 = c885640Yhz.itemView;
            if (!(view2 instanceof C885610Yhw) || (c885610Yhw = (C885610Yhw) view2) == null) {
                return;
            }
            c885610Yhw.LIZIZ(queryCorrectInfo, str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c885610Yhw.getContext(), R.color.__res_0x7f061430), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c885610Yhw.getContext(), R.color.__res_0x7f061431), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c885610Yhw.getContext(), R.color.__res_0x7f061432), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c885610Yhw.getContext(), R.color.TextReverse3), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c885610Yhw.getContext(), R.color.TextReverse3));
            c885610Yhw.setClickListener(c885640Yhz.a);
            return;
        }
        if (!(obj instanceof MusicModel) || (musicModel = (MusicModel) obj) == null || !(viewHolder instanceof InterfaceC885650Yi0) || (interfaceC885650Yi0 = (InterfaceC885650Yi0) viewHolder) == null) {
            return;
        }
        interfaceC885650Yi0.z1(musicModel, itemMobParam);
    }
}
