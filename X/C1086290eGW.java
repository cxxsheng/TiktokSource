package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.experiments.CloseFriendsStoryDouPlusExperiment;
import com.ss.android.ugc.aweme.familiar.feed.experiments.FamiliarStorySharePanelDouPlusHideExperiment;
import com.ss.android.ugc.aweme.familiar.feed.experiments.FamiliarStorySharePanelExperiment;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareExperimentImpl;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.service.IShareChanelInterceptService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharePlatformApi.SupportLine;
import com.ss.android.ugc.aweme.sharefeed.subScene.DefaultShareChanelInterceptServiceImpl;
import com.ss.android.ugc.aweme.sharefeed.subScene.LongArticleCopyTokenIntercept;
import com.ss.android.ugc.aweme.sharefeed.subScene.LongArticleIntercept;
import com.ss.android.ugc.aweme.sharefeed.subScene.RelationChannelSceneIntercept;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0eGW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086290eGW {
    public static final List<InterfaceC1086620eH3> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1086620eH3[]{new InterfaceC1086620eH3() { // from class: X.0eGt
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.IMFriend.getValue(), ChannelKey.chat_merge.getValue());
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            MomentService.INSTANCE.LJJJI().LIZIZ();
            C1085290eEu c1085290eEu = (C1085290eEu) model;
            if (!C21629519e6.LJIJI(c1085290eEu.LIZIZ) || !FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZJ() || C21629519e6.LJJJJLL(c1085290eEu.LIZIZ)) {
                return false;
            }
            return true;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGs
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.IMFriend.getValue(), ChannelKey.chat_merge.getValue(), ChannelKey.delete.getValue(), ChannelKey.download.getValue(), ChannelKey.privateSetting.getValue());
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            MomentService.INSTANCE.LJJJI().LIZIZ();
            C1085290eEu c1085290eEu = (C1085290eEu) model;
            if (!C21629519e6.LJIJI(c1085290eEu.LIZIZ) || !FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZJ() || !C21629519e6.LJJJJLL(c1085290eEu.LIZIZ)) {
                return false;
            }
            return true;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGr
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.IMFriend.getValue(), ChannelKey.chat_merge.getValue(), ChannelKey.delete.getValue(), ChannelKey.dislike.getValue(), ChannelKey.report.getValue(), ChannelKey.download.getValue(), ChannelKey.privateSetting.getValue());
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            MomentService.INSTANCE.LJJJI().LIZIZ();
            if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZJ() || !C21629519e6.LJIJI(((C1085290eEu) model).LIZIZ)) {
                return false;
            }
            return true;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGv
        public static final List<String> LIZIZ;
        public static final List<Object> LIZJ;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return false;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.privateSetting.getValue());
            LIZJ = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            MomentService momentService = MomentService.INSTANCE;
            momentService.LJJJI().LIZIZ();
            C1085290eEu c1085290eEu = (C1085290eEu) model;
            if (!C21629519e6.LJIJI(c1085290eEu.LIZIZ) || momentService.LJJJJZI(c1085290eEu.LIZIZ)) {
                return false;
            }
            return true;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eHg
        public static final List<String> LIZIZ;
        public static final List<Object> LIZJ;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return false;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.download.getValue());
            LIZJ = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Integer momentStoryMerge;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            MomentService.INSTANCE.LJJJI().LIZIZ();
            SocialFamiliarSettingData socialFamiliarSettingData = C2264311DdC.LIZIZ.LJIIJJI().get();
            if (socialFamiliarSettingData == null || (momentStoryMerge = socialFamiliarSettingData.getMomentStoryMerge()) == null || momentStoryMerge.intValue() != 1) {
                C1085290eEu c1085290eEu = (C1085290eEu) model;
                if (C21629519e6.LJIJJ(c1085290eEu.LIZIZ) || C21629519e6.LJIJ(c1085290eEu.LIZIZ) || C21629519e6.LJJLIIIJILLIZJL(c1085290eEu.LIZIZ) || C21629519e6.LJJLIIIJ(c1085290eEu.LIZIZ)) {
                    return true;
                }
            }
            return false;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGw
        public static final List<String> LIZIZ;
        public static final List<Object> LIZJ;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return false;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.share_to_daily.getValue());
            LIZJ = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            MomentService.INSTANCE.LJJJI().LIZIZ();
            C1085290eEu c1085290eEu = (C1085290eEu) model;
            if (!C21629519e6.LJIJI(c1085290eEu.LIZIZ) || C21629519e6.LJJJJLL(c1085290eEu.LIZIZ)) {
                return false;
            }
            return true;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGu
        public static final List<String> LIZIZ;
        public static final List<Object> LIZJ;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return false;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.share_to_daily.getValue());
            LIZJ = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            MomentService.INSTANCE.LJJJI().LIZIZ();
            C1085290eEu c1085290eEu = (C1085290eEu) model;
            if (!C21629519e6.LJIJI(c1085290eEu.LIZIZ) || C1ISK.LIZIZ.LIZIZ(c1085290eEu.LIZIZ)) {
                return false;
            }
            return true;
        }
    }, C1086460eGn.LIZ, new InterfaceC1086620eH3() { // from class: X.0eGq
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.delete.getValue(), ChannelKey.privateSetting.getValue(), ChannelKey.enterpriseTop.getValue(), ChannelKey.report.getValue(), ChannelKey.reEdit.getValue());
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            C1085290eEu c1085290eEu = (C1085290eEu) model;
            if (!c1085290eEu.LIZIZ.isMeteor()) {
                return false;
            }
            return C21629519e6.LJJJJLL(c1085290eEu.LIZIZ);
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGy
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.report.getValue(), ChannelKey.dislike.getValue(), ChannelKey.videoFeedback.getValue());
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            if (!((C1085290eEu) model).LIZIZ.isMeteor()) {
                return false;
            }
            return !C21629519e6.LJJJJLL(r4.LIZIZ);
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGm
        public static final List<String> LIZIZ;
        public static final List<Object> LIZJ;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return false;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ChannelKey.liveWallPaper.getValue());
            arrayList.add(ChannelKey.forward.getValue());
            arrayList.add(ChannelKey.duoshan.getValue());
            arrayList.add(ChannelKey.videoFeedback.getValue());
            LIZIZ = arrayList;
            LIZJ = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            return ((C1085290eEu) model).LIZIZ.isMultiImage();
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGX
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.douPlus.getValue(), ChannelKey.douShop.getValue(), ChannelKey.dataAnalysis.getValue(), ChannelKey.copyLink.getValue(), ChannelKey.react.getValue(), ChannelKey.reuseSticker.getValue(), ChannelKey.reuseMvTheme.getValue(), ChannelKey.delete.getValue(), ChannelKey.report.getValue(), ChannelKey.privateSetting.getValue(), ChannelKey.reEdit.getValue(), ChannelKey.ad_auth.getValue(), ChannelKey.download.getValue(), ChannelKey.collectToEmoji.getValue(), ChannelKey.collect.getValue(), ChannelKey.liveWallPaper.getValue(), ChannelKey.adsPlan.getValue(), ChannelKey.duet.getValue(), ChannelKey.chat_merge.getValue(), ChannelKey.visualizeAweme.getValue(), ChannelKey.create_group_share.getValue());
            if (C1086670eH8.LIZ) {
                listMutableListOf.add(ChannelKey.createMix.getValue());
            }
            if (C1093580eSH.LIZIZ.getCommonService().LJIIIIZZ()) {
                listMutableListOf.add(ChannelKey.share_to_daily.getValue());
            }
            listMutableListOf.add(ChannelKey.familiar_recommend.getValue());
            LIZIZ = listMutableListOf;
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            return sharePackage.getExtras().getBoolean(ExtraKey.privateType.getValue(), false);
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGc
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.weixin_moments.getValue(), ChannelKey.weixin.getValue(), ChannelKey.qzone.getValue(), ChannelKey.qq.getValue(), ChannelKey.duoshan.getValue(), ChannelKey.toutiao.getValue(), ChannelKey.weibo.getValue(), ChannelKey.lark.getValue(), ChannelKey.moreChannel.getValue(), ChannelKey.copyLink.getValue(), ChannelKey.report.getValue(), ChannelKey.chat_merge.getValue());
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.channel, SupportLine.action, SupportLine.user);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            return Intrinsics.areEqual(sharePackage.getExtras().getString(ExtraKey.enterFrom.getValue(), ""), "knowledge_player");
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGo
        public static final List<String> LIZIZ;
        public static final List<Object> LIZJ;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return false;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.playRemote.getValue());
            LIZJ = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu) || !FeedLiveShareServiceImpl.LJIIL().LJII().LLJLL(((C1085290eEu) model).LIZ)) {
                return false;
            }
            return true;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGp
        public static final List<String> LIZIZ;
        public static final List<Object> LIZJ;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return false;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.playRemote.getValue());
            LIZJ = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu) || !FeedLiveShareServiceImpl.LJIIL().LJII().LLL(((C1085290eEu) model).LIZ)) {
                return false;
            }
            return true;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGz
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.share_to_daily.getValue(), ChannelKey.chat_merge.getValue());
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu) || !sharePackage.getExtras().getBoolean("is_dsp", false)) {
                return false;
            }
            return true;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eH1
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.share_to_daily.getValue(), ChannelKey.chat_merge.getValue(), ChannelKey.dislike.getValue());
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            return false;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGZ
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.share_to_daily.getValue(), ChannelKey.create_group_share.getValue(), ChannelKey.playRemote.getValue(), ChannelKey.delete.getValue(), ChannelKey.report.getValue(), ChannelKey.privateSetting.getValue(), ChannelKey.reEdit.getValue(), ChannelKey.download.getValue(), ChannelKey.collectToEmoji.getValue(), ChannelKey.collect.getValue(), ChannelKey.copyLink.getValue(), ChannelKey.liveWallPaper.getValue(), ChannelKey.duet.getValue(), ChannelKey.chat_merge.getValue(), ChannelKey.enterpriseTop.getValue(), ChannelKey.duoshan.getValue(), ChannelKey.weixin.getValue(), ChannelKey.weixin_moments.getValue(), ChannelKey.weibo.getValue(), ChannelKey.qzone.getValue(), ChannelKey.qq.getValue(), ChannelKey.toutiao.getValue(), ChannelKey.lark.getValue(), ChannelKey.moreChannel.getValue(), ChannelKey.visualizeAweme.getValue(), ChannelKey.redPacket.getValue(), ChannelKey.douPlus.getValue());
            if (C1086670eH8.LIZ) {
                listMutableListOf.add(ChannelKey.createMix.getValue());
            }
            listMutableListOf.add(ChannelKey.familiar_recommend.getValue());
            LIZIZ = listMutableListOf;
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu) || !CloseFriendsStoryDouPlusExperiment.LIZ()) {
                return false;
            }
            C1085290eEu c1085290eEu = (C1085290eEu) model;
            if (!c1085290eEu.LIZIZ.isStory() || !PrivacyPermissionService.LIZIZ.LJJIJIL(c1085290eEu.LIZIZ) || !C21629519e6.LJJJJLL(c1085290eEu.LIZIZ)) {
                return false;
            }
            return true;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGa
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.share_to_daily.getValue(), ChannelKey.create_group_share.getValue(), ChannelKey.playRemote.getValue(), ChannelKey.delete.getValue(), ChannelKey.report.getValue(), ChannelKey.privateSetting.getValue(), ChannelKey.reEdit.getValue(), ChannelKey.download.getValue(), ChannelKey.collectToEmoji.getValue(), ChannelKey.collect.getValue(), ChannelKey.copyLink.getValue(), ChannelKey.liveWallPaper.getValue(), ChannelKey.duet.getValue(), ChannelKey.chat_merge.getValue(), ChannelKey.enterpriseTop.getValue(), ChannelKey.duoshan.getValue(), ChannelKey.weixin.getValue(), ChannelKey.weixin_moments.getValue(), ChannelKey.weibo.getValue(), ChannelKey.qzone.getValue(), ChannelKey.qq.getValue(), ChannelKey.toutiao.getValue(), ChannelKey.lark.getValue(), ChannelKey.moreChannel.getValue(), ChannelKey.visualizeAweme.getValue(), ChannelKey.redPacket.getValue());
            if (C1086670eH8.LIZ) {
                listMutableListOf.add(ChannelKey.createMix.getValue());
            }
            listMutableListOf.add(ChannelKey.familiar_recommend.getValue());
            LIZIZ = listMutableListOf;
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            if (CloseFriendsStoryDouPlusExperiment.LIZ()) {
                C1085290eEu c1085290eEu = (C1085290eEu) model;
                if (PrivacyPermissionService.LIZIZ.LJJIJIL(c1085290eEu.LIZIZ) && C21629519e6.LJJJJLL(c1085290eEu.LIZIZ)) {
                    return false;
                }
            }
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            C1085290eEu c1085290eEu2 = (C1085290eEu) model;
            if ((!privacyPermissionService.LJII(c1085290eEu2.LIZIZ) && !privacyPermissionService.LJJIJIL(c1085290eEu2.LIZIZ)) || !C21629519e6.LJJJJLL(c1085290eEu2.LIZIZ)) {
                return false;
            }
            return true;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGe
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.chat_merge.getValue(), ChannelKey.create_group_share.getValue(), ChannelKey.share_to_daily.getValue(), ChannelKey.f2f.getValue(), ChannelKey.report.getValue(), ChannelKey.download.getValue(), ChannelKey.collectToEmoji.getValue(), ChannelKey.collect.getValue(), ChannelKey.duet.getValue(), ChannelKey.visualizeAweme.getValue(), ChannelKey.familiar_recommend.getValue());
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            C1085290eEu c1085290eEu = (C1085290eEu) model;
            if ((!privacyPermissionService.LJII(c1085290eEu.LIZIZ) && !privacyPermissionService.LJJIJIL(c1085290eEu.LIZIZ)) || C21629519e6.LJJJJLL(c1085290eEu.LIZIZ)) {
                return false;
            }
            return true;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGY
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.share_to_daily.getValue(), ChannelKey.create_group_share.getValue(), ChannelKey.playRemote.getValue(), ChannelKey.delete.getValue(), ChannelKey.report.getValue(), ChannelKey.privateSetting.getValue(), ChannelKey.reEdit.getValue(), ChannelKey.download.getValue(), ChannelKey.collectToEmoji.getValue(), ChannelKey.collect.getValue(), ChannelKey.copyLink.getValue(), ChannelKey.liveWallPaper.getValue(), ChannelKey.duet.getValue(), ChannelKey.chat_merge.getValue(), ChannelKey.enterpriseTop.getValue(), ChannelKey.duoshan.getValue(), ChannelKey.weixin.getValue(), ChannelKey.weixin_moments.getValue(), ChannelKey.weibo.getValue(), ChannelKey.qzone.getValue(), ChannelKey.qq.getValue(), ChannelKey.toutiao.getValue(), ChannelKey.lark.getValue(), ChannelKey.moreChannel.getValue(), ChannelKey.visualizeAweme.getValue(), ChannelKey.redPacket.getValue());
            if (C1086670eH8.LIZ) {
                listMutableListOf.add(ChannelKey.createMix.getValue());
            }
            listMutableListOf.add(ChannelKey.familiar_recommend.getValue());
            listMutableListOf.add(ChannelKey.douPlus.getValue());
            LIZIZ = listMutableListOf;
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            C1085290eEu c1085290eEu = (C1085290eEu) model;
            if ((!privacyPermissionService.LJJIJIIJIL(c1085290eEu.LIZIZ) && !privacyPermissionService.LJIJI(c1085290eEu.LIZIZ)) || !C21629519e6.LJJJJLL(c1085290eEu.LIZIZ)) {
                return false;
            }
            return true;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGd
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.chat_merge.getValue(), ChannelKey.create_group_share.getValue(), ChannelKey.share_to_daily.getValue(), ChannelKey.f2f.getValue(), ChannelKey.report.getValue(), ChannelKey.download.getValue(), ChannelKey.collectToEmoji.getValue(), ChannelKey.collect.getValue(), ChannelKey.duet.getValue(), ChannelKey.visualizeAweme.getValue());
            listMutableListOf.add(ChannelKey.familiar_recommend.getValue());
            listMutableListOf.add(ChannelKey.douPlus.getValue());
            LIZIZ = listMutableListOf;
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            C1085290eEu c1085290eEu = (C1085290eEu) model;
            if ((!privacyPermissionService.LJJIJIIJIL(c1085290eEu.LIZIZ) && !privacyPermissionService.LJIJI(c1085290eEu.LIZIZ)) || C21629519e6.LJJJJLL(c1085290eEu.LIZIZ)) {
                return false;
            }
            return true;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGj
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.chat_merge.getValue(), ChannelKey.weixin_moments.getValue(), ChannelKey.weixin.getValue(), ChannelKey.qzone.getValue(), ChannelKey.qq.getValue(), ChannelKey.weibo.getValue(), ChannelKey.reportMusic.getValue(), ChannelKey.copyLink.getValue(), ChannelKey.qrCode.getValue(), ChannelKey.music_dislike.getValue());
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if ((model instanceof C1086680eH9) && Intrinsics.areEqual(((C1086680eH9) model).LIZ, "music")) {
                return true;
            }
            return false;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGk
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.chat_merge.getValue(), ChannelKey.weixin_moments.getValue(), ChannelKey.weixin.getValue(), ChannelKey.qzone.getValue(), ChannelKey.qq.getValue(), ChannelKey.weibo.getValue(), ChannelKey.copyLink.getValue(), ChannelKey.qrCode.getValue());
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if ((model instanceof C1086680eH9) && Intrinsics.areEqual(((C1086680eH9) model).LIZ, "challenge")) {
                return true;
            }
            return false;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGh
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.privateSetting.getValue(), ChannelKey.download.getValue());
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.action, SupportLine.channel);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            return sharePackage.getExtras().getString(ExtraKey.enterFrom.getValue(), "").equals("inside_flashback");
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGg
        public static final List<String> LIZIZ;
        public static final List<Object> LIZJ;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return false;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.copyLink.getValue(), ChannelKey.qrCode.getValue());
            LIZJ = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            C1085290eEu c1085290eEu = (C1085290eEu) model;
            if (!AwemeRawAdExtensions.LJIIIZ(c1085290eEu.LIZIZ) && !AwemeRawAdExtensions.LJIILLIIL(c1085290eEu.LIZIZ)) {
                return false;
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C1086050eG8.LIZIZ);
            mutableList.remove(ChannelKey.chat_merge.getValue());
            List<String> list = LIZIZ;
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
            TypeIntrinsics.asMutableList(list).addAll(mutableList);
            return true;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGi
        public static final List<String> LIZIZ;
        public static final List<Object> LIZJ;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return false;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.dislike.getValue(), ChannelKey.collect.getValue(), ChannelKey.report.getValue(), ChannelKey.qzone.getValue(), ChannelKey.share_to_daily.getValue());
            LIZJ = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!C1085280eEt.LIZJ(sharePackage)) {
                return false;
            }
            return sharePackage.getExtras().getBoolean("use_new_style_landscape_share_panel");
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGx
        public static final List<String> LIZIZ;
        public static final List<Object> LIZJ;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return false;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.chat_merge.getValue());
            LIZJ = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!C1085280eEt.LIZJ(sharePackage) || sharePackage.getExtras().getBoolean("use_new_style_landscape_share_panel")) {
                return false;
            }
            return true;
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGf
        public static final List<String> LIZIZ;
        public static final List<Object> LIZJ;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return false;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.dataAnalysis.getValue(), ChannelKey.collectToEmoji.getValue(), ChannelKey.reward.getValue(), ChannelKey.copyData.getValue(), ChannelKey.liveWallPaper.getValue(), ChannelKey.toutiao.getValue(), ChannelKey.duoshan.getValue(), ChannelKey.lark.getValue());
            LIZJ = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            return ((Boolean) callScope.getCallResult().value).booleanValue();
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGl
        public static final List<String> LIZIZ;
        public static final boolean LIZJ;
        public static final List<Object> LIZLLL;

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        static {
            SceneType sceneType = SceneType.all;
            LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.chat_merge.getValue(), ChannelKey.f2f.getValue());
            LIZJ = true;
            LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!(model instanceof C1085290eEu)) {
                return false;
            }
            return C19452010wl.LIZIZ.LJFF().LJI(((C1085290eEu) model).LIZIZ);
        }
    }, new InterfaceC1086620eH3() { // from class: X.0eGb
        public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.copyLink.getValue(), ChannelKey.report.getValue(), ChannelKey.chat_merge.getValue(), ChannelKey.create_group_share.getValue(), ChannelKey.download.getValue(), ChannelKey.dislike.getValue(), ChannelKey.moreChannel.getValue(), ChannelKey.qrCode.getValue(), ChannelKey.privateSetting.getValue(), ChannelKey.reEdit.getValue());
        public static final boolean LIZJ = true;
        public static final List<Object> LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.user, SupportLine.channel, SupportLine.action);

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZ() {
            return LIZJ;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<Object> LIZIZ() {
            return LIZLLL;
        }

        @Override // X.InterfaceC1086620eH3
        public final List<String> getChannelList() {
            return LIZIZ;
        }

        @Override // X.InterfaceC1086620eH3
        public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(model, "model");
            if ((model instanceof C1085290eEu) && TextUtils.equals(sharePackage.getExtras().getString("from"), "ai_chat_original_page")) {
                try {
                    if (((ISearchService) AsyncService.Companion.from(ISearchService.class).ensureReady()).LJLLLLLL(((C1085290eEu) model).LIZIZ)) {
                        return true;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha27.subScene.AiSearchOriginalScene", "isFit", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(e.getMessage());
                }
            }
            return false;
        }
    }});

    public static void LIZ(List tergetList, List blackList) {
        Intrinsics.checkNotNullParameter(tergetList, "tergetList");
        Intrinsics.checkNotNullParameter(blackList, "blackList");
        Iterator it = tergetList.iterator();
        while (it.hasNext()) {
            if (blackList.contains(it.next())) {
                it.remove();
            }
        }
    }

    public static void LIZIZ(List tergetList, List whiteList) {
        Intrinsics.checkNotNullParameter(tergetList, "tergetList");
        Intrinsics.checkNotNullParameter(whiteList, "whiteList");
        Iterator it = ((ArrayList) tergetList).iterator();
        while (it.hasNext()) {
            if (!whiteList.contains(it.next())) {
                it.remove();
            }
        }
    }

    public static List LIZJ(List channelList, SharePackage sharePackage, InterfaceC1085420eF7 model, boolean z, String channelName) {
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(channelList);
        ArrayList<String> arrayList2 = C1084950eEM.LIZ;
        C1086630eH4 c1086630eH4 = new C1086630eH4();
        c1086630eH4.LIZ(new RelationChannelSceneIntercept());
        c1086630eH4.LIZ(new InterfaceC1086640eH5() { // from class: X.0eF5
            public final List<String> LIZ;
            public final List<String> LIZIZ;

            {
                List<String> listMutableListOf;
                List<String> arrayList3;
                if (ShareExperimentImpl.LJIILIIL().LJIIJ()) {
                    listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.copyLink.getValue(), ChannelKey.duoshan.getValue(), ChannelKey.weibo.getValue(), ChannelKey.weixin.getValue(), ChannelKey.weixin_moments.getValue(), ChannelKey.toutiao.getValue(), ChannelKey.qq.getValue(), ChannelKey.qzone.getValue(), ChannelKey.lark.getValue(), ChannelKey.instagram.getValue());
                } else if (ShareExperimentImpl.LJIILIIL().LIZ()) {
                    listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.copyToken.getValue(), ChannelKey.duoshan.getValue(), ChannelKey.weibo.getValue(), ChannelKey.weixin.getValue(), ChannelKey.weixin_moments.getValue(), ChannelKey.toutiao.getValue(), ChannelKey.qq.getValue(), ChannelKey.qzone.getValue(), ChannelKey.lark.getValue(), ChannelKey.instagram.getValue());
                } else {
                    listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.copyToken.getValue(), ChannelKey.copyLink.getValue(), ChannelKey.download.getValue(), ChannelKey.qrCode.getValue());
                }
                this.LIZ = listMutableListOf;
                if (ShareExperimentImpl.LJIILIIL().LJI()) {
                    arrayList3 = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.copyLink.getValue(), ChannelKey.download.getValue(), ChannelKey.qrCode.getValue());
                } else {
                    arrayList3 = new ArrayList<>();
                }
                this.LIZIZ = arrayList3;
            }

            @Override // X.InterfaceC1086640eH5
            public final void intercept(List<String> channelList2, String channelName2) {
                Intrinsics.checkNotNullParameter(channelList2, "channelList");
                Intrinsics.checkNotNullParameter(channelName2, "channelName");
                if (Intrinsics.areEqual(channelName2, "actions")) {
                    List<InterfaceC1086620eH3> list = C1086290eGW.LIZ;
                    C1086290eGW.LIZ(channelList2, this.LIZIZ);
                }
                if (Intrinsics.areEqual(channelName2, "channels")) {
                    List<InterfaceC1086620eH3> list2 = C1086290eGW.LIZ;
                    C1086290eGW.LIZ(channelList2, this.LIZ);
                }
            }

            @Override // X.InterfaceC1086640eH5
            public final boolean isIntercept(SharePackage sharePackage2, InterfaceC1085420eF7 model2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                Intrinsics.checkNotNullParameter(model2, "model");
                if (!(model2 instanceof C1085290eEu) || ((C1085290eEu) model2).LJ == 3 || !Intrinsics.areEqual(model2.LIZ(), "common") || (Intrinsics.areEqual(model2.LIZ(), "common") && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isHtsStrengthenShootSameEntrance())) {
                    return false;
                }
                return true;
            }
        });
        c1086630eH4.LIZ(new InterfaceC1086640eH5() { // from class: X.0eEy
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.create_group_share.getValue());

            @Override // X.InterfaceC1086640eH5
            public final boolean isIntercept(SharePackage sharePackage2, InterfaceC1085420eF7 model2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                Intrinsics.checkNotNullParameter(model2, "model");
                return true;
            }

            @Override // X.InterfaceC1086640eH5
            public final void intercept(List<String> channelList2, String channelName2) {
                Intrinsics.checkNotNullParameter(channelList2, "channelList");
                Intrinsics.checkNotNullParameter(channelName2, "channelName");
                IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
                if (iIMServiceLJIILLIIL != null && iIMServiceLJIILLIIL.isImReduction()) {
                    List<InterfaceC1086620eH3> list = C1086290eGW.LIZ;
                    C1086290eGW.LIZ(channelList2, this.LIZ);
                }
            }
        });
        c1086630eH4.LIZ(new InterfaceC1086640eH5() { // from class: X.0eEx
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.copyToken.getValue(), ChannelKey.copyLink.getValue(), ChannelKey.download.getValue(), ChannelKey.qrCode.getValue());

            @Override // X.InterfaceC1086640eH5
            public final void intercept(List<String> channelList2, String channelName2) {
                Intrinsics.checkNotNullParameter(channelList2, "channelList");
                Intrinsics.checkNotNullParameter(channelName2, "channelName");
                if (Intrinsics.areEqual(channelName2, "channels")) {
                    List<InterfaceC1086620eH3> list = C1086290eGW.LIZ;
                    C1086290eGW.LIZ(channelList2, this.LIZ);
                }
            }

            @Override // X.InterfaceC1086640eH5
            public final boolean isIntercept(SharePackage sharePackage2, InterfaceC1085420eF7 model2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                Intrinsics.checkNotNullParameter(model2, "model");
                if (!(model2 instanceof C1085290eEu)) {
                    return false;
                }
                C1085290eEu c1085290eEu = (C1085290eEu) model2;
                if (c1085290eEu.LJ == 3 || !Intrinsics.areEqual(c1085290eEu.LJFF, "socialpanel")) {
                    return false;
                }
                return true;
            }
        });
        c1086630eH4.LIZ(new InterfaceC1086640eH5() { // from class: X.0eF8
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.duet.getValue(), ChannelKey.playRemote.getValue(), ChannelKey.download.getValue(), ChannelKey.liveWallPaper.getValue(), ChannelKey.moreChannel.getValue());
            public final List<String> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.lark.getValue(), ChannelKey.share_to_daily.getValue(), ChannelKey.toutiao.getValue());

            @Override // X.InterfaceC1086640eH5
            public final void intercept(List<String> channelList2, String channelName2) {
                Intrinsics.checkNotNullParameter(channelList2, "channelList");
                Intrinsics.checkNotNullParameter(channelName2, "channelName");
                List<InterfaceC1086620eH3> list = C1086290eGW.LIZ;
                C1086290eGW.LIZ(channelList2, this.LIZIZ);
                C1086290eGW.LIZ(channelList2, this.LIZ);
            }

            @Override // X.InterfaceC1086640eH5
            public final boolean isIntercept(SharePackage sharePackage2, InterfaceC1085420eF7 model2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                Intrinsics.checkNotNullParameter(model2, "model");
                if ((model2 instanceof C1085290eEu) && C21629519e6.LJJLIIIJLLLLLLLZ(((C1085290eEu) model2).LIZIZ)) {
                    return true;
                }
                return false;
            }
        });
        c1086630eH4.LIZ(new InterfaceC1086640eH5() { // from class: X.0eF4
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.duet.getValue(), ChannelKey.playRemote.getValue(), ChannelKey.download.getValue(), ChannelKey.liveWallPaper.getValue(), ChannelKey.moreChannel.getValue());
            public final List<String> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.share_to_daily.getValue(), ChannelKey.toutiao.getValue());

            @Override // X.InterfaceC1086640eH5
            public final void intercept(List<String> channelList2, String channelName2) {
                Intrinsics.checkNotNullParameter(channelList2, "channelList");
                Intrinsics.checkNotNullParameter(channelName2, "channelName");
                List<InterfaceC1086620eH3> list = C1086290eGW.LIZ;
                C1086290eGW.LIZ(channelList2, this.LIZIZ);
                C1086290eGW.LIZ(channelList2, this.LIZ);
            }

            @Override // X.InterfaceC1086640eH5
            public final boolean isIntercept(SharePackage sharePackage2, InterfaceC1085420eF7 model2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                Intrinsics.checkNotNullParameter(model2, "model");
                if ((model2 instanceof C1085290eEu) && C2272281Dq3.LIZIZ.LIZJ(((C1085290eEu) model2).LIZIZ)) {
                    return true;
                }
                return false;
            }
        });
        c1086630eH4.LIZ(new InterfaceC1086640eH5() { // from class: X.0eF0
            @Override // X.InterfaceC1086640eH5
            public final boolean isIntercept(SharePackage sharePackage2, InterfaceC1085420eF7 model2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                Intrinsics.checkNotNullParameter(model2, "model");
                if (!(model2 instanceof C1085290eEu) || ((C1085290eEu) model2).LJ == 3 || !ShareExperimentImpl.LJIILIIL().LJIIIIZZ()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1086640eH5
            public final void intercept(List<String> channelList2, String channelName2) {
                Intrinsics.checkNotNullParameter(channelList2, "channelList");
                Intrinsics.checkNotNullParameter(channelName2, "channelName");
                if (Intrinsics.areEqual(channelName2, "channels")) {
                    C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
                    if (c2253641D2p.LJJLJLI() && !c2253641D2p.LJIIJJI()) {
                        ChannelKey channelKey = ChannelKey.familiar_recommend;
                        ArrayList arrayList3 = (ArrayList) channelList2;
                        int iIndexOf = arrayList3.indexOf(channelKey.getValue());
                        int iIndexOf2 = arrayList3.indexOf(ChannelKey.share_to_daily.getValue());
                        if (iIndexOf >= 0 && iIndexOf2 >= 0) {
                            arrayList3.remove(iIndexOf);
                            arrayList3.add(iIndexOf2, channelKey.getValue());
                        }
                    }
                }
            }
        });
        c1086630eH4.LIZ(new InterfaceC1086640eH5() { // from class: X.0eEw
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.addWeChatFriends.getValue(), ChannelKey.contactFriends.getValue());

            @Override // X.InterfaceC1086640eH5
            public final void intercept(List<String> channelList2, String channelName2) {
                Intrinsics.checkNotNullParameter(channelList2, "channelList");
                Intrinsics.checkNotNullParameter(channelName2, "channelName");
                List<InterfaceC1086620eH3> list = C1086290eGW.LIZ;
                C1086290eGW.LIZ(channelList2, this.LIZ);
            }

            @Override // X.InterfaceC1086640eH5
            public final boolean isIntercept(SharePackage sharePackage2, InterfaceC1085420eF7 model2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                Intrinsics.checkNotNullParameter(model2, "model");
                return ShareExperimentImpl.LJIILIIL().LJ();
            }
        });
        c1086630eH4.LIZ(new InterfaceC1086640eH5() { // from class: X.0eH6
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.share_to_daily.getValue(), ChannelKey.duet.getValue(), ChannelKey.reuseSticker.getValue(), ChannelKey.liveWallPaper.getValue(), ChannelKey.reEdit.getValue());

            @Override // X.InterfaceC1086640eH5
            public final void intercept(List<String> channelList2, String channelName2) {
                Intrinsics.checkNotNullParameter(channelList2, "channelList");
                Intrinsics.checkNotNullParameter(channelName2, "channelName");
                List<InterfaceC1086620eH3> list = C1086290eGW.LIZ;
                C1086290eGW.LIZ(channelList2, this.LIZ);
            }

            @Override // X.InterfaceC1086640eH5
            public final boolean isIntercept(SharePackage sharePackage2, InterfaceC1085420eF7 model2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                Intrinsics.checkNotNullParameter(model2, "model");
                return !AvOutsideServiceImpl.LIZ().publishService().appSupportPublish();
            }
        });
        c1086630eH4.LIZ(new InterfaceC1086640eH5() { // from class: X.0eEz
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.share_to_daily.getValue(), ChannelKey.copyLink.getValue(), ChannelKey.chat_merge.getValue(), ChannelKey.create_group_share.getValue(), ChannelKey.douPlus.getValue(), ChannelKey.dislike.getValue(), ChannelKey.videoFeedback.getValue());

            @Override // X.InterfaceC1086640eH5
            public final void intercept(List<String> channelList2, String channelName2) {
                Intrinsics.checkNotNullParameter(channelList2, "channelList");
                Intrinsics.checkNotNullParameter(channelName2, "channelName");
                if (Intrinsics.areEqual(channelName2, "channels")) {
                    ArrayList arrayList3 = (ArrayList) channelList2;
                    arrayList3.clear();
                    arrayList3.addAll(this.LIZ);
                }
            }

            @Override // X.InterfaceC1086640eH5
            public final boolean isIntercept(SharePackage sharePackage2, InterfaceC1085420eF7 model2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                Intrinsics.checkNotNullParameter(model2, "model");
                if (!(model2 instanceof C1085290eEu) || !MusicCardExtKt.LIZIZ(((C1085290eEu) model2).LIZIZ)) {
                    return false;
                }
                return true;
            }
        });
        c1086630eH4.LIZ(new InterfaceC1086640eH5() { // from class: X.0eFE
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.chat_merge.getValue(), ChannelKey.create_group_share.getValue(), ChannelKey.playRemote.getValue());

            @Override // X.InterfaceC1086640eH5
            public final void intercept(List<String> channelList2, String channelName2) {
                Intrinsics.checkNotNullParameter(channelList2, "channelList");
                Intrinsics.checkNotNullParameter(channelName2, "channelName");
                List<InterfaceC1086620eH3> list = C1086290eGW.LIZ;
                C1086290eGW.LIZ(channelList2, this.LIZ);
            }

            @Override // X.InterfaceC1086640eH5
            public final boolean isIntercept(SharePackage sharePackage2, InterfaceC1085420eF7 model2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                Intrinsics.checkNotNullParameter(model2, "model");
                return AccountProxyService.userService().getCurUser().isOverseaNewUser();
            }
        });
        c1086630eH4.LIZ(new InterfaceC1086640eH5() { // from class: X.0eGV
            public final List<String> LIZ;

            {
                ArrayList arrayList3 = new ArrayList();
                if (FamiliarStorySharePanelExperiment.LIZ()) {
                    arrayList3.add(ChannelKey.duet.getValue());
                    arrayList3.add(ChannelKey.dataAnalysis.getValue());
                    arrayList3.add(ChannelKey.playRemote.getValue());
                    arrayList3.add(ChannelKey.enterpriseTop.getValue());
                }
                if (FamiliarStorySharePanelDouPlusHideExperiment.LIZ()) {
                    arrayList3.add(ChannelKey.douPlus.getValue());
                }
                this.LIZ = arrayList3;
            }

            @Override // X.InterfaceC1086640eH5
            public final void intercept(List<String> channelList2, String channelName2) {
                Intrinsics.checkNotNullParameter(channelList2, "channelList");
                Intrinsics.checkNotNullParameter(channelName2, "channelName");
                List<InterfaceC1086620eH3> list = C1086290eGW.LIZ;
                C1086290eGW.LIZ(channelList2, this.LIZ);
            }

            @Override // X.InterfaceC1086640eH5
            public final boolean isIntercept(SharePackage sharePackage2, InterfaceC1085420eF7 model2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                Intrinsics.checkNotNullParameter(model2, "model");
                if (!(model2 instanceof C1085290eEu)) {
                    return false;
                }
                if (!FamiliarStorySharePanelDouPlusHideExperiment.LIZ() && !FamiliarStorySharePanelExperiment.LIZ()) {
                    return false;
                }
                C1085290eEu c1085290eEu = (C1085290eEu) model2;
                if (!c1085290eEu.LIZIZ.isStory() || !C21629519e6.LJJJJLL(c1085290eEu.LIZIZ)) {
                    return false;
                }
                return true;
            }
        });
        c1086630eH4.LIZ(new InterfaceC1086640eH5() { // from class: X.0eGU
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.duet.getValue());

            @Override // X.InterfaceC1086640eH5
            public final void intercept(List<String> channelList2, String channelName2) {
                Intrinsics.checkNotNullParameter(channelList2, "channelList");
                Intrinsics.checkNotNullParameter(channelName2, "channelName");
                List<InterfaceC1086620eH3> list = C1086290eGW.LIZ;
                C1086290eGW.LIZ(channelList2, this.LIZ);
            }

            @Override // X.InterfaceC1086640eH5
            public final boolean isIntercept(SharePackage sharePackage2, InterfaceC1085420eF7 model2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                Intrinsics.checkNotNullParameter(model2, "model");
                if (!(model2 instanceof C1085290eEu) || !FamiliarStorySharePanelExperiment.LIZ()) {
                    return false;
                }
                C1085290eEu c1085290eEu = (C1085290eEu) model2;
                if (!c1085290eEu.LIZIZ.isStory() || C21629519e6.LJJJJLL(c1085290eEu.LIZIZ)) {
                    return false;
                }
                return true;
            }
        });
        c1086630eH4.LIZ(new InterfaceC1086640eH5() { // from class: X.0eF3
            public final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.familiar_recommend.getValue(), ChannelKey.share_to_daily.getValue(), ChannelKey.duet.getValue(), ChannelKey.playRemote.getValue());

            @Override // X.InterfaceC1086640eH5
            public final void intercept(List<String> channelList2, String channelName2) {
                Intrinsics.checkNotNullParameter(channelList2, "channelList");
                Intrinsics.checkNotNullParameter(channelName2, "channelName");
                List<InterfaceC1086620eH3> list = C1086290eGW.LIZ;
                C1086290eGW.LIZ(channelList2, this.LIZ);
            }

            @Override // X.InterfaceC1086640eH5
            public final boolean isIntercept(SharePackage sharePackage2, InterfaceC1085420eF7 model2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                Intrinsics.checkNotNullParameter(model2, "model");
                if ((model2 instanceof C1085290eEu) && TextUtils.equals(sharePackage2.getExtras().getString("from"), "ai_chat_original_page")) {
                    try {
                        if (((ISearchService) AsyncService.Companion.from(ISearchService.class).ensureReady()).LJLLLLLL(((C1085290eEu) model2).LIZIZ)) {
                            return true;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha27.subScene.AiSearchOriginalIntercept", "isint", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log(e.getMessage());
                    }
                }
                return false;
            }
        });
        c1086630eH4.LIZ(new InterfaceC1086640eH5() { // from class: X.0eGT
            @Override // X.InterfaceC1086640eH5
            public final void intercept(List<String> channelList2, String channelName2) {
                IShareChanelInterceptService iShareChanelInterceptServiceLIZ;
                Intrinsics.checkNotNullParameter(channelList2, "channelList");
                Intrinsics.checkNotNullParameter(channelName2, "channelName");
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShareChanelInterceptService.class, false);
                if (serviceFromMap != null) {
                    iShareChanelInterceptServiceLIZ = (IShareChanelInterceptService) serviceFromMap;
                } else {
                    iShareChanelInterceptServiceLIZ = DefaultShareChanelInterceptServiceImpl.LIZ();
                }
                iShareChanelInterceptServiceLIZ.intercept(channelList2, channelName2);
            }

            @Override // X.InterfaceC1086640eH5
            public final boolean isIntercept(SharePackage sharePackage2, InterfaceC1085420eF7 model2) {
                IShareChanelInterceptService iShareChanelInterceptServiceLIZ;
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                Intrinsics.checkNotNullParameter(model2, "model");
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShareChanelInterceptService.class, false);
                if (serviceFromMap != null) {
                    iShareChanelInterceptServiceLIZ = (IShareChanelInterceptService) serviceFromMap;
                } else {
                    iShareChanelInterceptServiceLIZ = DefaultShareChanelInterceptServiceImpl.LIZ();
                }
                return iShareChanelInterceptServiceLIZ.isIntercept(sharePackage2, model2);
            }
        });
        c1086630eH4.LIZ(new LongArticleIntercept());
        c1086630eH4.LIZ(new LongArticleCopyTokenIntercept());
        Iterator<InterfaceC1086640eH5> it = c1086630eH4.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1086640eH5 next = it.next();
            if (next.isIntercept(sharePackage, model)) {
                next.intercept(arrayList, channelName);
            }
            Intrinsics.checkNotNull(next);
            if (c1086630eH4.LIZ.contains(next)) {
                c1086630eH4.LIZ.remove(next);
            }
        }
        for (InterfaceC1086620eH3 interfaceC1086620eH3 : LIZ) {
            if (interfaceC1086620eH3.LIZJ(sharePackage, model)) {
                if (!interfaceC1086620eH3.LIZIZ().contains(SupportLine.channel)) {
                    LIZ(arrayList, C1086050eG8.LIZIZ);
                }
                if (!interfaceC1086620eH3.LIZIZ().contains(SupportLine.action)) {
                    LIZ(arrayList, C1086050eG8.LIZ);
                }
                if (interfaceC1086620eH3.LIZ()) {
                    LIZIZ(arrayList, interfaceC1086620eH3.getChannelList());
                } else {
                    LIZ(arrayList, interfaceC1086620eH3.getChannelList());
                }
            }
        }
        for (String str : C1086590eH0.LIZIZ) {
            if (!z) {
                C1086590eH0.LIZ.LIZJ(sharePackage, model);
            }
            arrayList.remove(str);
        }
        return arrayList;
    }
}
