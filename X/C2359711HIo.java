package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.HotSpotPublishCallback;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchMixCreationUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchMixHotSpotBarComposerKt;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.presenter.viewmodel.SearchHotSpotPublishViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailViewModel;
import com.ss.ugc.aweme.creation.album.SearchTagConfig;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HIo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359711HIo implements InterfaceC2359801HIx {
    public static final C2359711HIo LIZIZ = new C2359711HIo();

    @Override // X.InterfaceC2359801HIx
    public final C1HJM LIZIZ() {
        return new C1HJM() { // from class: X.0XkY
            @Override // X.C1HJM
            public final String LIZ(Aweme aweme) {
                Lazy lazy = SearchCardMobHelper.LIZ;
                if (aweme == null) {
                    return null;
                }
                if (C21629519e6.LJJLIIJ(aweme)) {
                    return "aweme_video";
                }
                if (PhotosService.LIZIZ.LJJJ().isSlides(aweme)) {
                    return "image_slides";
                }
                return "aweme_image";
            }
        };
    }

    @Override // X.InterfaceC2359801HIx
    public final C1HJ6 LJIILJJIL() {
        return new C1HJ6() { // from class: X.1HJ1
            @Override // X.C1HJ6
            public final String LIZ(C1HJ5 c1hj5) {
                C2359781HIv c2359781HIv;
                C0ZHL c0zhl;
                Intrinsics.checkNotNullParameter(c1hj5, "<this>");
                if (!(c1hj5 instanceof C2359781HIv) || (c2359781HIv = (C2359781HIv) c1hj5) == null || (c0zhl = c2359781HIv.LIZ) == null) {
                    return null;
                }
                return C897930Z4i.LJIIIIZZ(c0zhl);
            }

            @Override // X.C1HJ6
            public final String LIZIZ(C1HJ5 c1hj5) {
                C2359781HIv c2359781HIv;
                C0ZHL c0zhl;
                Intrinsics.checkNotNullParameter(c1hj5, "<this>");
                if (!(c1hj5 instanceof C2359781HIv) || (c2359781HIv = (C2359781HIv) c1hj5) == null || (c0zhl = c2359781HIv.LIZ) == null) {
                    return null;
                }
                return C897930Z4i.LJ(c0zhl);
            }

            @Override // X.C1HJ6
            public final String LIZJ(C1HJ5 c1hj5) {
                C2359781HIv c2359781HIv;
                C0ZHL c0zhl;
                Intrinsics.checkNotNullParameter(c1hj5, "<this>");
                if (!(c1hj5 instanceof C2359781HIv) || (c2359781HIv = (C2359781HIv) c1hj5) == null || (c0zhl = c2359781HIv.LIZ) == null) {
                    return null;
                }
                return C897930Z4i.LIZLLL(c0zhl);
            }
        };
    }

    @Override // X.InterfaceC2359801HIx
    public final PublishCallback LIZLLL() {
        return new HotSpotPublishCallback();
    }

    @Override // X.InterfaceC2359801HIx
    public final String LJ() {
        return C1215740hdJ.LIZ();
    }

    @Override // X.InterfaceC2359801HIx
    public final void LIZJ(BottomBarConfig bottomBarConfig) {
        C1215740hdJ.LIZJ(bottomBarConfig);
    }

    @Override // X.InterfaceC2359801HIx
    public final boolean LJIILL(Context context) {
        return C870700Xyz.LJIIIIZZ(context);
    }

    @Override // X.InterfaceC2359801HIx
    public final SearchTagConfig LJIIIIZZ(C1344930kzg params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return SearchMixHotSpotBarComposerKt.LIZJ(params);
    }

    @Override // X.InterfaceC2359801HIx
    public final C1HJL LJFF(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new C2359771HIu((C884030YfO) ViewModelProviders.of(activity).get(C884030YfO.class));
    }

    @Override // X.InterfaceC2359801HIx
    public final InterfaceC2359831HJa LJI(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new C1HJ3((SearchHotSpotPublishViewModel) ViewModelProviders.of(activity).get(SearchHotSpotPublishViewModel.class));
    }

    @Override // X.InterfaceC2359801HIx
    public final C1HJW LJII(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
        if (c0z14LIZ == null) {
            return null;
        }
        return new C1HJ0(c0z14LIZ);
    }

    @Override // X.InterfaceC2359801HIx
    public final InterfaceC2248008kd LJIIIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        TopicDetailViewModel topicDetailViewModelLIZ = C900420ZDx.LIZ(activity);
        if (topicDetailViewModelLIZ == null) {
            return null;
        }
        return new C2359821HIz(topicDetailViewModelLIZ);
    }

    @Override // X.InterfaceC2359801HIx
    public final boolean LJIIJJI(FragmentActivity fragmentActivity) {
        BottomBarConfig bottomBarConfigLIZLLL;
        Integer publishOptimize;
        if (fragmentActivity == null || (bottomBarConfigLIZLLL = ((C2359771HIu) LIZIZ.LJFF(fragmentActivity)).LIZLLL()) == null || (publishOptimize = bottomBarConfigLIZLLL.getPublishOptimize()) == null || publishOptimize.intValue() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2359801HIx
    public final boolean LJIILIIL(FragmentActivity fragmentActivity) {
        BottomBarConfig bottomBarConfigLIZLLL;
        Integer publishPageEnable;
        if (fragmentActivity == null || (bottomBarConfigLIZLLL = ((C2359771HIu) LIZIZ.LJFF(fragmentActivity)).LIZLLL()) == null || (publishPageEnable = bottomBarConfigLIZLLL.getPublishPageEnable()) == null || publishPageEnable.intValue() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2359801HIx
    public final void LIZ(Context context, C1344930kzg params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        SearchMixCreationUtils.LIZIZ(context, params);
    }

    @Override // X.InterfaceC2359801HIx
    public final void LJIIJ(Context context, C1344930kzg params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        SearchMixCreationUtils.LIZ(context, params);
    }

    @Override // X.InterfaceC2359801HIx
    public final Object LJIIL(Aweme aweme, Integer num, Boolean bool, Integer num2, SearchCardUiInfo searchCardUiInfo, Data data) {
        SearchMixFeed searchMixFeed = new SearchMixFeed();
        searchMixFeed.setAweme(aweme);
        if (num != null) {
            searchMixFeed.setFeedType(num.intValue());
        }
        if (bool != null) {
            searchMixFeed.setFullSpan(bool.booleanValue());
        }
        if (num2 != null) {
            searchMixFeed.setLayoutType(num2.intValue());
        }
        if (searchCardUiInfo != null) {
            searchMixFeed.setCardUiInfo(searchCardUiInfo);
        }
        if (data != null) {
            searchMixFeed.setData(data);
        }
        return searchMixFeed;
    }
}
