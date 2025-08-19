package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.MusicAwemeList;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.service.MusicAbilityServiceImpl;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailFeedViewModel;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailViewModel;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kn1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337080kn1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(MDMusic mDMusic, MusicDetailFragmentData musicDetailFragmentData, String str, String str2) {
        String str3;
        if (!TextUtils.isEmpty(str) && !Intrinsics.areEqual(str, "create_group_share") && !Intrinsics.areEqual(str, "chat_merge")) {
            if (Intrinsics.areEqual(str, "share_to_daily")) {
                str3 = "share_to_story";
            } else if (Intrinsics.areEqual(str, "im_friend")) {
                str3 = "chat";
            } else {
                str3 = str;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("music_id", mDMusic.getMid());
            eventMapBuilderNewBuilder.appendParam("platform", str3);
            eventMapBuilderNewBuilder.appendParam("process_id", str2);
            eventMapBuilderNewBuilder.appendParam("share_mode", "normal_share");
            eventMapBuilderNewBuilder.appendParam("from_group_id", musicDetailFragmentData.getAwemeId());
            eventMapBuilderNewBuilder.appendParam("enter_from", "single_song");
            eventMapBuilderNewBuilder.appendParam("is_trends_page", "0");
            TrackerAttributionWrapper.LJFF("share_music", eventMapBuilderNewBuilder.builder(), C1336170klY.LIZIZ(C1336170klY.LIZ(musicDetailFragmentData), "share_music"), "com.ss.android.ugc.aweme.music.utils.MusicDetailShareUtils", "com.ss.android.ugc.aweme.music.utils.MusicDetailShareUtils", "mobShare", "(Lcom/ss/android/ugc/aweme/music/model/Music;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/music/pagedata/MusicDetailFragmentData;)V");
            ShareProxyService.extService().LJJI(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(ViewModelProvider viewModelProvider, Activity activity, final MusicDetailFragmentData pageData, Function0 function0) {
        ViewModelProvider viewModelProvider2;
        final MDMusic mDMusicLJJLIIIJLJLI;
        int i;
        int i2;
        ViewModelProvider viewModelProvider3 = viewModelProvider;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        if (viewModelProvider3 == null) {
            viewModelProvider2 = new ViewModelProvider((ViewModelStoreOwner) activity);
        } else {
            viewModelProvider2 = viewModelProvider3;
        }
        MusicDetail value = ((MusicDetailViewModel) viewModelProvider2.get(MusicDetailViewModel.class)).f.getValue();
        List<Aweme> items = null;
        if (value != null) {
            mDMusicLJJLIIIJLJLI = value.LJJLIIIJLJLI();
        } else {
            mDMusicLJJLIIIJLJLI = null;
        }
        boolean z = true;
        if (mDMusicLJJLIIIJLJLI != null) {
            if (!MusicAbilityServiceImpl.LJ().LIZ(mDMusicLJJLIIIJLJLI.convertToMusicModel(), activity, true)) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("previous_page", "music_hot");
                eventMapBuilderNewBuilder.appendParam("action_type", "share");
                eventMapBuilderNewBuilder.appendParam("music_id", mDMusicLJJLIIIJLJLI.getMid());
                eventMapBuilderNewBuilder.appendParam("enter_from", pageData.getFrom());
                eventMapBuilderNewBuilder.appendParam("not_available_reason", pageData.getMusicUnavailableReason());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("user_music_failed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.utils.MusicDetailShareUtils", "com.ss.android.ugc.aweme.music.utils.MusicDetailShareUtils", "shareMusic", "(Landroidx/lifecycle/ViewModelProvider;Landroid/app/Activity;Lcom/ss/android/ugc/aweme/music/pagedata/MusicDetailFragmentData;Lkotlin/jvm/functions/Function0;)V", "0");
                return;
            }
            MobClickHelper.onEvent(activity, "click_share_button", "music_hot", mDMusicLJJLIIIJLJLI.getMid(), 0L);
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("song_id", mDMusicLJJLIIIJLJLI.getMid());
            eventMapBuilderNewBuilder2.appendParam("enter_from", "single_song");
            eventMapBuilderNewBuilder2.appendParam("process_id", pageData.getProcessId());
            Boolean boolIsPromote = pageData.isPromote();
            if (boolIsPromote != null) {
                i = ObjectExtKt.toInt(boolIsPromote.booleanValue());
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder2.appendParam("is_promote", i);
            Boolean boolIsHighFollow = pageData.isHighFollow();
            if (boolIsHighFollow != null) {
                i2 = ObjectExtKt.toInt(boolIsHighFollow.booleanValue());
            } else {
                i2 = 0;
            }
            eventMapBuilderNewBuilder2.appendParam("is_high_follow", i2);
            if (!TextUtils.isEmpty(pageData.getSearchParams())) {
                eventMapBuilderNewBuilder2.appendParam("search_params", pageData.getSearchParams());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_single_song", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.music.utils.MusicDetailShareUtils", "com.ss.android.ugc.aweme.music.utils.MusicDetailShareUtils", "shareMusic", "(Landroidx/lifecycle/ViewModelProvider;Landroid/app/Activity;Lcom/ss/android/ugc/aweme/music/pagedata/MusicDetailFragmentData;Lkotlin/jvm/functions/Function0;)V", "0");
            EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder3.appendParam("not_available_reason", pageData.getMusicUnavailableReason());
            eventMapBuilderNewBuilder3.appendParam("is_half_screen", C098S.LIZIZ(pageData.isHalfScreen()) ? 1 : 0);
            eventMapBuilderNewBuilder3.appendParam("enter_from", "single_song");
            eventMapBuilderNewBuilder3.appendParam("music_id", mDMusicLJJLIIIJLJLI.getId());
            eventMapBuilderNewBuilder3.appendParam("share_type", "music");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_more_button", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.music.utils.MusicDetailShareUtils", "com.ss.android.ugc.aweme.music.utils.MusicDetailShareUtils", "shareMusic", "(Landroidx/lifecycle/ViewModelProvider;Landroid/app/Activity;Lcom/ss/android/ugc/aweme/music/pagedata/MusicDetailFragmentData;Lkotlin/jvm/functions/Function0;)V", "0");
        }
        if (viewModelProvider3 == null) {
            viewModelProvider3 = new ViewModelProvider((ViewModelStoreOwner) activity);
        }
        MusicAwemeList value2 = ((MusicDetailFeedViewModel) viewModelProvider3.get(MusicDetailFeedViewModel.class)).c.getValue();
        if (value2 != null) {
            items = value2.getItems();
        }
        if (mDMusicLJJLIIIJLJLI != null && mDMusicLJJLIIIJLJLI.getShareInfo() != null) {
            ShareService shareService = ShareProxyService.shareService();
            C1094410eTc c1094410eTc = new C1094410eTc() { // from class: X.0kpF
                @Override // X.C1094410eTc, X.InterfaceC1093650eSO
                public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (ShareUtilImpl.LJJJLIIL().LJIILJJIL(action)) {
                        C1337080kn1.LIZ(mDMusicLJJLIIIJLJLI, pageData, action.key(), pageData.getProcessId());
                    }
                }

                @Override // X.C1094410eTc, X.InterfaceC1093660eSP
                public final void LIZJ(InterfaceC1094210eTI channel, boolean z2, SharePackage sharePackage, Context context) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(context, "context");
                    C1337080kn1.LIZ(mDMusicLJJLIIIJLJLI, pageData, channel.key(), pageData.getProcessId());
                }
            };
            String processId = pageData.getProcessId();
            String awemeId = pageData.getAwemeId();
            if (pageData.getChooseMusicRequest() == null) {
                z = false;
            }
            shareService.shareMusicFromMusicDetailPage(activity, mDMusicLJJLIIIJLJLI, c1094410eTc, items, processId, awemeId, z, new InterfaceC1084240eDD() { // from class: X.0kn2
                @Override // X.InterfaceC1084240eDD
                public final void LIZ(Context context, SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // X.InterfaceC1084240eDD
                public final void LIZIZ(Context context, SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // X.InterfaceC1084240eDD
                public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
                    C1091790ePO.LIZIZ(this, sharePackage, context);
                }

                @Override // X.InterfaceC1084240eDD
                public final void onChannelShare(String channelKey, boolean z2, SharePackage sharePackage, Context context) {
                    Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (!TextUtils.equals(channelKey, "report_music") && !TextUtils.equals(channelKey, "report_music")) {
                        C1337080kn1.LIZ(mDMusicLJJLIIIJLJLI, pageData, channelKey, pageData.getProcessId());
                    }
                }
            }, pageData.getFrom(), function0);
        }
    }
}
