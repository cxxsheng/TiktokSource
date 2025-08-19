package X;

import Y.AObjectS170S0100000_33;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1654920t3f implements InterfaceC1652670t02 {
    public static final /* synthetic */ int n = 0;
    public final VideoViewHolderProducerParams a;
    public final InterfaceC1652900t0P b;
    public BaseFeedPlayerView c;
    public final View d;
    public final InterfaceC2238708j8<C21629419e5> e;
    public final String f;
    public int g;
    public Aweme h;
    public Aweme i;
    public final StoryFeedViewModel j;
    public C1655810t56 k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3549m;

    @Override // X.InterfaceC1652670t02
    public final void LIZ() {
    }

    @Override // X.InterfaceC1652670t02
    public final void LIZIZ(VideoItemParams videoItemParams) {
    }

    @Override // X.InterfaceC1652670t02
    public final boolean LJFF() {
        return true;
    }

    @Override // X.InterfaceC1652670t02
    public final void LJI(C1318760kJT dataCenter, WidgetManager widgetManager) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
    }

    @Override // X.InterfaceC1652670t02
    public final void handlePageResume() {
    }

    @Override // X.InterfaceC1652670t02
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC1652670t02
    public final void openCleanMode(boolean z) {
    }

    @Override // X.InterfaceC1652670t02
    public final Aweme getWrappedOriginalAweme() {
        return this.h;
    }

    @Override // X.InterfaceC1652670t02
    public final void onInstantiateItem() {
        BaseFeedPlayerView baseFeedPlayerView = this.c;
        if (baseFeedPlayerView != null) {
            baseFeedPlayerView.LJIILIIL();
        }
    }

    @Override // X.InterfaceC1652670t02
    public final void doAdaptation() {
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder instanceof BaseFeedViewHolder) {
            ((BaseFeedViewHolder) currentViewHolder).doAdaptation();
        }
    }

    @Override // X.InterfaceC1652670t02
    public final IFeedViewHolder getCurrentViewHolder() {
        BaseFeedPlayerView baseFeedPlayerView = this.c;
        if (baseFeedPlayerView != null) {
            return baseFeedPlayerView.LIZJ();
        }
        return null;
    }

    @Override // X.InterfaceC1652670t02
    public final IFeedPlayerView getFeedPlayerView() {
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            return currentViewHolder.getFeedPlayerView();
        }
        return null;
    }

    @Override // X.InterfaceC1652670t02
    public final void onPause() {
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            currentViewHolder.onPause();
        }
    }

    @Override // X.InterfaceC1652670t02
    public final void onResume() {
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            currentViewHolder.onResume();
        }
    }

    @Override // X.InterfaceC1652670t02
    public final void unBind() {
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            currentViewHolder.unBind();
        }
    }

    public final void LJIIIIZZ() {
        String mixId;
        String authorUid;
        StoryGroupStruct storyGroup;
        MixGroupStruct mixGroupStruct;
        if (!this.f3549m && FamiliarFeedService.INSTANCE.isMixWrappedAweme(this.h)) {
            this.f3549m = true;
            String str = this.f;
            Aweme aweme = this.h;
            String recommendAwemeId = null;
            if (aweme != null) {
                mixId = aweme.getMixId();
            } else {
                mixId = null;
            }
            Aweme aweme2 = this.h;
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            Aweme aweme3 = this.h;
            if (aweme3 != null) {
                storyGroup = aweme3.getStoryGroup();
            } else {
                storyGroup = null;
            }
            if ((storyGroup instanceof MixGroupStruct) && (mixGroupStruct = (MixGroupStruct) storyGroup) != null) {
                recommendAwemeId = mixGroupStruct.getRecommendAwemeId();
            }
            MixEventExportExtensionKt.LJ(str, mixId, authorUid, aweme3, "multi_video", recommendAwemeId, null, null, null, null, null, null, null, 8128);
        }
    }

    @Override // X.InterfaceC1652670t02
    public final void onPageSelected() {
        StoryGroupStruct storyGroup;
        String aid;
        LJIIIIZZ();
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            currentViewHolder.onPageSelected();
        }
        StoryFeedViewModel storyFeedViewModel = this.j;
        Aweme aweme = this.h;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            storyFeedViewModel.f8540O.remove(aid);
        } else {
            storyFeedViewModel.getClass();
        }
        StoryFeedViewModel storyFeedViewModel2 = this.j;
        Aweme aweme2 = this.h;
        int iVq = storyFeedViewModel2.Vq(aweme2);
        String str = "";
        if (aweme2 != null) {
            Integer numValueOf = Integer.valueOf(iVq);
            HashMap<String, Integer> map = storyFeedViewModel2.q;
            String aid2 = aweme2.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            map.put(aid2, numValueOf);
        }
        int iO90 = this.j.o90(this.h);
        if (iO90 <= 0) {
            Aweme aweme3 = this.h;
            if (aweme3 != null && (storyGroup = aweme3.getStoryGroup()) != null) {
                iO90 = storyGroup.getTotal();
            } else {
                iO90 = 0;
            }
        }
        if (!FamiliarFeedService.INSTANCE.isMixWrappedAweme(this.h)) {
            Aweme aweme4 = this.h;
            String strValueOf = String.valueOf(iO90);
            VideoViewHolderProducerParams videoViewHolderProducerParams = this.a;
            String str2 = videoViewHolderProducerParams.LJIIIIZZ;
            String strLJI = videoViewHolderProducerParams.LJI.LJI();
            if (strLJI != null) {
                str = strLJI;
            }
            C1655720t4x.LIZ(aweme4, strValueOf, str2, str);
        }
    }

    @Override // X.InterfaceC1652670t02
    public final void onViewHolderUnSelected() {
        String aid;
        this.f3549m = false;
        StoryFeedViewModel storyFeedViewModel = this.j;
        Aweme aweme = this.h;
        String aid2 = null;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            storyFeedViewModel.f8540O.remove(aid);
        } else {
            storyFeedViewModel.getClass();
        }
        BaseFeedPlayerView baseFeedPlayerView = this.c;
        if (baseFeedPlayerView != null) {
            baseFeedPlayerView.LJJ();
        }
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            currentViewHolder.onViewHolderUnSelected();
        }
        StoryFeedViewModel storyFeedViewModel2 = this.j;
        Aweme aweme2 = this.i;
        int i = this.g;
        Aweme aweme3 = this.h;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        }
        C1655090t3w c1655090t3w = new C1655090t3w(i, aweme2, aid2, false);
        storyFeedViewModel2.getClass();
        storyFeedViewModel2.E.setValue(c1655090t3w);
        StoryFeedViewModel storyFeedViewModel3 = this.j;
        Aweme aweme4 = this.h;
        VideoViewHolderProducerParams videoViewHolderProducerParams = this.a;
        storyFeedViewModel3.LE0(aweme4, videoViewHolderProducerParams.LJIIIIZZ, this.i, videoViewHolderProducerParams.LJI.LJI());
    }

    @Override // X.InterfaceC1652670t02
    public final void bind(Aweme aweme) {
        this.i = aweme;
    }

    @Override // X.InterfaceC1652670t02
    public final void LJ(BaseFeedPlayerView baseFeedPlayerView) {
        Intrinsics.checkNotNullParameter(baseFeedPlayerView, "baseFeedPlayerView");
        this.c = baseFeedPlayerView;
    }

    @Override // X.InterfaceC1652670t02
    public final void enterDislikeMode(boolean z) {
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            currentViewHolder.enterDislikeMode(z);
        }
    }

    @Override // X.InterfaceC1652670t02
    public final IFeedViewHolder getViewHolderByAwemeId(String str) {
        BaseFeedPlayerView baseFeedPlayerView = this.c;
        if (baseFeedPlayerView != null) {
            return baseFeedPlayerView.LJIIJJI(str);
        }
        return null;
    }

    @Override // X.InterfaceC1652670t02
    public final void onHolderPause(int i) {
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            currentViewHolder.onHolderPause(i);
        }
    }

    @Override // X.InterfaceC1652670t02
    public final void onHolderResume(int i) {
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            currentViewHolder.onHolderResume(i);
        }
    }

    @Override // X.InterfaceC1652670t02
    public final void privateFeedSuccess(C1672530tW4 c1672530tW4) {
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            currentViewHolder.privateFeedSuccess(c1672530tW4);
        }
    }

    @Override // X.InterfaceC1652670t02
    public final void LIZLLL(boolean z) {
        BaseFeedViewHolder baseFeedViewHolder;
        if ((getCurrentViewHolder() instanceof BaseFeedViewHolder) && (baseFeedViewHolder = (BaseFeedViewHolder) getCurrentViewHolder()) != null) {
            baseFeedViewHolder.LJIIL(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1652670t02
    public final void LIZJ(Fragment fragment) {
        QArchLiveData<C1075890dzk> qArchLiveData;
        QLiveData<C1075890dzk> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.isAdded()) {
            QViewModelOwner qViewModelOwner = (QViewModelOwner) fragment;
            ViewModelProviders.of(fragment, qViewModelOwner.getFactory()).get(FeedItemFragmentVM.class);
            this.k = (C1655810t56) ViewModelProviders.of(fragment, qViewModelOwner.getFactory()).get(C1655810t56.class);
            if (!this.l) {
                this.l = true;
                C1655810t56 c1655810t56 = this.k;
                if (c1655810t56 != null && (qLiveData = c1655810t56.b) != null) {
                    qLiveData.observe(fragment, new AObjectS170S0100000_33(this, 51));
                }
                C1655810t56 c1655810t562 = this.k;
                if (c1655810t562 != null && (qArchLiveData = c1655810t562.s) != null) {
                    qArchLiveData.observe(fragment, new AObjectS170S0100000_33(this, 52));
                }
            }
        }
    }

    @Override // X.InterfaceC1652670t02
    public final void onViewHolderSelected(int i) {
        String aid;
        LJIIIIZZ();
        StoryFeedViewModel storyFeedViewModel = this.j;
        Aweme aweme = this.h;
        String aid2 = null;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            storyFeedViewModel.f8540O.remove(aid);
        } else {
            storyFeedViewModel.getClass();
        }
        BaseFeedPlayerView baseFeedPlayerView = this.c;
        if (baseFeedPlayerView != null) {
            baseFeedPlayerView.LJIL(i);
        }
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            currentViewHolder.onViewHolderSelected(i);
        }
        StoryFeedViewModel storyFeedViewModel2 = this.j;
        Aweme aweme2 = this.h;
        if (C1657850t8O.LIZJ(storyFeedViewModel2.i) == 5 && aweme2 != null) {
            storyFeedViewModel2.v.add(aweme2);
        }
        StoryFeedViewModel storyFeedViewModel3 = this.j;
        Aweme aweme3 = this.i;
        int i2 = this.g;
        Aweme aweme4 = this.h;
        if (aweme4 != null) {
            aid2 = aweme4.getAid();
        }
        C1655090t3w c1655090t3w = new C1655090t3w(i2, aweme3, aid2, true);
        storyFeedViewModel3.getClass();
        storyFeedViewModel3.E.setValue(c1655090t3w);
    }

    public final void LJII(C1075890dzk c1075890dzk) {
        String str;
        C1655110t3y c1655110t3y;
        String aid;
        String aid2;
        InterfaceC1652900t0P interfaceC1652900t0P;
        String aid3 = null;
        Object obj = null;
        if (c1075890dzk == null || (str = c1075890dzk.LIZ) == null) {
            return;
        }
        switch (str.hashCode()) {
            case -1335290789:
                if (!str.equals("on_total_count_change")) {
                    return;
                }
                if (c1075890dzk != null) {
                    obj = c1075890dzk.LIZIZ;
                }
                if (!(obj instanceof C1387970m76)) {
                    return;
                } else {
                    return;
                }
            case -385234319:
                if (!str.equals("simulate_video_status")) {
                    return;
                }
                break;
            case 350216171:
                if (!str.equals("on_page_selected") || c1075890dzk == null) {
                    return;
                }
                Object obj2 = c1075890dzk.LIZIZ;
                if (!(obj2 instanceof C1655110t3y) || (c1655110t3y = (C1655110t3y) obj2) == null) {
                    return;
                }
                Aweme aweme = c1655110t3y.LIZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (!TextUtils.isEmpty(aid)) {
                    Aweme aweme2 = this.i;
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    Aweme aweme3 = c1655110t3y.LIZ;
                    if (aweme3 != null) {
                        aid3 = aweme3.getAid();
                    }
                    if (!TextUtils.equals(aid2, aid3) && (interfaceC1652900t0P = this.b) != null) {
                        interfaceC1652900t0P.LIZ(new C1652890t0O(c1655110t3y.LIZ));
                    }
                }
                this.e.onInternalEvent(new C21629419e5(55, c1075890dzk));
                return;
            case 393406760:
                if (!str.equals("on_skip_click") || c1075890dzk == null) {
                    return;
                }
                this.e.onInternalEvent(new C21629419e5(55, c1075890dzk));
                return;
            case 1734994354:
                if (!str.equals("key_close_photos_safety_check")) {
                    return;
                }
                break;
            default:
                return;
        }
        if (c1075890dzk == null) {
            return;
        }
        this.e.onInternalEvent(new C21629419e5(55, c1075890dzk));
    }

    public AbstractC1654920t3f(VideoViewHolderProducerParams params, InterfaceC1652900t0P interfaceC1652900t0P) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.b = interfaceC1652900t0P;
        View view = params.LIZ;
        this.d = view;
        Intrinsics.checkNotNullExpressionValue(view.getContext(), "getContext(...)");
        this.e = params.LIZJ;
        String str = params.LJIIIIZZ;
        this.f = str;
        Fragment fragment = params.LJ;
        this.j = C1657850t8O.LIZ(fragment, fragment, str);
    }

    @Override // X.InterfaceC1652670t02
    public final void bind(Aweme aweme, int i) {
        String aid;
        if (aweme == null) {
            return;
        }
        this.g = i;
        this.h = aweme;
        BaseFeedPlayerView baseFeedPlayerView = this.c;
        if (baseFeedPlayerView != null) {
            baseFeedPlayerView.LIZIZ(aweme, i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" bind  wrappedAweme ");
        Aweme aweme2 = this.h;
        Aweme aweme3 = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" position ");
        sb.append(i);
        StringBuilderCache.release(sb);
        Aweme awemeSw = this.j.sw(aweme);
        if (awemeSw != null) {
            awemeSw.setStoryGroup(null);
            aweme3 = awemeSw;
        }
        this.i = aweme3;
        InterfaceC1652900t0P interfaceC1652900t0P = this.b;
        if (interfaceC1652900t0P != null) {
            interfaceC1652900t0P.LIZ(new C1652890t0O(aweme3));
        }
    }
}
