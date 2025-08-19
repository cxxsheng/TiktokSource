package X;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.experiment.InterceptCommercialEntrance;
import com.ss.android.ugc.aweme.experiment.InterceptHubbleEntrance;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.experiments.CloseFriendsStoryDouPlusExperiment;
import com.ss.android.ugc.aweme.familiar.feed.experiments.FamiliarStorySharePanelDouPlusHideExperiment;
import com.ss.android.ugc.aweme.familiar.feed.experiments.FamiliarStorySharePanelExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMSharePanelInterceptorExp;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0eLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1089460eLd {
    public static final List<InterfaceC1089750eM6> LIZ;

    static {
        List<InterfaceC1089750eM6> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1089750eM6() { // from class: X.0eLz
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.DUET.getFunctionKey());

            @Override // X.InterfaceC1089750eM6
            public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                Intrinsics.checkNotNullParameter(functionList, "functionList");
                List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                C1089460eLd.LIZJ(functionList, this.LIZ);
            }

            @Override // X.InterfaceC1089750eM6
            public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                if (!FamiliarStorySharePanelExperiment.LIZ() || !aweme.isStory() || C21629519e6.LJJJJLL(aweme)) {
                    return false;
                }
                return true;
            }
        }, new InterfaceC1089750eM6() { // from class: X.0eLP
            public final List<String> LIZ;

            {
                ArrayList arrayList = new ArrayList();
                if (FamiliarStorySharePanelExperiment.LIZ()) {
                    arrayList.add(ShareFunctionKey.DUET.getFunctionKey());
                    arrayList.add(ShareFunctionKey.ANALYSIS.getFunctionKey());
                    arrayList.add(ShareFunctionKey.PLAY_REMOTE.getFunctionKey());
                    arrayList.add(ShareFunctionKey.TOP.getFunctionKey());
                }
                if (FamiliarStorySharePanelDouPlusHideExperiment.LIZ()) {
                    arrayList.add(ShareFunctionKey.DOU_PLUS.getFunctionKey());
                }
                this.LIZ = arrayList;
            }

            @Override // X.InterfaceC1089750eM6
            public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                Intrinsics.checkNotNullParameter(functionList, "functionList");
                List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                C1089460eLd.LIZJ(functionList, this.LIZ);
            }

            @Override // X.InterfaceC1089750eM6
            public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                if ((!FamiliarStorySharePanelDouPlusHideExperiment.LIZ() && !FamiliarStorySharePanelExperiment.LIZ()) || !aweme.isStory() || !C21629519e6.LJJJJLL(aweme)) {
                    return false;
                }
                return true;
            }
        }, new InterfaceC1089750eM6() { // from class: X.0eLr
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.DUET.getFunctionKey(), ShareFunctionKey.PLAY_REMOTE.getFunctionKey(), ShareFunctionKey.MORE.getFunctionKey(), ShareFunctionKey.DOWNLOAD.getFunctionKey(), ShareFunctionKey.SHARE_TO_STORY.getFunctionKey(), ShareFunctionKey.TOUTIAO.getFunctionKey(), ShareFunctionKey.LIVE_PHOTO.getFunctionKey());

            @Override // X.InterfaceC1089750eM6
            public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                Intrinsics.checkNotNullParameter(functionList, "functionList");
                List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                C1089460eLd.LIZJ(functionList, this.LIZ);
            }

            @Override // X.InterfaceC1089750eM6
            public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                return C2272281Dq3.LIZIZ.LIZJ(aweme);
            }
        }, new InterfaceC1089750eM6() { // from class: X.0eLQ
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.DOU_PLUS.getFunctionKey(), ShareFunctionKey.DOU_SHOP.getFunctionKey(), ShareFunctionKey.LOCAL_PROMOTION.getFunctionKey(), ShareFunctionKey.LIVE_PHOTO.getFunctionKey(), ShareFunctionKey.TOUTIAO.getFunctionKey());

            @Override // X.InterfaceC1089750eM6
            public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                Intrinsics.checkNotNullParameter(functionList, "functionList");
                List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                C1089460eLd.LIZJ(functionList, this.LIZ);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Boolean] */
            @Override // X.InterfaceC1089750eM6
            public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                if (((Boolean) InterceptHubbleEntrance.LIZ.getValue()).booleanValue()) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Boolean.FALSE;
                    }
                    if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }, new InterfaceC1089750eM6() { // from class: X.0eLx
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.CREATE_GROUP.getFunctionKey());

            @Override // X.InterfaceC1089750eM6
            public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                Intrinsics.checkNotNullParameter(functionList, "functionList");
                List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                C1089460eLd.LIZJ(functionList, this.LIZ);
            }

            @Override // X.InterfaceC1089750eM6
            public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
                if (iIMServiceLJIILLIIL != null && iIMServiceLJIILLIIL.isImReduction()) {
                    return true;
                }
                return false;
            }
        }, new InterfaceC1089750eM6() { // from class: X.0eLR
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.DOU_PLUS.getFunctionKey(), ShareFunctionKey.TOUTIAO.getFunctionKey(), ShareFunctionKey.LOCAL_PROMOTION.getFunctionKey(), ShareFunctionKey.DOU_SHOP.getFunctionKey());

            @Override // X.InterfaceC1089750eM6
            public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                Intrinsics.checkNotNullParameter(functionList, "functionList");
                List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                C1089460eLd.LIZJ(functionList, this.LIZ);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Boolean] */
            @Override // X.InterfaceC1089750eM6
            public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                if (((Boolean) InterceptCommercialEntrance.LIZ.getValue()).booleanValue()) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Boolean.FALSE;
                    }
                    if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }, new InterfaceC1089750eM6() { // from class: X.0eLZ
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.SHARE_TO_STORY.getFunctionKey(), ShareFunctionKey.DUET.getFunctionKey(), ShareFunctionKey.REEDIT.getFunctionKey(), ShareFunctionKey.REUSE_STICKER.getFunctionKey(), ShareFunctionKey.LIVE_PHOTO.getFunctionKey());

            @Override // X.InterfaceC1089750eM6
            public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                Intrinsics.checkNotNullParameter(functionList, "functionList");
                List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                C1089460eLd.LIZJ(functionList, this.LIZ);
            }

            @Override // X.InterfaceC1089750eM6
            public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                return !AvOutsideServiceImpl.LIZ().publishService().appSupportPublish();
            }
        }, new InterfaceC1089750eM6() { // from class: X.0eLt
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.RECOMMEND_FRIEND.getFunctionKey(), ShareFunctionKey.SHARE_TO_STORY.getFunctionKey(), ShareFunctionKey.COPY_LINK.getFunctionKey(), ShareFunctionKey.CHAT_MERGE.getFunctionKey(), ShareFunctionKey.CREATE_GROUP.getFunctionKey(), ShareFunctionKey.DOU_PLUS.getFunctionKey(), ShareFunctionKey.DISLIKE.getFunctionKey(), ShareFunctionKey.VIDEO_FEEDBACK.getFunctionKey());

            @Override // X.InterfaceC1089750eM6
            public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                Intrinsics.checkNotNullParameter(functionList, "functionList");
                List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                C1089460eLd.LIZLLL(functionList, this.LIZ);
            }

            @Override // X.InterfaceC1089750eM6
            public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                if (MusicCardExtKt.LIZIZ(aweme)) {
                    return true;
                }
                return false;
            }
        }, new InterfaceC1089750eM6() { // from class: X.0eLs
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.DUET.getFunctionKey(), ShareFunctionKey.PLAY_REMOTE.getFunctionKey(), ShareFunctionKey.DOWNLOAD.getFunctionKey(), ShareFunctionKey.MORE.getFunctionKey(), ShareFunctionKey.LARK.getFunctionKey(), ShareFunctionKey.SHARE_TO_STORY.getFunctionKey(), ShareFunctionKey.TOUTIAO.getFunctionKey(), ShareFunctionKey.LIVE_PHOTO.getFunctionKey());

            @Override // X.InterfaceC1089750eM6
            public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                Intrinsics.checkNotNullParameter(functionList, "functionList");
                List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                C1089460eLd.LIZJ(functionList, this.LIZ);
            }

            @Override // X.InterfaceC1089750eM6
            public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                return C21629519e6.LJJLIIIJLLLLLLLZ(aweme);
            }
        });
        if (((Boolean) IMSharePanelInterceptorExp.LIZ.getValue()).booleanValue()) {
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLu
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.CHAT_MERGE.getFunctionKey(), ShareFunctionKey.CREATE_GROUP.getFunctionKey(), ShareFunctionKey.PLAY_REMOTE.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZJ(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    return AccountProxyService.userService().getCurUser().isOverseaNewUser();
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLo
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.PERMISSION.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZJ(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    MomentService momentService = MomentService.INSTANCE;
                    momentService.LJJJI().LIZIZ();
                    if (!C21629519e6.LJIJI(aweme) || momentService.LJJJJZI(aweme)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLe
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.DOWNLOAD.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZJ(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Integer momentStoryMerge;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    MomentService.INSTANCE.LJJJI().LIZIZ();
                    SocialFamiliarSettingData socialFamiliarSettingData = C2264311DdC.LIZIZ.LJIIJJI().get();
                    if ((socialFamiliarSettingData != null && (momentStoryMerge = socialFamiliarSettingData.getMomentStoryMerge()) != null && momentStoryMerge.intValue() == 1) || (!C21629519e6.LJIJJ(aweme) && !C21629519e6.LJIJ(aweme) && !C21629519e6.LJJLIIIJILLIZJL(aweme) && !C21629519e6.LJJLIIIJ(aweme))) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLf
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.CHAT_MERGE.getFunctionKey(), ShareFunctionKey.DELETE.getFunctionKey(), ShareFunctionKey.DISLIKE.getFunctionKey(), ShareFunctionKey.REPORT.getFunctionKey(), ShareFunctionKey.DOWNLOAD.getFunctionKey(), ShareFunctionKey.PERMISSION.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    MomentService.INSTANCE.LJJJI().LIZIZ();
                    if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZJ() || !C21629519e6.LJIJI(aweme)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLW
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.SHARE_TO_STORY.getFunctionKey(), ShareFunctionKey.CREATE_GROUP.getFunctionKey(), ShareFunctionKey.PLAY_REMOTE.getFunctionKey(), ShareFunctionKey.DELETE.getFunctionKey(), ShareFunctionKey.REPORT.getFunctionKey(), ShareFunctionKey.PERMISSION.getFunctionKey(), ShareFunctionKey.REEDIT.getFunctionKey(), ShareFunctionKey.DOWNLOAD.getFunctionKey(), ShareFunctionKey.COPY_LINK.getFunctionKey(), ShareFunctionKey.LIVE_PHOTO.getFunctionKey(), ShareFunctionKey.DUET.getFunctionKey(), ShareFunctionKey.CHAT_MERGE.getFunctionKey(), ShareFunctionKey.TOP.getFunctionKey(), ShareFunctionKey.WEXIN.getFunctionKey(), ShareFunctionKey.WEXIN_MOMENTS.getFunctionKey(), ShareFunctionKey.WEIBO.getFunctionKey(), ShareFunctionKey.QQ.getFunctionKey(), ShareFunctionKey.QQ_ZONE.getFunctionKey(), ShareFunctionKey.TOUTIAO.getFunctionKey(), ShareFunctionKey.LARK.getFunctionKey(), ShareFunctionKey.DOU_PLUS.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ) || !CloseFriendsStoryDouPlusExperiment.LIZ() || !aweme.isStory() || !PrivacyPermissionService.LIZIZ.LJJIJIL(aweme) || !C21629519e6.LJJJJLL(aweme)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLn
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.CHAT_MERGE.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZJ(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    SharePackage sharePackage = shareConfig.LIZIZ;
                    if (sharePackage == null || !ShareFeedImpl.LJJI().LJIJJ(sharePackage)) {
                        return false;
                    }
                    Bundle extras = sharePackage.getExtras();
                    if (extras != null && extras.getBoolean("use_new_style_landscape_share_panel")) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLq
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.SHARE_TO_STORY.getFunctionKey(), ShareFunctionKey.CHAT_MERGE.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    SharePackage sharePackage;
                    Bundle extras;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ) || (sharePackage = shareConfig.LIZIZ) == null || (extras = sharePackage.getExtras()) == null || !extras.getBoolean("is_dsp", false)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLY
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.ANALYSIS.getFunctionKey(), ShareFunctionKey.REWARD.getFunctionKey(), ShareFunctionKey.LIVE_PHOTO.getFunctionKey(), ShareFunctionKey.TOUTIAO.getFunctionKey(), ShareFunctionKey.LARK.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZJ(functionList, this.LIZ);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Boolean.FALSE;
                    }
                    return ((Boolean) callScope.getCallResult().value).booleanValue();
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLX
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.WEXIN_MOMENTS.getFunctionKey(), ShareFunctionKey.WEXIN.getFunctionKey(), ShareFunctionKey.QQ_ZONE.getFunctionKey(), ShareFunctionKey.QQ.getFunctionKey(), ShareFunctionKey.TOUTIAO.getFunctionKey(), ShareFunctionKey.WEIBO.getFunctionKey(), ShareFunctionKey.LARK.getFunctionKey(), ShareFunctionKey.COPY_LINK.getFunctionKey(), ShareFunctionKey.REPORT.getFunctionKey(), ShareFunctionKey.CHAT_MERGE.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    String string;
                    Bundle extras;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    SharePackage sharePackage = shareConfig.LIZIZ;
                    if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                        string = extras.getString(ExtraKey.enterFrom.getValue(), "");
                    } else {
                        string = null;
                    }
                    return Intrinsics.areEqual(string, "knowledge_player");
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLk
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.PLAY_REMOTE.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZJ(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    FragmentActivity activity;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    InterfaceC1668290tPE interfaceC1668290tPELJII = FeedLiveShareServiceImpl.LJIIL().LJII();
                    Fragment fragment = shareConfig.LJJIFFI;
                    if (fragment != null) {
                        activity = fragment.getActivity();
                    } else {
                        activity = null;
                    }
                    if (!interfaceC1668290tPELJII.LLJLL(activity)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLl
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.PLAY_REMOTE.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZJ(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    FragmentActivity activity;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    InterfaceC1668290tPE interfaceC1668290tPELJII = FeedLiveShareServiceImpl.LJIIL().LJII();
                    Fragment fragment = shareConfig.LJJIFFI;
                    if (fragment != null) {
                        activity = fragment.getActivity();
                    } else {
                        activity = null;
                    }
                    if (!interfaceC1668290tPELJII.LLL(activity)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLa
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.CHAT_MERGE.getFunctionKey(), ShareFunctionKey.CREATE_GROUP.getFunctionKey(), ShareFunctionKey.SHARE_TO_STORY.getFunctionKey(), ShareFunctionKey.F2F.getFunctionKey(), ShareFunctionKey.REPORT.getFunctionKey(), ShareFunctionKey.DOWNLOAD.getFunctionKey(), ShareFunctionKey.DUET.getFunctionKey(), ShareFunctionKey.RECOMMEND_FRIEND.getFunctionKey(), ShareFunctionKey.DOU_PLUS.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    if ((!privacyPermissionService.LJJIJIIJIL(aweme) && !privacyPermissionService.LJIJI(aweme)) || C21629519e6.LJJJJLL(aweme)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLV
                public final List<String> LIZ;

                {
                    List<String> listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.SHARE_TO_STORY.getFunctionKey(), ShareFunctionKey.CREATE_GROUP.getFunctionKey(), ShareFunctionKey.PLAY_REMOTE.getFunctionKey(), ShareFunctionKey.DELETE.getFunctionKey(), ShareFunctionKey.REPORT.getFunctionKey(), ShareFunctionKey.PERMISSION.getFunctionKey(), ShareFunctionKey.REEDIT.getFunctionKey(), ShareFunctionKey.DOWNLOAD.getFunctionKey(), ShareFunctionKey.COPY_LINK.getFunctionKey(), ShareFunctionKey.LIVE_PHOTO.getFunctionKey(), ShareFunctionKey.DUET.getFunctionKey(), ShareFunctionKey.CHAT_MERGE.getFunctionKey(), ShareFunctionKey.TOP.getFunctionKey(), ShareFunctionKey.WEXIN.getFunctionKey(), ShareFunctionKey.WEXIN_MOMENTS.getFunctionKey(), ShareFunctionKey.WEIBO.getFunctionKey(), ShareFunctionKey.QQ.getFunctionKey(), ShareFunctionKey.QQ_ZONE.getFunctionKey(), ShareFunctionKey.TOUTIAO.getFunctionKey(), ShareFunctionKey.LARK.getFunctionKey(), ShareFunctionKey.RECOMMEND_FRIEND.getFunctionKey(), ShareFunctionKey.DOU_PLUS.getFunctionKey());
                    if (C1086670eH8.LIZ) {
                        listMutableListOf2.add(ShareFunctionKey.MIX_MANAGE_SUPPORT.getFunctionKey());
                    }
                    this.LIZ = listMutableListOf2;
                }

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    if ((!privacyPermissionService.LJJIJIIJIL(aweme) && !privacyPermissionService.LJIJI(aweme)) || !C21629519e6.LJJJJLL(aweme)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLc
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.DELETE.getFunctionKey(), ShareFunctionKey.PERMISSION.getFunctionKey(), ShareFunctionKey.TOP.getFunctionKey(), ShareFunctionKey.REPORT.getFunctionKey(), ShareFunctionKey.REEDIT.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ) || !aweme.isMeteor()) {
                        return false;
                    }
                    return C21629519e6.LJJJJLL(aweme);
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLw
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.REPORT.getFunctionKey(), ShareFunctionKey.DISLIKE.getFunctionKey(), ShareFunctionKey.VIDEO_FEEDBACK.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ) || !aweme.isMeteor()) {
                        return false;
                    }
                    return !C21629519e6.LJJJJLL(aweme);
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLj
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.DISLIKE.getFunctionKey(), ShareFunctionKey.REPORT.getFunctionKey(), ShareFunctionKey.QQ_ZONE.getFunctionKey(), ShareFunctionKey.SHARE_TO_STORY.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZJ(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    SharePackage sharePackage;
                    Bundle extras;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    SharePackage sharePackage2 = shareConfig.LIZIZ;
                    if (sharePackage2 == null || !ShareFeedImpl.LJJI().LJIJJ(sharePackage2) || (sharePackage = shareConfig.LIZIZ) == null || (extras = sharePackage.getExtras()) == null || !extras.getBoolean("use_new_style_landscape_share_panel")) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eM0
                public final List<String> LIZ;

                {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ShareFunctionKey.LIVE_PHOTO.getFunctionKey());
                    arrayList.add(ShareFunctionKey.VIDEO_FEEDBACK.getFunctionKey());
                    this.LIZ = arrayList;
                }

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZJ(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    return aweme.isMultiImage();
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLm
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.SHARE_TO_STORY.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZJ(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    MomentService.INSTANCE.LJJJI().LIZIZ();
                    if (!C21629519e6.LJIJI(aweme) || C1ISK.LIZIZ.LIZIZ(aweme)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLi
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.CHAT_MERGE.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    MomentService.INSTANCE.LJJJI().LIZIZ();
                    if (!C21629519e6.LJIJI(aweme) || !FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZJ() || C21629519e6.LJJJJLL(aweme)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLb
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.CHAT_MERGE.getFunctionKey(), ShareFunctionKey.CREATE_GROUP.getFunctionKey(), ShareFunctionKey.SHARE_TO_STORY.getFunctionKey(), ShareFunctionKey.F2F.getFunctionKey(), ShareFunctionKey.REPORT.getFunctionKey(), ShareFunctionKey.DOWNLOAD.getFunctionKey(), ShareFunctionKey.DUET.getFunctionKey(), ShareFunctionKey.RECOMMEND_FRIEND.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    if ((!privacyPermissionService.LJII(aweme) && !privacyPermissionService.LJJIJIL(aweme)) || C21629519e6.LJJJJLL(aweme)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLU
                public final List<String> LIZ;

                {
                    List<String> listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.SHARE_TO_STORY.getFunctionKey(), ShareFunctionKey.CREATE_GROUP.getFunctionKey(), ShareFunctionKey.PLAY_REMOTE.getFunctionKey(), ShareFunctionKey.DELETE.getFunctionKey(), ShareFunctionKey.REPORT.getFunctionKey(), ShareFunctionKey.PERMISSION.getFunctionKey(), ShareFunctionKey.REEDIT.getFunctionKey(), ShareFunctionKey.DOWNLOAD.getFunctionKey(), ShareFunctionKey.COPY_LINK.getFunctionKey(), ShareFunctionKey.LIVE_PHOTO.getFunctionKey(), ShareFunctionKey.DUET.getFunctionKey(), ShareFunctionKey.CHAT_MERGE.getFunctionKey(), ShareFunctionKey.TOP.getFunctionKey(), ShareFunctionKey.WEXIN.getFunctionKey(), ShareFunctionKey.WEXIN_MOMENTS.getFunctionKey(), ShareFunctionKey.WEIBO.getFunctionKey(), ShareFunctionKey.QQ_ZONE.getFunctionKey(), ShareFunctionKey.QQ.getFunctionKey(), ShareFunctionKey.TOUTIAO.getFunctionKey(), ShareFunctionKey.LARK.getFunctionKey(), ShareFunctionKey.RECOMMEND_FRIEND.getFunctionKey());
                    if (C1086670eH8.LIZ) {
                        listMutableListOf2.add(ShareFunctionKey.MIX_MANAGE_SUPPORT.getFunctionKey());
                    }
                    this.LIZ = listMutableListOf2;
                }

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    if (CloseFriendsStoryDouPlusExperiment.LIZ() && PrivacyPermissionService.LIZIZ.LJJIJIL(aweme) && C21629519e6.LJJJJLL(aweme)) {
                        return false;
                    }
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    if ((!privacyPermissionService.LJII(aweme) && !privacyPermissionService.LJJIJIL(aweme)) || !C21629519e6.LJJJJLL(aweme)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLh
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.PERMISSION.getFunctionKey(), ShareFunctionKey.DOWNLOAD.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    String string;
                    Bundle extras;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    SharePackage sharePackage = shareConfig.LIZIZ;
                    if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                        string = extras.getString(ExtraKey.enterFrom.getValue(), "");
                    } else {
                        string = null;
                    }
                    return StringsKt__StringsJVMKt.equals$default(string, "inside_flashback", false, 2, null);
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLy
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.COPY_LINK.getFunctionKey(), ShareFunctionKey.QR_CODE.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZJ(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    if (!AwemeRawAdExtensions.LJIIIZ(aweme) && !AwemeRawAdExtensions.LJIILLIIL(aweme)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLS
                public final List<String> LIZ;

                {
                    List<String> listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.DOU_PLUS.getFunctionKey(), ShareFunctionKey.DOU_SHOP.getFunctionKey(), ShareFunctionKey.ANALYSIS.getFunctionKey(), ShareFunctionKey.REUSE_STICKER.getFunctionKey(), ShareFunctionKey.REUSE_MV_TEMPLATE.getFunctionKey(), ShareFunctionKey.DELETE.getFunctionKey(), ShareFunctionKey.REPORT.getFunctionKey(), ShareFunctionKey.PERMISSION.getFunctionKey(), ShareFunctionKey.REEDIT.getFunctionKey(), ShareFunctionKey.DOWNLOAD.getFunctionKey(), ShareFunctionKey.LIVE_PHOTO.getFunctionKey(), ShareFunctionKey.DUET.getFunctionKey(), ShareFunctionKey.CHAT_MERGE.getFunctionKey(), ShareFunctionKey.CREATE_GROUP.getFunctionKey(), ShareFunctionKey.RECOMMEND_FRIEND.getFunctionKey());
                    if (C1086670eH8.LIZ) {
                        listMutableListOf2.add(ShareFunctionKey.MIX_MANAGE_SUPPORT.getFunctionKey());
                    }
                    if (C1093580eSH.LIZIZ.getCommonService().LJIIIIZZ()) {
                        listMutableListOf2.add(ShareFunctionKey.SHARE_TO_STORY.getFunctionKey());
                    }
                    this.LIZ = listMutableListOf2;
                }

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    SharePackage sharePackage;
                    Bundle extras;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ) || (sharePackage = shareConfig.LIZIZ) == null || (extras = sharePackage.getExtras()) == null || !extras.getBoolean(ExtraKey.privateType.getValue(), false)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLg
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.CHAT_MERGE.getFunctionKey(), ShareFunctionKey.DELETE.getFunctionKey(), ShareFunctionKey.DOWNLOAD.getFunctionKey(), ShareFunctionKey.PERMISSION.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    MomentService.INSTANCE.LJJJI().LIZIZ();
                    if (!C21629519e6.LJIJI(aweme) || !FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZJ() || !C21629519e6.LJJJJLL(aweme)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLv
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.CHAT_MERGE.getFunctionKey(), ShareFunctionKey.F2F.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    return C19452010wl.LIZIZ.LJFF().LJI(aweme);
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLp
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.SHARE_TO_STORY.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZJ(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    MomentService.INSTANCE.LJJJI().LIZIZ();
                    if (!C21629519e6.LJIJI(aweme) || C21629519e6.LJJJJLL(aweme)) {
                        return false;
                    }
                    return true;
                }
            });
            listMutableListOf.add(new InterfaceC1089750eM6() { // from class: X.0eLT
                public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.COPY_LINK.getFunctionKey(), ShareFunctionKey.REPORT.getFunctionKey(), ShareFunctionKey.CHAT_MERGE.getFunctionKey(), ShareFunctionKey.CREATE_GROUP.getFunctionKey(), ShareFunctionKey.DOWNLOAD.getFunctionKey(), ShareFunctionKey.DISLIKE.getFunctionKey(), ShareFunctionKey.QR_CODE.getFunctionKey(), ShareFunctionKey.PERMISSION.getFunctionKey(), ShareFunctionKey.REEDIT.getFunctionKey());

                @Override // X.InterfaceC1089750eM6
                public final void LIZ(List<AbstractC1089880eMJ> functionList) {
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    C1089460eLd.LIZLLL(functionList, this.LIZ);
                }

                @Override // X.InterfaceC1089750eM6
                public final boolean LIZIZ(Aweme aweme, C1089860eMH shareConfig) {
                    String string;
                    Bundle extras;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
                    List<InterfaceC1089750eM6> list = C1089460eLd.LIZ;
                    if (!C1089460eLd.LIZIZ(shareConfig.LIZ)) {
                        return false;
                    }
                    SharePackage sharePackage = shareConfig.LIZIZ;
                    if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                        string = extras.getString("from");
                    } else {
                        string = null;
                    }
                    if (TextUtils.equals(string, "ai_chat_original_page")) {
                        try {
                            if (((ISearchService) AsyncService.Companion.from(ISearchService.class).ensureReady()).LJLLLLLL(aweme)) {
                                return true;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.aw.only.sha3.int2.AiSearchOriginalInterceptor", "isint", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.log(e.getMessage());
                        }
                    }
                    return false;
                }
            });
        }
        LIZ = listMutableListOf;
    }

    public static boolean LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!Intrinsics.areEqual(scene, SharePanelScene.LANDSCAPE_SHARE_PANEL.getScene()) && !Intrinsics.areEqual(scene, SharePanelScene.FEED_SHARE_PANEL.getScene()) && !Intrinsics.areEqual(scene, SharePanelScene.FEED_AD_SHARE_PANEL.getScene())) {
            return false;
        }
        return true;
    }

    public static void LIZJ(List targetList, List blackList) {
        Intrinsics.checkNotNullParameter(targetList, "targetList");
        Intrinsics.checkNotNullParameter(blackList, "blackList");
        Iterator it = targetList.iterator();
        while (it.hasNext()) {
            if (blackList.contains(((AbstractC1089880eMJ) it.next()).LJII())) {
                it.remove();
            }
        }
    }

    public static void LIZLLL(List targetList, List whiteList) {
        Intrinsics.checkNotNullParameter(targetList, "targetList");
        Intrinsics.checkNotNullParameter(whiteList, "whiteList");
        Iterator it = targetList.iterator();
        while (it.hasNext()) {
            if (!whiteList.contains(((AbstractC1089880eMJ) it.next()).LJII())) {
                it.remove();
            }
        }
    }

    public static void LIZ(List functionList, Aweme aweme, C1089860eMH shareConfig) {
        Intrinsics.checkNotNullParameter(functionList, "functionList");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
        for (InterfaceC1089750eM6 interfaceC1089750eM6 : LIZ) {
            if (interfaceC1089750eM6.LIZIZ(aweme, shareConfig)) {
                interfaceC1089750eM6.LIZ(functionList);
            }
        }
    }
}
