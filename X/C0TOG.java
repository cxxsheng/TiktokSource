package X;

import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.draft.model.DraftEditTransferModel;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.effect.AIEffectCaptionModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.newmoment.NewMomentEnterEditParam;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.property.RecordLivePhotoOptimize;
import com.ss.android.ugc.aweme.publish.HealthScoreSwitch;
import com.ss.android.ugc.aweme.publish.UtilFunsKt;
import com.ss.android.ugc.aweme.services.composer.CreationTmpResource;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.setting.CreateEnableLimitMaxImagesCount;
import com.ss.android.ugc.aweme.setting.performance.FriendsDailyStoryPermissionChange;
import com.ss.android.ugc.aweme.setting.performance.StoryDraftConvertChangePermissionDowngrade;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.FriendsReportModifyStack;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniMiniAppModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughDataForMob;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniScanModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.model.EditScanModel;
import com.ss.android.ugc.aweme.shortvideo.model.HotSpotModel;
import com.ss.android.ugc.aweme.shortvideo.model.TTSAndVCRefIDsModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import com.ss.android.ugc.aweme.sticker.CustomizedPropInfo;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.draft.InfiniAwemeDraftSetting;
import com.ss.android.ugc.aweme.tools.infini.draft.InfiniReportModelDraftAdapter;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.gamora.editor.text.content.TextContentData;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.MicroApp;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import com.ss.ugc.aweme.creative.AudioAlgorithmModel;
import com.ss.ugc.aweme.creative.AudioModel;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.ChallengeModel;
import com.ss.ugc.aweme.creative.ContextModel;
import com.ss.ugc.aweme.creative.CutSameModel;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import com.ss.ugc.aweme.creative.DuetModel;
import com.ss.ugc.aweme.creative.DyLiteParams;
import com.ss.ugc.aweme.creative.GameModel;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.ss.ugc.aweme.creative.MVModel;
import com.ss.ugc.aweme.creative.NewMomentDraftModel;
import com.ss.ugc.aweme.creative.NoteEditModel;
import com.ss.ugc.aweme.creative.OriginTextModel;
import com.ss.ugc.aweme.creative.PermissionModel;
import com.ss.ugc.aweme.creative.PropModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.PublishSafeModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.creative.RecordModel;
import com.ss.ugc.aweme.creative.RecordPropModel;
import com.ss.ugc.aweme.creative.RedPacketModel;
import com.ss.ugc.aweme.creative.ReportModel;
import com.ss.ugc.aweme.creative.ScanObjectModel;
import com.ss.ugc.aweme.creative.SecurityModel;
import com.ss.ugc.aweme.creative.ShareModel;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.ss.ugc.aweme.creative.ShootModel;
import com.ss.ugc.aweme.creative.SmartScanModel;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import com.ss.ugc.aweme.creative.VideoModel;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.ss.ugc.aweme.social.SocialData;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TOG, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TOG {
    public static final List LIZ(final CreationData creationData, final AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        final AwemeDraftModel awemeDraftModelLJJIJ = awemeDraft.LJJIJ();
        final MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getContext();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setContext((ContextModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getSocial();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setSocial((SocialData) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$3
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getPoi();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setPoi((POIModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl4 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$4
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getPublish();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setPublish((PublishModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl5 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$6
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getRecordModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setRecordModel((RecordModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl6 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$7
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getPermission();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setPermission((PermissionModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl7 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$8
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getCommerce();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setCommerce((CommerceModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl8 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$9
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getShare();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setShare((ShareModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl9 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$10
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getShoot();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setShoot((ShootModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl10 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$11
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getBeauty();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setBeauty((BeautyModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl11 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$12
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getShareToStoryModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setShareToStoryModel((ShareToStoryModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl12 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$13
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getChallenge();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setChallenge((ChallengeModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl13 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$14
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getQuickStory();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setQuickStory((QuickStoryModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl14 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$15
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getRedPacket();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setRedPacket((RedPacketModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl15 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$16
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getDyLiteParams();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setDyLiteParams((DyLiteParams) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl16 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$17
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getUnModifyPublishParams();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setUnModifyPublishParams((UnModifyPublishParams) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl17 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$18
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getLive();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setLive((LiveModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl18 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$19
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getSecurity();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setSecurity((SecurityModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl19 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$20
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getProp();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setProp((PropModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl20 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$21
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getAudioAlgorithm();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setAudioAlgorithm((AudioAlgorithmModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl21 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$22
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getNearby();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setNearby((NearbyModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl22 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$23
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getGame();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setGame((GameModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl23 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$24
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getMicroApp();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setMicroApp((MicroApp) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl24 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$25
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getSmartScanModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setSmartScanModel((SmartScanModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl25 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$26
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getScanObjectModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setScanObjectModel((ScanObjectModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl26 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$27
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getLivePhotoDraftModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setLivePhotoDraftModel((LivePhotoDraftModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl27 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$28
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getAudio();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setAudio((AudioModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl28 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$29
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getVideo();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setVideo((VideoModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl29 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$30
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getMv();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setMv((MVModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl30 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$31
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getCutsame();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setCutsame((CutSameModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl31 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$32
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getSmartVideo();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setSmartVideo((SmartVideoModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl32 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$33
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getDuet();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setDuet((DuetModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl33 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$34
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getNewMomentDraftModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setNewMomentDraftModel((NewMomentDraftModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl34 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$35
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getAdvanceEditorModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setAdvanceEditorModel((AdvanceEditorModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl35 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$36
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getOriginTextModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setOriginTextModel((OriginTextModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl36 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$37
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getRecordInspireModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setRecordInspireModel((RecordInspireModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl37 = new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$38
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getDemonstrationContent();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setDemonstrationContent((DemonstrationContent) obj);
            }
        };
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new AbstractC749260TKn<ContextModel>(mutablePropertyReference0Impl, creationData) { // from class: X.0TOT
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                EditContextModel editContextModel = this.LIZIZ.getEditContextModel();
                editContextModel.setDraftType(CreationReviewerExtKt.LJJJJI(this.LIZIZ));
                editContextModel.setCreateAppVersion(String.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LJFF()));
                return editContextModel;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                boolean z;
                CreationData creationData2 = this.LIZIZ;
                EditContextModel editContextModel = (EditContextModel) AbstractC749260TKn.LJFF(EditContextModel.class, obj);
                if (CreateEnableLimitMaxImagesCount.INSTANCE.open()) {
                    if (this.LIZIZ.getEditorData().getPackData().size() > CreateEnableLimitMaxImagesCount.getValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    editContextModel.setPackCountExceedLimit(z);
                }
                creationData2.setEditContextModel(editContextModel);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "ContextModel";
            }
        }, new AbstractC749260TKn<SocialData>(mutablePropertyReference0Impl2, creationData) { // from class: X.0TKv
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getSocialData();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                this.LIZIZ.setSocialData((SocialData) obj);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl2, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl2, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "SocialData";
            }
        }, new AbstractC749260TKn<POIModel>(mutablePropertyReference0Impl3, creationData) { // from class: X.0TFp
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getPOIModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                this.LIZIZ.setPOIModel((POIModel) obj);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl3, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl3, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "POIModel";
            }
        }, new AbstractC749260TKn<PublishModel>(mutablePropertyReference0Impl4, creationData) { // from class: X.0TJx
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                PublishModel publishModel = this.LIZIZ.getPublishModel();
                publishModel.setHotSpotWord(this.LIZIZ.getHotSpotModel().getHotSpotTag());
                return publishModel;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                String string;
                PublishSafeModel publishSafeModel;
                PublishModel publishModel = (PublishModel) obj;
                PublishModel publishModel2 = this.LIZIZ.getPublishModel();
                this.LIZIZ.setPublishModel(publishModel);
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("publish model convert from draft, ");
                if (publishModel != null) {
                    string = publishModel.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                ToolsLogUtil.i(c1339120kqJ, "PublishModel", StringBuilderCache.release(sb));
                PublishSafeModel publishSafeModel2 = publishModel2.getPublishSafeModel();
                if (publishSafeModel2 != null && (publishSafeModel = this.LIZIZ.getPublishModel().getPublishSafeModel()) != null) {
                    UtilFunsKt.LIZ(publishSafeModel, publishSafeModel2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl4, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl4, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "PublishModel";
            }
        }, new InfiniReportModelDraftAdapter(new MutablePropertyReference0Impl(awemeDraftModelLJJIJ) { // from class: com.ss.android.ugc.aweme.tools.infini.draft.CreationDataDraftAdapterListKt$getCreationDataDraftAdapterList$awemeDraftModelList$5
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AwemeDraftModel) this.receiver).getReport();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AwemeDraftModel) this.receiver).setReport((ReportModel) obj);
            }
        }, creationData), new AbstractC749260TKn<RecordModel>(mutablePropertyReference0Impl5, creationData) { // from class: X.0TFZ
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                RecordModel recordModel = this.LIZIZ.getRecordModel();
                if (!HealthScoreSwitch.LIZ().LIZJ()) {
                    recordModel.setCreationSourceFrom(null);
                }
                return recordModel;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                RecordModel recordModel = (RecordModel) obj;
                CreationData creationData2 = this.LIZIZ;
                if (recordModel != null) {
                    if (!HealthScoreSwitch.LIZ().LIZJ()) {
                        recordModel.setCreationSourceFrom(null);
                    }
                } else {
                    recordModel = null;
                }
                creationData2.setRecordModel(recordModel);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl5, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl5, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "RecordModel";
            }
        }, new AbstractC749260TKn<PermissionModel>(mutablePropertyReference0Impl6, creationData) { // from class: X.0TFc
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getEditPermissionModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                this.LIZIZ.setEditPermissionModel((EditPermissionModel) AbstractC749260TKn.LJFF(EditPermissionModel.class, obj), AwemePermissionModifierTag.CONVERT_FROM_DRAFT);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl6, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl6, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "PermissionModel";
            }
        }, new AbstractC749260TKn<CommerceModel>(mutablePropertyReference0Impl7, creationData) { // from class: X.0TFo
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getCommerceModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                this.LIZIZ.setCommerceModel((CommerceModel) obj);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl7, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl7, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "CommerceModel";
            }
        }, new AbstractC749260TKn<ShareModel>(mutablePropertyReference0Impl8, creationData) { // from class: X.0TKM
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getShareModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                this.LIZIZ.setShareModel((EditShareModel) AbstractC749260TKn.LJFF(EditShareModel.class, obj));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl8, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl8, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "ShareModel";
            }
        }, new AbstractC749260TKn<ShootModel>(mutablePropertyReference0Impl9, creationData) { // from class: X.0TN1
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                CustomizedPropInfo customizedPropInfo;
                String customizedPropId;
                ShootModel draftShootModel = this.LIZIZ.getShootModel().getDraftShootModel();
                ShootModel shootModel = new ShootModel(new ArrayList(), null, 0, null, null, new ArrayList(), null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null);
                shootModel.setVideoSegmentsdesc(draftShootModel.getVideoSegmentsdesc());
                shootModel.setLastCameraPosition(draftShootModel.getLastCameraPosition());
                shootModel.setStickerId(this.LIZIZ.getRecordPropModel().getPropId());
                shootModel.setCameraLensInfo(draftShootModel.getCameraLensInfo());
                shootModel.setSupportRetake(draftShootModel.getSupportRetake());
                shootModel.setPic2videoSource(draftShootModel.getPic2videoSource());
                shootModel.setCountDownModes(draftShootModel.getCountDownModes());
                shootModel.setCurFilerLabels(draftShootModel.getCurFilerLabels());
                shootModel.setCurFilterIds(draftShootModel.getCurFilterIds());
                shootModel.setVideoSpeed(draftShootModel.getVideoSpeed());
                shootModel.setCameraIds(draftShootModel.getCameraIds());
                ArrayList<String> arrayList = this.LIZIZ.messageBubbleTexts;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                shootModel.setMessageBubbleText(arrayList);
                ArrayList<String> arrayList2 = this.LIZIZ.arTextList;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                shootModel.setArText(arrayList2);
                List<CustomizedPropInfo> customPropInfo = this.LIZIZ.getRecordPropModel().getCustomPropInfo();
                if (customPropInfo != null && (!customPropInfo.isEmpty()) && (customizedPropId = (customizedPropInfo = customPropInfo.get(0)).getCustomizedPropId()) != null && (!StringsKt__StringsKt.isBlank(customizedPropId))) {
                    shootModel.setTemplatePropId(customizedPropInfo.getTemplatePropId());
                    shootModel.setCustomizedPropId(customizedPropInfo.getCustomizedPropId());
                    shootModel.setCustomizedPropIconPath(customizedPropInfo.getCustomizedPropIconPath());
                    shootModel.setCustomizedPropPath(customizedPropInfo.getCustomizedPropPath());
                    shootModel.setDiyType(customizedPropInfo.getDiyType());
                    shootModel.setCustomizedBusinessExtra(customizedPropInfo.getBusinessExtra());
                }
                return shootModel;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                ShootModel shootModel = (ShootModel) obj;
                if (shootModel != null) {
                    this.LIZIZ.getShootModel().setDraftShootModel(shootModel);
                    this.LIZIZ.getRecordPropModel().setPropId(shootModel.getStickerId());
                    this.LIZIZ.messageBubbleTexts = new ArrayList<>(shootModel.getMessageBubbleText());
                    this.LIZIZ.arTextList = new ArrayList<>(shootModel.getArText());
                    if (shootModel.getCustomizedPropId() != null && (!StringsKt__StringsKt.isBlank(r0))) {
                        CustomizedPropInfo customizedPropInfo = new CustomizedPropInfo();
                        customizedPropInfo.setTemplatePropId(shootModel.getTemplatePropId());
                        customizedPropInfo.setCustomizedPropId(shootModel.getCustomizedPropId());
                        customizedPropInfo.setCustomizedPropIconPath(shootModel.getCustomizedPropIconPath());
                        customizedPropInfo.setCustomizedPropPath(shootModel.getCustomizedPropPath());
                        customizedPropInfo.setDiyType(shootModel.getDiyType());
                        customizedPropInfo.setBusinessExtra(shootModel.getCustomizedBusinessExtra());
                        this.LIZIZ.getRecordPropModel().setCustomPropInfo(CollectionsKt__CollectionsKt.arrayListOf(customizedPropInfo));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl9, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl9, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "ShootModel2";
            }
        }, new AbstractC749260TKn<BeautyModel>(mutablePropertyReference0Impl10, creationData) { // from class: X.0TN9
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getBeautyModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                BeautyModel beautyModel = (BeautyModel) obj;
                CreationData creationData2 = this.LIZIZ;
                if (beautyModel == null) {
                    beautyModel = new BeautyModel(null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, new ArrayList(), 0, 0, -1, new ArrayList(), null);
                }
                creationData2.setBeautyModel(beautyModel);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl10, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl10, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "BeautyModel";
            }
        }, new AbstractC749260TKn<ShareToStoryModel>(mutablePropertyReference0Impl11, creationData) { // from class: X.0TPq
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                ShareToStoryModel shareToStoryModel = this.LIZIZ.getShareToStoryModel();
                if (shareToStoryModel == null) {
                    return null;
                }
                ShareToStoryModel shareToStoryModel2 = (ShareToStoryModel) C2325508x8.LIZ(C2325508x8.LIZJ(shareToStoryModel), ShareToStoryModel.class);
                if (shareToStoryModel2 != null) {
                    shareToStoryModel2.setQuickShareToStoryPublish(null);
                    shareToStoryModel2.setQuickShareToEditPage(null);
                    shareToStoryModel2.setPreCreationId(null);
                    shareToStoryModel2.setRemoteVideoResourceId(null);
                    shareToStoryModel2.setOriginVideoResourceId(null);
                }
                return shareToStoryModel2;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                Boolean boolIsQuickShareToStoryPublish;
                Boolean boolIsQuickShareToEditPage;
                String preCreationId;
                String remoteVideoResourceId;
                ShareToStoryModel shareToStoryModel = (ShareToStoryModel) obj;
                if (shareToStoryModel != null) {
                    ShareToStoryModel shareToStoryModel2 = this.LIZIZ.getShareToStoryModel();
                    String originVideoResourceId = null;
                    if (shareToStoryModel2 != null) {
                        boolIsQuickShareToStoryPublish = shareToStoryModel2.isQuickShareToStoryPublish();
                    } else {
                        boolIsQuickShareToStoryPublish = null;
                    }
                    shareToStoryModel.setQuickShareToStoryPublish(boolIsQuickShareToStoryPublish);
                    ShareToStoryModel shareToStoryModel3 = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel3 != null) {
                        boolIsQuickShareToEditPage = shareToStoryModel3.isQuickShareToEditPage();
                    } else {
                        boolIsQuickShareToEditPage = null;
                    }
                    shareToStoryModel.setQuickShareToEditPage(boolIsQuickShareToEditPage);
                    ShareToStoryModel shareToStoryModel4 = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel4 != null) {
                        preCreationId = shareToStoryModel4.getPreCreationId();
                    } else {
                        preCreationId = null;
                    }
                    shareToStoryModel.setPreCreationId(preCreationId);
                    ShareToStoryModel shareToStoryModel5 = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel5 != null) {
                        remoteVideoResourceId = shareToStoryModel5.getRemoteVideoResourceId();
                    } else {
                        remoteVideoResourceId = null;
                    }
                    shareToStoryModel.setRemoteVideoResourceId(remoteVideoResourceId);
                    ShareToStoryModel shareToStoryModel6 = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel6 != null) {
                        originVideoResourceId = shareToStoryModel6.getOriginVideoResourceId();
                    }
                    shareToStoryModel.setOriginVideoResourceId(originVideoResourceId);
                }
                this.LIZIZ.setShareToStoryModel(shareToStoryModel);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl11, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl11, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "ShareToStoryModel";
            }
        }, new AbstractC749260TKn<ChallengeModel>(mutablePropertyReference0Impl12, creationData) { // from class: X.0TOI
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                EditChallengeModel editChallengeModel = this.LIZIZ.getEditChallengeModel();
                editChallengeModel.setRecordChallenge(C1346870l2o.LIZ(this.LIZIZ.getEditChallengeModel().getChallengeFromChallengePage()));
                return editChallengeModel;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                AVChallenge aVChallengeApply;
                ChallengeModel challengeModel = (ChallengeModel) AbstractC749260TKn.LJFF(EditChallengeModel.class, obj);
                CreationData creationData2 = this.LIZIZ;
                EditChallengeModel editChallengeModel = new EditChallengeModel();
                editChallengeModel.setChallengeList(challengeModel.getChallengeList());
                editChallengeModel.setStickerChallenge(challengeModel.getStickerChallenge());
                if (challengeModel.getRecordChallenge() != null) {
                    C1346840l2l c1346840l2l = C1346840l2l.a;
                    Challenge recordChallenge = challengeModel.getRecordChallenge();
                    if (recordChallenge != null) {
                        aVChallengeApply = c1346840l2l.apply(recordChallenge);
                    } else {
                        aVChallengeApply = null;
                    }
                    editChallengeModel.setChallengeFromChallengePage(aVChallengeApply);
                }
                editChallengeModel.setChallengeCenter(challengeModel.getChallengeCenter());
                creationData2.setEditChallengeModel(editChallengeModel);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl12, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl12, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "ChallengeModel";
            }
        }, new AbstractC749260TKn<QuickStoryModel>(mutablePropertyReference0Impl13, creationData) { // from class: X.0TFY
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getQuickStoryModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                Integer num;
                String shootWay;
                QuickStoryModel quickStoryModel = (QuickStoryModel) obj;
                if (FriendsDailyStoryPermissionChange.INSTANCE.isOpen()) {
                    if (quickStoryModel != null) {
                        if (((Boolean) StoryDraftConvertChangePermissionDowngrade.LIZ.getValue()).booleanValue()) {
                            this.LIZIZ.setQuickStoryModel(quickStoryModel, AwemePermissionModifierTag.STORY_DRAFT_CONVERT_NEW);
                            AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.STORY_CONVERT_FROM_DRAFT_CHECK;
                            String creationId = this.LIZIZ.getEditContextModel().getCreationId();
                            if (creationId == null) {
                                creationId = C500380Jd3.LIZ();
                            }
                            Integer numLJFF = C748930TJg.LJFF(new C745360T5n(awemePermissionDependScene, creationId), quickStoryModel);
                            if (numLJFF != null) {
                                C748950TJi c748950TJi = C748950TJi.LIZIZ;
                                if (!c748950TJi.LJIJJ(numLJFF)) {
                                    AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.STORY_CONVERT_FROM_DRAFT_CHECK;
                                    String creationId2 = this.LIZIZ.getEditContextModel().getCreationId();
                                    if (creationId2 == null) {
                                        creationId2 = C500380Jd3.LIZ();
                                    }
                                    C1FTD c1ftd = new C1FTD(awemePermissionModifierTag, creationId2, C535410KsS.LIZ("story_convert_from_draft_check"));
                                    C748930TJg.LJIIJJI(c748950TJi.LJIIL(), c1ftd, this.LIZIZ.getQuickStoryModel());
                                    Integer numValueOf = Integer.valueOf(c748950TJi.LJIIL());
                                    EditReportModel editReportModel = this.LIZIZ.getEditReportModel();
                                    if (editReportModel != null) {
                                        shootWay = editReportModel.getShootWay();
                                    } else {
                                        shootWay = null;
                                    }
                                    c748950TJi.LIZLLL(c1ftd, numLJFF, numValueOf, shootWay);
                                }
                            }
                        } else {
                            AwemePermissionDependScene awemePermissionDependScene2 = AwemePermissionDependScene.STORY_CONVERT_FROM_DRAFT_CHECK;
                            Integer numLJFF2 = C748930TJg.LJFF(new C745360T5n(awemePermissionDependScene2, ""), quickStoryModel);
                            QuickStoryModel quickStoryModel2 = this.LIZIZ.getQuickStoryModel();
                            String creationId3 = this.LIZIZ.getEditContextModel().getCreationId();
                            if (creationId3 == null) {
                                creationId3 = C500380Jd3.LIZ();
                            }
                            Integer numLJFF3 = C748930TJg.LJFF(new C745360T5n(awemePermissionDependScene2, creationId3), quickStoryModel2);
                            if (numLJFF3 != null && !Intrinsics.areEqual(numLJFF3, numLJFF2) && numLJFF3.intValue() != 0) {
                                num = 1;
                            } else {
                                num = numLJFF2;
                            }
                            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                            String str = this.LIZJ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("convert from draft，targetPermission = ");
                            sb.append(numLJFF2);
                            sb.append(", tempPermission = ");
                            sb.append(numLJFF3);
                            sb.append(", resultPermission = ");
                            sb.append(num);
                            ToolsLogUtil.i(c1339120kqJ, str, StringBuilderCache.release(sb));
                            CreationData creationData2 = this.LIZIZ;
                            AwemePermissionModifierTag awemePermissionModifierTag2 = AwemePermissionModifierTag.STORY_CONVERT_FROM_DRAFT_CHECK;
                            String creationId4 = creationData2.getEditContextModel().getCreationId();
                            if (creationId4 == null) {
                                creationId4 = C500380Jd3.LIZ();
                            }
                            C1FTD c1ftd2 = new C1FTD(awemePermissionModifierTag2, creationId4, C535410KsS.LIZ("story_convert_from_draft_check"));
                            if (num == null) {
                                C748940TJh.LIZIZ.LJJIIJZLJL(c1ftd2, quickStoryModel);
                            } else {
                                C748930TJg.LJIIJJI(num.intValue(), c1ftd2, quickStoryModel);
                            }
                            creationData2.setQuickStoryModel(quickStoryModel, AwemePermissionModifierTag.STORY_DRAFT_CONVERT);
                        }
                        if (FriendsReportModifyStack.INSTANCE.isOpen()) {
                            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                            StringBuilder sb2 = new StringBuilder("storyModel: 24Story:");
                            sb2.append(this.LIZIZ.getQuickStoryModel().is24Story());
                            sb2.append("permission:");
                            QuickStoryModel quickStoryModel3 = this.LIZIZ.getQuickStoryModel();
                            AwemePermissionDependScene awemePermissionDependScene3 = AwemePermissionDependScene.STORY_CONVERT_FROM_DRAFT_CHECK;
                            String creationId5 = this.LIZIZ.getEditContextModel().getCreationId();
                            if (creationId5 == null) {
                                creationId5 = C500380Jd3.LIZ();
                            }
                            sb2.append(C748930TJg.LJFF(new C745360T5n(awemePermissionDependScene3, creationId5), quickStoryModel3));
                            sb2.append("dontShareList: ");
                            QuickStoryModel quickStoryModel4 = this.LIZIZ.getQuickStoryModel();
                            String creationId6 = this.LIZIZ.getEditContextModel().getCreationId();
                            if (creationId6 == null) {
                                creationId6 = C500380Jd3.LIZ();
                            }
                            sb2.append(CollectionsKt___CollectionsKt.joinToString$default(C748930TJg.LIZJ(new C745360T5n(awemePermissionDependScene3, creationId6), quickStoryModel4), null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(610), 31, null));
                            sb2.append(Log.getStackTraceString(new Exception()));
                            ToolsLogUtil.i(c1339120kqJ2, "QuickStoryDraftDataParser convertFromDraft", sb2.toString());
                            return;
                        }
                        return;
                    }
                    return;
                }
                CreationData creationData3 = this.LIZIZ;
                if (quickStoryModel == null) {
                    quickStoryModel = new QuickStoryModel(0, false, null, null, new ArrayList(), null, null, null, null, null, null, null, null);
                }
                creationData3.setQuickStoryModel(quickStoryModel, AwemePermissionModifierTag.STORY_DRAFT_CONVERT_OLD);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl13, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl13, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "QuickStoryModel";
            }
        }, new AbstractC749260TKn<RedPacketModel>(mutablePropertyReference0Impl14, creationData) { // from class: X.0TNj
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getRedPacketModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                RedPacketModel redPacketModel = (RedPacketModel) obj;
                CreationData creationData2 = this.LIZIZ;
                if (redPacketModel == null) {
                    redPacketModel = new RedPacketModel(null, null);
                }
                creationData2.setRedPacketModel(redPacketModel);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl14, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl14, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "RedPacketModel";
            }
        }, new AbstractC749260TKn<DyLiteParams>(mutablePropertyReference0Impl15, creationData) { // from class: X.0TNK
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getDyLiteParams();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                this.LIZIZ.setDyLiteParams((DyLiteParams) obj);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl15, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl15, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "DyLiteParams";
            }
        }, new AbstractC749260TKn<UnModifyPublishParams>(mutablePropertyReference0Impl16, creationData) { // from class: X.0TML
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                InfiniPassThroughData passThroughData = this.LIZIZ.getPassThroughData();
                if (passThroughData != null) {
                    return passThroughData.getUnModifyPublishParams();
                }
                return null;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                Map<PassDataType, ComposerPassData> composerPassData;
                UnModifyPublishParams unModifyPublishParams = (UnModifyPublishParams) obj;
                boolean zBooleanValue = ((Boolean) InfiniAwemeDraftSetting.LIZ.getValue()).booleanValue();
                InfiniPassThroughData passThroughData = this.LIZIZ.getPassThroughData();
                if (passThroughData != null) {
                    composerPassData = passThroughData.getComposerPassData();
                } else {
                    composerPassData = null;
                }
                CreationData creationData2 = this.LIZIZ;
                InfiniPassThroughData infiniPassThroughData = new InfiniPassThroughData(null, null, null, null, null, null, "", 0, null, null, null, 0, 0, "", null, null, false, -1, new InfiniPassThroughDataForMob("", ""), "", "", Boolean.FALSE, 0, null, null, false, false, 0L, "", null, null);
                infiniPassThroughData.setUnModifyPublishParams(unModifyPublishParams);
                if (zBooleanValue) {
                    infiniPassThroughData.setComposerPassData(composerPassData);
                }
                creationData2.setPassThroughData(infiniPassThroughData);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl16, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl16, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "UnModifyPublishParams";
            }
        }, new AbstractC749260TKn<LiveModel>(mutablePropertyReference0Impl17, creationData) { // from class: X.0TND
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getLiveModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                LiveModel liveModel = (LiveModel) obj;
                if (liveModel != null) {
                    this.LIZIZ.setLiveModel(liveModel);
                    this.LIZIZ.setType(C748290TGu.LIZIZ(liveModel));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl17, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl17, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "LiveModel";
            }
        }, new AbstractC749260TKn<SecurityModel>(mutablePropertyReference0Impl18, creationData) { // from class: X.0TOF
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                String photoExtractOriginFramePath;
                String strSubstringAfter$default;
                List<String> arrayList;
                String photoExtractOriginSubFramePath;
                String json = null;
                String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(this.LIZIZ.getEditContextModel().getCreationId(), null);
                SecurityModel securityModel = (SecurityModel) this.LIZ.get();
                if (securityModel == null) {
                    securityModel = new SecurityModel(null, null, null, null, null, new ArrayList(), null, null, null, new ArrayList());
                }
                CreationParamsConfig creationParamsConfig = this.LIZIZ.getSafeData().getCreationParamsConfig();
                if (creationParamsConfig != null) {
                    photoExtractOriginFramePath = creationParamsConfig.getPhotoExtractOriginFramePath();
                } else {
                    photoExtractOriginFramePath = null;
                }
                securityModel.setShootPhotoFramePath(photoExtractOriginFramePath);
                securityModel.setExtractFramesModel(this.LIZIZ.getSafeData().cloneExtractFramesModel());
                securityModel.setNeedUploadAudioFrames(Boolean.valueOf(this.LIZIZ.getSafeData().getNeedUploadAudioFrame()));
                CreationParamsConfig creationParamsConfig2 = this.LIZIZ.getSafeData().getCreationParamsConfig();
                if (creationParamsConfig2 != null && (photoExtractOriginSubFramePath = creationParamsConfig2.getPhotoExtractOriginSubFramePath()) != null) {
                    strSubstringAfter$default = StringsKt__StringsKt.substringAfter$default(photoExtractOriginSubFramePath, strLIZIZ, (String) null, 2, (Object) null);
                } else {
                    strSubstringAfter$default = null;
                }
                securityModel.setSecondShootPhotoFramePath(strSubstringAfter$default);
                try {
                    json = GsonUtil.toJson(this.LIZIZ.getSafeData().getImagesExtraUploadText());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.dr.inf46", "con1tdr", "java/lang/Exception", ProfileManager.VERSION);
                }
                securityModel.setImagesExtraUploadText(json);
                List<String> imagesExtraUploadFrames = this.LIZIZ.getSafeData().getImagesExtraUploadFrames();
                if (imagesExtraUploadFrames == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) imagesExtraUploadFrames)) == null) {
                    arrayList = new ArrayList<>();
                }
                securityModel.setImagesExtraUploadFrames(arrayList);
                return securityModel;
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
            @Override // X.InterfaceC749250TKm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(java.lang.Object r8) {
                /*
                    r7 = this;
                    com.ss.ugc.aweme.creative.SecurityModel r8 = (com.ss.ugc.aweme.creative.SecurityModel) r8
                    if (r8 == 0) goto Ld6
                    X.0Tsv r0 = X.C2268221DjV.LIZ()
                    X.0Sdf r1 = r0.LJJIJL()
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r7.LIZIZ
                    com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()
                    java.lang.String r0 = r0.getCreationId()
                    r5 = 0
                    java.lang.String r2 = r1.LIZIZ(r0, r5)
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r7.LIZIZ
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniSecurityData r0 = r0.getSafeData()
                    com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig r0 = r0.getCreationParamsConfig()
                    if (r0 != 0) goto L35
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r7.LIZIZ
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniSecurityData r1 = r0.getSafeData()
                    com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig r0 = new com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig
                    r0.<init>()
                    r1.setCreationParamsConfig(r0)
                L35:
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r7.LIZIZ
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniSecurityData r0 = r0.getSafeData()
                    com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig r1 = r0.getCreationParamsConfig()
                    if (r1 == 0) goto L48
                    java.lang.String r0 = r8.getShootPhotoFramePath()
                    r1.setPhotoExtractOriginFramePath(r0)
                L48:
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r7.LIZIZ
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniSecurityData r1 = r0.getSafeData()
                    com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel r0 = r8.getExtractFramesModel()
                    r1.setExtractFramesModel(r0)
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r7.LIZIZ
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniSecurityData r1 = r0.getSafeData()
                    java.lang.Boolean r0 = r8.getNeedUploadAudioFrames()
                    if (r0 == 0) goto L97
                    boolean r0 = r0.booleanValue()
                L65:
                    r1.setNeedUploadAudioFrame(r0)
                    java.lang.String r0 = r8.getSecondShootPhotoFramePath()
                    if (r0 == 0) goto L90
                    int r0 = r0.length()
                    if (r0 == 0) goto L90
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r7.LIZIZ
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniSecurityData r0 = r0.getSafeData()
                    com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig r1 = r0.getCreationParamsConfig()
                    if (r1 == 0) goto L90
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>()
                    java.lang.String r0 = r8.getSecondShootPhotoFramePath()
                    java.lang.String r0 = O.O.C(r2, r0)
                    r1.setPhotoExtractOriginSubFramePath(r0)
                L90:
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r7.LIZIZ
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniSecurityData r6 = r0.getSafeData()
                    goto L99
                L97:
                    r0 = 0
                    goto L65
                L99:
                    java.lang.String r1 = r8.getImagesExtraUploadText()     // Catch: java.lang.Exception -> Lb0
                    java.lang.Class<java.util.Map> r0 = java.util.Map.class
                    java.lang.Object r1 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Exception -> Lb0
                    java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Exception -> Lb0
                    if (r1 == 0) goto Lbc
                    boolean r0 = r1.isEmpty()     // Catch: java.lang.Exception -> Lb0
                    r0 = r0 ^ 1
                    if (r0 == 0) goto Lbc
                    goto Lbd
                Lb0:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.t.inf.dr.inf46"
                    java.lang.String r0 = "con1fdr"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                Lbc:
                    r1 = r5
                Lbd:
                    r6.setImagesExtraUploadText(r1)
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r7.LIZIZ
                    com.ss.android.ugc.aweme.shortvideo.infini.InfiniSecurityData r2 = r0.getSafeData()
                    java.util.List r1 = r8.getImagesExtraUploadFrames()
                    boolean r0 = r1.isEmpty()
                    r0 = r0 ^ 1
                    if (r0 == 0) goto Ld3
                    r5 = r1
                Ld3:
                    r2.setImagesExtraUploadFrames(r5)
                Ld6:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0TOF.LJ(java.lang.Object):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl18, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl18, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "SecurityModel";
            }
        }, new AbstractC749260TKn<PropModel>(mutablePropertyReference0Impl19, creationData) { // from class: X.0TMM
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                PropModel propModel = new PropModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                propModel.setFromPropId(this.LIZIZ.getRecordPropModel().getFromPropEffectId());
                propModel.setDefaultProp(this.LIZIZ.getRecordPropModel().isDefaultProp());
                propModel.setMultiSegmentPropClipsInfo(this.LIZIZ.getRecordPropModel().getMultiSegmentPropClipsInfo());
                propModel.setFromPropEffectParentId(this.LIZIZ.getRecordPropModel().getFromPropEffectParentId());
                propModel.setStickerinfo(this.LIZIZ.getStickerInfo());
                propModel.setPropCardPosition(Integer.valueOf(this.LIZIZ.getRecordPropModel().getPropCardPosition()));
                propModel.setFromCustomizedId(this.LIZIZ.getRecordPropModel().getFromCustomizedPropId());
                propModel.setDefaultContent(this.LIZIZ.getRecordPropModel().isDefaultContent());
                propModel.setFromDiyProp(this.LIZIZ.getRecordPropModel().isFromDiyProp());
                propModel.setStoryGuidePlusIconType(this.LIZIZ.getPassThroughData().getPlusIconType());
                propModel.setAigcSyncPropMode(this.LIZIZ.getRecordPropModel().isAigcSyncPropMode());
                propModel.setAigcSyncPropPhotoPath(this.LIZIZ.getRecordPropModel().getAigcSyncPropPhotoPath());
                propModel.setPropProvider(this.LIZIZ.getStickerInfo().getPropProvider());
                propModel.setPropZipSize(this.LIZIZ.getStickerInfo().getPropZipSize());
                propModel.setEditInsertPropParam(this.LIZIZ.getRecordPropModel().getEditInsertPropParam());
                propModel.setRecordStickerModel(this.LIZIZ.getRecordPropModel().getRecordStickerModel());
                return propModel;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                int iIntValue;
                PropModel propModel = (PropModel) obj;
                if (propModel != null) {
                    RecordPropModel recordPropModel = this.LIZIZ.getRecordPropModel();
                    recordPropModel.setFromPropEffectId(propModel.getFromPropId());
                    String strIsDefaultProp = propModel.isDefaultProp();
                    String str = "0";
                    if (strIsDefaultProp == null) {
                        strIsDefaultProp = "0";
                    }
                    recordPropModel.setDefaultProp(strIsDefaultProp);
                    recordPropModel.setMultiSegmentPropClipsInfo(propModel.getMultiSegmentPropClipsInfo());
                    recordPropModel.setFromPropEffectParentId(propModel.getFromPropEffectParentId());
                    Integer propCardPosition = propModel.getPropCardPosition();
                    if (propCardPosition != null) {
                        iIntValue = propCardPosition.intValue();
                    } else {
                        iIntValue = 1;
                    }
                    recordPropModel.setPropCardPosition(iIntValue);
                    String strIsDefaultContent = propModel.isDefaultContent();
                    if (strIsDefaultContent == null) {
                        strIsDefaultContent = "0";
                    }
                    recordPropModel.setDefaultContent(strIsDefaultContent);
                    String strIsFromDiyProp = propModel.isFromDiyProp();
                    if (strIsFromDiyProp != null) {
                        str = strIsFromDiyProp;
                    }
                    recordPropModel.setFromDiyProp(str);
                    recordPropModel.setFromCustomizedPropId(propModel.getFromCustomizedId());
                    recordPropModel.setAigcSyncPropMode(propModel.isAigcSyncPropMode());
                    recordPropModel.setAigcSyncPropPhotoPath(propModel.getAigcSyncPropPhotoPath());
                    recordPropModel.setEditInsertPropParam(propModel.getEditInsertPropParam());
                    recordPropModel.setRecordStickerModel(propModel.getRecordStickerModel());
                    this.LIZIZ.setStickerInfo(propModel.getStickerinfo());
                    InfiniPassThroughData passThroughData = this.LIZIZ.getPassThroughData();
                    String storyGuidePlusIconType = propModel.getStoryGuidePlusIconType();
                    if (storyGuidePlusIconType == null) {
                        storyGuidePlusIconType = "";
                    }
                    passThroughData.setPlusIconType(storyGuidePlusIconType);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl19, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl19, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "PropModel";
            }
        }, new AbstractC749260TKn<AudioAlgorithmModel>(mutablePropertyReference0Impl20, creationData) { // from class: X.0TNC
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getAudioAlgorithmModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                AudioAlgorithmModel audioAlgorithmModel = (AudioAlgorithmModel) obj;
                if (audioAlgorithmModel != null) {
                    this.LIZIZ.setAudioAlgorithmModel(audioAlgorithmModel);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl20, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl20, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "AudioAlgorithmModel";
            }
        }, new AbstractC749260TKn<NearbyModel>(mutablePropertyReference0Impl21, creationData) { // from class: X.0TKE
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.nearbyModel;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                NearbyModel nearbyModel = (NearbyModel) obj;
                if (nearbyModel != null) {
                    this.LIZIZ.nearbyModel = nearbyModel;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl21, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl21, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "NearbyModel";
            }
        }, new AbstractC749260TKn<GameModel>(mutablePropertyReference0Impl22, creationData) { // from class: X.0TN4
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getEditGameModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                GameModel gameModel = (GameModel) obj;
                if (gameModel != null) {
                    CreationData creationData2 = this.LIZIZ;
                    EditGameModel editGameModel = new EditGameModel();
                    editGameModel.setGame(gameModel.isGame());
                    editGameModel.setScore(gameModel.getScore());
                    creationData2.setEditGameModel(editGameModel);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl22, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl22, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "GameModel";
            }
        }, new AbstractC749260TKn<MicroApp>(mutablePropertyReference0Impl23, creationData) { // from class: X.0TOL
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                String appId;
                MicroApp microApp = new MicroApp(null, null, null);
                MicroAppModel microAppModel = this.LIZIZ.getMiniAppModel().getMicroAppModel();
                if (microAppModel != null) {
                    appId = microAppModel.getAppId();
                } else {
                    appId = null;
                }
                microApp.setMicroAppId(appId);
                microApp.setMicroAppModel(this.LIZIZ.getMiniAppModel().getMicroAppModel());
                microApp.setMicroAppExtraInfo(this.LIZIZ.getMiniAppModel().getMicroAppExtraInfo());
                return microApp;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                MicroApp microApp = (MicroApp) obj;
                if (microApp != null) {
                    CreationData creationData2 = this.LIZIZ;
                    InfiniMiniAppModel infiniMiniAppModel = new InfiniMiniAppModel(null, null, 0, null);
                    infiniMiniAppModel.setMicroAppModel(microApp.getMicroAppModel());
                    infiniMiniAppModel.setMicroAppExtraInfo(microApp.getMicroAppExtraInfo());
                    creationData2.setMiniAppModel(infiniMiniAppModel);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl23, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl23, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "MicroApp";
            }
        }, new AbstractC749260TKn<SmartScanModel>(mutablePropertyReference0Impl24, creationData) { // from class: X.0TOf
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getScanModel().getSmartScanModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                SmartScanModel smartScanModel = (SmartScanModel) obj;
                if (smartScanModel != null) {
                    this.LIZIZ.getScanModel().getSmartScanModel().setSmartScan(smartScanModel.isSmartScan());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl24, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl24, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "SmartScanModel";
            }
        }, new AbstractC749260TKn<ScanObjectModel>(mutablePropertyReference0Impl25, creationData) { // from class: X.0TOS
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getScanModel().getEditScanModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                ScanObjectModel scanObjectModel = (ScanObjectModel) obj;
                if (scanObjectModel != null) {
                    InfiniScanModel scanModel = this.LIZIZ.getScanModel();
                    EditScanModel editScanModel = new EditScanModel();
                    editScanModel.setScanEnterFrom(scanObjectModel.getScanEnterFrom());
                    editScanModel.setScanType(scanObjectModel.getScanType());
                    scanModel.setEditScanModel(editScanModel);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl25, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl25, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "ScanObjectModel";
            }
        }, new AbstractC749260TKn<LivePhotoDraftModel>(mutablePropertyReference0Impl26, creationData) { // from class: X.0TWY
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                LivePhotoDraftModel livePhotoModel = this.LIZIZ.getLivePhotoModel();
                if (livePhotoModel == null || !C0TWZ.LIZJ(livePhotoModel)) {
                    return null;
                }
                LivePhotoDraftModel livePhotoDraftModel = new LivePhotoDraftModel(0, "", "", "", "", null, null);
                livePhotoDraftModel.setMode(livePhotoModel.getMode());
                livePhotoDraftModel.setVideoSource(livePhotoModel.getVideoSource());
                livePhotoDraftModel.setImageSource(livePhotoModel.getImageSource());
                livePhotoDraftModel.setEffectId(livePhotoModel.getEffectId());
                livePhotoDraftModel.setEffectPath(livePhotoModel.getEffectPath());
                return livePhotoDraftModel;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                InfiniPackMode infiniPackMode;
                if (obj != null) {
                    LivePhotoDraftModel livePhotoDraftModel = (LivePhotoDraftModel) GsonUtil.fromJson(GsonUtil.toJson(obj), LivePhotoDraftModel.class);
                    if (!C0TWZ.LIZJ(livePhotoDraftModel)) {
                        this.LIZIZ.setLivePhotoModel(null);
                        return;
                    }
                    if (RecordLivePhotoOptimize.LIZ()) {
                        List<InfiniPackData> packData = this.LIZIZ.getEditorData().getPackData();
                        if (packData.size() != 1) {
                            return;
                        }
                        InfiniPackData infiniPackData = packData.get(0);
                        if (livePhotoDraftModel.getMode() == 3) {
                            infiniPackMode = InfiniPackMode.SINGLE_IMAGE;
                        } else {
                            infiniPackMode = InfiniPackMode.SINGLE_VIDEO;
                        }
                        infiniPackData.setMode(infiniPackMode);
                        C1880810yw0 c1880810yw0 = InfiniPackLivePhotoData.Companion;
                        Intrinsics.checkNotNull(livePhotoDraftModel);
                        c1880810yw0.getClass();
                        infiniPackData.setLivePhotoData(new InfiniPackLivePhotoData(livePhotoDraftModel.getVideoSource(), 0, 0, 0L, 0, livePhotoDraftModel.getImageSource(), 0, 0, 0, null, livePhotoDraftModel.getEffectId(), livePhotoDraftModel.getEffectPath(), livePhotoDraftModel.getMode(), "", 0));
                        return;
                    }
                    CreationData creationData2 = this.LIZIZ;
                    LivePhotoDraftModel livePhotoDraftModel2 = new LivePhotoDraftModel(0, "", "", "", "", null, null);
                    livePhotoDraftModel2.setImageSource(livePhotoDraftModel.getImageSource());
                    livePhotoDraftModel2.setVideoSource(livePhotoDraftModel.getVideoSource());
                    livePhotoDraftModel2.setEffectId(livePhotoDraftModel.getEffectId());
                    livePhotoDraftModel2.setEffectPath(livePhotoDraftModel.getEffectPath());
                    livePhotoDraftModel2.setMode(livePhotoDraftModel.getMode());
                    creationData2.setLivePhotoModel(livePhotoDraftModel2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl26, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl26, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "LivePhotoDraftModel";
            }
        }, new AbstractC749260TKn<AudioModel>(mutablePropertyReference0Impl27, creationData) { // from class: X.0TOW
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                AudioModel audioModel = new AudioModel(null, null);
                audioModel.setAudioTrack(this.LIZIZ.getShootModel().getAudioTrack());
                return audioModel;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                AudioModel audioModel = (AudioModel) obj;
                if (audioModel != null) {
                    this.LIZIZ.getShootModel().setAudioTrack(audioModel.getAudioTrack());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl27, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl27, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "AudioModel";
            }
        }, new AbstractC749260TKn<VideoModel>(mutablePropertyReference0Impl28, creationData, awemeDraft) { // from class: X.0TNc
            public final AwemeDraft LIZJ;
            public final String LIZLLL;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                VideoModel videoModel = new VideoModel(false, false, false, null, null, null, null, null, 0, 0L, 0, false, null, false, null, null, null, 0, null, false, 0L, false);
                videoModel.setVideoMuted(Intrinsics.areEqual(this.LIZIZ.getPassThroughData().isMuted(), Boolean.TRUE));
                videoModel.setHardEncode(this.LIZIZ.getShootModel().getHardEncode());
                videoModel.setDurationmode(Boolean.valueOf(this.LIZIZ.getShootModel().getMDurationMode()));
                videoModel.setAspectRatioData(this.LIZIZ.getShootModel().getAspectRatioContext());
                return videoModel;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                VideoModel videoModel = (VideoModel) obj;
                if (videoModel != null) {
                    this.LIZIZ.getPassThroughData().setMuted(Boolean.valueOf(videoModel.getVideoMuted()));
                    InfiniShootModel shootModel = this.LIZIZ.getShootModel();
                    shootModel.setHardEncode(videoModel.getHardEncode());
                    shootModel.setMDurationMode(Intrinsics.areEqual(videoModel.getDurationmode(), Boolean.TRUE));
                    shootModel.setAspectRatioContext(videoModel.getAspectRatioData());
                    String strLJJZZI = this.LIZJ.LJJZZI();
                    if (strLJJZZI != null && strLJJZZI.length() != 0) {
                        shootModel.setOriginUsedMusic(true);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl28, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl28, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
                this.LIZJ = awemeDraft;
                this.LIZLLL = "VideoModel";
            }
        }, new AbstractC749260TKn<MVModel>(mutablePropertyReference0Impl29, creationData) { // from class: X.0TWh
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                String mvEntrance;
                String mvSource;
                Integer mvLocation;
                String mvTab;
                String mvRequestId;
                MvThemeCreationData mvThemeCreationData;
                MvCreateVideoData mvCreateVideoData;
                List<String> arrayList;
                MvMobData mvMobData;
                MvMobData mvMobData2;
                MvMobData mvMobData3;
                MvMobData mvMobData4;
                MvMobData mvMobData5;
                String videocutGroupId = null;
                MVModel mVModel = new MVModel(null, 0, null, new ArrayList(), new ArrayList(), new ArrayList(), 0, false, false, null, null, 0, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), null, null, null, null, null, null, false, null, false, null, 0, null, new ArrayList(), null, null, null, null, new ArrayList(), null, null, null, null, null, null);
                if (this.LIZIZ.getMvThemeCreationData() != null) {
                    mVModel.setPhotoMvMusic(this.LIZIZ.getShootModel().isPhotoMvMusic());
                    mVModel.setMiscInfo(this.LIZIZ.getPassThroughData().getUploadMiscInfoStruct());
                    MvThemeCreationData mvThemeCreationData2 = this.LIZIZ.getMvThemeCreationData();
                    if (mvThemeCreationData2 != null) {
                        mvEntrance = mvThemeCreationData2.getMvEntrance();
                    } else {
                        mvEntrance = null;
                    }
                    mVModel.setMvEntrance(mvEntrance);
                    MvThemeCreationData mvThemeCreationData3 = this.LIZIZ.getMvThemeCreationData();
                    if (mvThemeCreationData3 != null && (mvMobData5 = mvThemeCreationData3.getMvMobData()) != null) {
                        mvSource = mvMobData5.getMvSource();
                    } else {
                        mvSource = null;
                    }
                    mVModel.setMvSource(mvSource);
                    MvThemeCreationData mvThemeCreationData4 = this.LIZIZ.getMvThemeCreationData();
                    if (mvThemeCreationData4 != null && (mvMobData4 = mvThemeCreationData4.getMvMobData()) != null) {
                        mvLocation = mvMobData4.getMvLocation();
                    } else {
                        mvLocation = null;
                    }
                    mVModel.setMvLocation(mvLocation);
                    MvThemeCreationData mvThemeCreationData5 = this.LIZIZ.getMvThemeCreationData();
                    if (mvThemeCreationData5 != null && (mvMobData3 = mvThemeCreationData5.getMvMobData()) != null) {
                        mvTab = mvMobData3.getMvTab();
                    } else {
                        mvTab = null;
                    }
                    mVModel.setMvTab(mvTab);
                    MvThemeCreationData mvThemeCreationData6 = this.LIZIZ.getMvThemeCreationData();
                    if (mvThemeCreationData6 != null && (mvMobData2 = mvThemeCreationData6.getMvMobData()) != null) {
                        mvRequestId = mvMobData2.getMvRequestId();
                    } else {
                        mvRequestId = null;
                    }
                    mVModel.setMvRequestId(mvRequestId);
                    MvThemeCreationData mvThemeCreationData7 = this.LIZIZ.getMvThemeCreationData();
                    if (mvThemeCreationData7 != null && (mvMobData = mvThemeCreationData7.getMvMobData()) != null) {
                        videocutGroupId = mvMobData.getVideocutGroupId();
                    }
                    mVModel.setVideocutGroupId(videocutGroupId);
                    MvThemeCreationData mvThemeCreationData8 = this.LIZIZ.getMvThemeCreationData();
                    if (mvThemeCreationData8 != null && mvThemeCreationData8.getMvCreateVideoData() != null && (mvThemeCreationData = this.LIZIZ.getMvThemeCreationData()) != null && (mvCreateVideoData = mvThemeCreationData.getMvCreateVideoData()) != null) {
                        mVModel.setTemplateType(mvCreateVideoData.mvType);
                        List<String> list = mvCreateVideoData.musicIds;
                        if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                            arrayList = new ArrayList<>();
                        }
                        mVModel.setMusicIds(arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        List<MvSourceItemInfo> sourceItemList = mVModel.getSourceItemList();
                        if (sourceItemList != null && !sourceItemList.isEmpty()) {
                            for (MvSourceItemInfo mvSourceItemInfo : mVModel.getSourceItemList()) {
                                if (!Intrinsics.areEqual(mvSourceItemInfo.getType(), "audio")) {
                                    arrayList2.add(mvSourceItemInfo.getSource());
                                }
                            }
                        } else {
                            arrayList2.addAll(mVModel.getSelectMediaList());
                        }
                        mVModel.setMaterials(arrayList2);
                        ArrayList<MvNetFileBean> arrayList3 = mvCreateVideoData.newMaskFileData;
                        if (arrayList3 != null && !arrayList3.isEmpty()) {
                            ArrayList<MvNetFileBean> newMaskFileData = mvCreateVideoData.newMaskFileData;
                            Intrinsics.checkNotNullExpressionValue(newMaskFileData, "newMaskFileData");
                            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(newMaskFileData, 10));
                            Iterator<MvNetFileBean> it = newMaskFileData.iterator();
                            while (it.hasNext()) {
                                MvNetFileBean next = it.next();
                                Intrinsics.checkNotNull(next);
                                arrayList4.add(DataTransferHelperKt.LJI(next));
                            }
                            mVModel.setServerMaterialData(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4));
                        }
                        mVModel.setUseRgbaMode(Boolean.valueOf(mvCreateVideoData.isUseRGBAMode));
                        mVModel.setRgbaModeResRatio(mvCreateVideoData.resRatio);
                        ArrayList<MvSourceItemInfo> arrayList5 = mvCreateVideoData.sourceItemList;
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList<>();
                        }
                        mVModel.setSourceItemList(arrayList5);
                        ArrayList<String> arrayList6 = mvCreateVideoData.selectMediaList;
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList<>();
                        }
                        mVModel.setSelectMediaList(arrayList6);
                        ArrayList<String> arrayList7 = mvCreateVideoData.localAlgorithmMaterials;
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList<>();
                        }
                        mVModel.setLocalAlgorithmMaterials(arrayList7);
                        ArrayList<String> arrayList8 = mvCreateVideoData.srcSelectMediaList;
                        if (arrayList8 == null) {
                            arrayList8 = new ArrayList<>();
                        }
                        mVModel.setSelectSrcMediaList(arrayList8);
                        ArrayList<String> photoToSave = mvCreateVideoData.photoToSave;
                        Intrinsics.checkNotNullExpressionValue(photoToSave, "photoToSave");
                        mVModel.setPhotoToSave(photoToSave);
                        mVModel.setMvVideoCover(mvCreateVideoData.videoCoverImgPath);
                        mVModel.setMvVideoCoverStartTime(Integer.valueOf(mvCreateVideoData.videoCoverStartTime));
                        mVModel.setMvContactVideoPath(mvCreateVideoData.contactVideoPath);
                        mVModel.setMvVideoResUnzipPath(mvCreateVideoData.mvResUnzipPath);
                        mVModel.setMvAutoSaveToast(mvCreateVideoData.mvAutoSaveToast);
                        mVModel.setUploadSticker(Boolean.valueOf(mvCreateVideoData.isUploadSticker));
                        mVModel.setBeatMv(mvCreateVideoData.isBeatMv);
                        mVModel.setBeatMvBitInfo(mvCreateVideoData.beatMvInfo);
                        mVModel.setRedPacketMv(mvCreateVideoData.isRedPacketMv);
                        mVModel.setBirthdayBlessMvParam(mvCreateVideoData.birthdayBlessMvParam);
                        mVModel.setOriginMvId(mvCreateVideoData.originMvId);
                        mVModel.setMediaTemplate(Boolean.valueOf(mvCreateVideoData.isMediaTemplate));
                        mVModel.setMvCreateVideoData(mvCreateVideoData);
                    }
                }
                return mVModel;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                MVModel mVModel = (MVModel) obj;
                if (mVModel != null) {
                    this.LIZIZ.getShootModel().setPhotoMvMusic(mVModel.isPhotoMvMusic());
                    this.LIZIZ.getPassThroughData().setUploadMiscInfoStruct(mVModel.getMiscInfo());
                    if (this.LIZIZ.getMvThemeCreationData() == null) {
                        this.LIZIZ.setMvThemeCreationData(new MvThemeCreationData(null, null, null, false, null, null, null, null, null, null, 1080, 1920));
                    }
                    MvThemeCreationData mvThemeCreationData = this.LIZIZ.getMvThemeCreationData();
                    if (mvThemeCreationData != null) {
                        mvThemeCreationData.setMvCreateVideoData(mVModel.getMvCreateVideoData());
                        mvThemeCreationData.setMvEntrance(mVModel.getMvEntrance());
                        MvMobData mvMobData = new MvMobData(null, null, null, null, null, null);
                        mvMobData.setMvSource(mVModel.getMvSource());
                        mvMobData.setMvLocation(mVModel.getMvLocation());
                        mvMobData.setMvTab(mVModel.getMvTab());
                        mvMobData.setMvRequestId(mVModel.getMvRequestId());
                        mvMobData.setVideocutGroupId(mVModel.getVideocutGroupId());
                        mvThemeCreationData.setMvMobData(mvMobData);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl29, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl29, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "MVModel";
            }
        }, new AbstractC749260TKn<CutSameModel>(mutablePropertyReference0Impl30, creationData) { // from class: X.0TOK
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                MvThemeCreationData mvThemeCreationData;
                CutSameEditData mvCutSameData;
                MvThemeCreationData mvThemeCreationData2 = this.LIZIZ.getMvThemeCreationData();
                if (mvThemeCreationData2 == null || mvThemeCreationData2.getMvCutSameData() == null || (mvThemeCreationData = this.LIZIZ.getMvThemeCreationData()) == null || (mvCutSameData = mvThemeCreationData.getMvCutSameData()) == null) {
                    return null;
                }
                CutSameModel cutSameModelLIZLLL = AwemeDraftExtension.LIZLLL(mvCutSameData);
                cutSameModelLIZLLL.setCutsameResolutionFlag(this.LIZIZ.getCutSameResolutionFlag());
                return cutSameModelLIZLLL;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                CutSameModel cutSameModel = (CutSameModel) obj;
                if (cutSameModel != null) {
                    this.LIZIZ.setCutSameResolutionFlag(cutSameModel.getCutsameResolutionFlag());
                    if (this.LIZIZ.getMvThemeCreationData() == null) {
                        this.LIZIZ.setMvThemeCreationData(new MvThemeCreationData(null, null, null, false, null, null, null, null, null, null, 1080, 1920));
                    }
                    this.LIZIZ.setCutSameEditData(AwemeDraftExtension.LJJIII(cutSameModel));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl30, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl30, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "CutSameModel";
            }
        }, new AbstractC749260TKn<SmartVideoModel>(mutablePropertyReference0Impl31, creationData) { // from class: X.0TNF
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return CreationReviewerExtKt.LJLILLLLZI(this.LIZIZ);
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                String json;
                if (obj != null) {
                    if (this.LIZIZ.getMvThemeCreationData() == null) {
                        this.LIZIZ.setMvThemeCreationData(new MvThemeCreationData(null, null, null, false, null, null, null, null, null, null, 1080, 1920));
                    }
                    MvThemeCreationData mvThemeCreationData = this.LIZIZ.getMvThemeCreationData();
                    if (mvThemeCreationData != null) {
                        try {
                            json = GsonUtil.toJson(obj);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.dr.inf167", "con1fdr", "java/lang/Exception", ProfileManager.VERSION);
                            json = null;
                        }
                        mvThemeCreationData.setSmartVideoModel(json);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl31, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl31, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "SmartVideoModel";
            }
        }, new AbstractC749260TKn<DuetModel>(mutablePropertyReference0Impl32, creationData) { // from class: X.0TOZ
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getEditDuetModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                if (obj != null) {
                    CreationData creationData2 = this.LIZIZ;
                    Object objFromJson = GsonUtil.fromJson(GsonUtil.toJson(obj), (Class<Object>) EditDuetModel.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    creationData2.setEditDuetModel((EditDuetModel) objFromJson);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl32, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl32, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "DuetModel";
            }
        }, new AbstractC749260TKn<NewMomentDraftModel>(mutablePropertyReference0Impl33, creationData) { // from class: X.0TOu
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                NewMomentEnterEditParam momentModel = this.LIZIZ.getMomentModel();
                if (momentModel != null) {
                    return momentModel.getNewMomentDraftModel();
                }
                return null;
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                NewMomentDraftModel newMomentDraftModel;
                NewMomentDraftModel newMomentDraftModel2 = (NewMomentDraftModel) obj;
                if (newMomentDraftModel2 != null) {
                    newMomentDraftModel = new NewMomentDraftModel(newMomentDraftModel2.getSpringParam());
                } else {
                    newMomentDraftModel = new NewMomentDraftModel(null);
                }
                NewMomentEnterEditParam momentModel = this.LIZIZ.getMomentModel();
                if (momentModel != null) {
                    momentModel.setNewMomentDraftModel(newMomentDraftModel);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl33, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl33, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "NewMomentDraftModel";
            }
        }, new AbstractC749260TKn<AdvanceEditorModel>(mutablePropertyReference0Impl34, creationData) { // from class: X.0TNu
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getAdvanceEditorModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                AdvanceEditorModel advanceEditorModel = (AdvanceEditorModel) obj;
                if (advanceEditorModel != null) {
                    this.LIZIZ.setAdvanceEditorModel(advanceEditorModel);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl34, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl34, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "AdvanceEditorModel";
            }
        }, new AbstractC749260TKn<OriginTextModel>(mutablePropertyReference0Impl35, creationData) { // from class: X.0TOa
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getOriginTextModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                String textContent;
                if (obj != null) {
                    this.LIZIZ.setOriginTextModel((EditOriginTextModel) GsonUtil.fromJson(GsonUtil.toJson(obj), EditOriginTextModel.class));
                    EditOriginTextModel originTextModel = this.LIZIZ.getOriginTextModel();
                    if (originTextModel != null) {
                        TextContentData textContentData = (TextContentData) GsonUtil.fromJson(originTextModel.getContent(), TextContentData.class);
                        if (textContentData == null || (textContent = textContentData.getTextContent()) == null) {
                            textContent = "";
                        }
                        originTextModel.setTextContent(textContent);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl35, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl35, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "OriginTextModel";
            }
        }, new AbstractC749260TKn<RecordInspireModel>(mutablePropertyReference0Impl36, creationData) { // from class: X.0TOq
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                return this.LIZIZ.getRecordInspireModel();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                this.LIZIZ.setRecordInspireModel((RecordInspireModel) obj);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl36, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl36, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "RecordInspireModel";
            }
        }, new AbstractC749260TKn<DemonstrationContent>(mutablePropertyReference0Impl37, creationData) { // from class: X.0TOj
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC749240TKl
            public final Object LIZJ() {
                DemonstrationContent demonstrationContent = this.LIZIZ.getDemonstrationContent();
                if (demonstrationContent != null && Intrinsics.areEqual(demonstrationContent.getHasTemplateVideo(), Boolean.FALSE)) {
                    return null;
                }
                return this.LIZIZ.getDemonstrationContent();
            }

            @Override // X.InterfaceC749250TKm
            public final void LJ(Object obj) {
                this.LIZIZ.setDemonstrationContent((DemonstrationContent) obj);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl37, creationData);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl37, "draftProperty");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZJ = "RecordInspireModel";
            }
        });
        final C750150TNy c750150TNyLJJJJI = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI == null) {
            c750150TNyLJJJJI = new C750150TNy(0, 3, UUID.randomUUID().toString(), "", 0, false, false, 0, 0, null, null, false, "original", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, 0, null, false, 0, null, null, null, null, null, null, false, false, "720*1280", null, null, null, 0, 0, 0, 0, 0, null, 0, null, null, -1, null, null, null, null, false, null, null, null, null, null, 0, 0, -1.0f, "", 0, false, true, null, false, null, null, null, null, null, null, true, 0, null, null, false, null, null, null, null, false, false, false, false, null, null, null, false, null, null, null, 0, false, -1, null, null, -1, null, false, false, null, null, null, 0, 0, null, null, false, 0, null, false, false, null, null, null, 0, 0, null, false, null, new C708660RkD("", "", 0, 0, "", 0, ""), null, 0, 0L, -1.0f, null, null, null, null, null, null, null, -1, false, null, -1, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, DraftSaveFrom.UNKNOWN.getUniqueCode(), false, false, null, null, null, null, null, null, null, null, null, null, false, null, null);
            awemeDraft.LLLIL(c750150TNyLJJJJI);
        }
        InterfaceC428300Gk5 interfaceC428300Gk5 = new InterfaceC428300Gk5(c750150TNyLJJJJI, creationData) { // from class: X.0TNx
            public final C750150TNy LIZ;
            public final CreationData LIZIZ;
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC428300Gk5
            public final void LIZ() {
                int iLLIILZL;
                CreationData creationData2 = this.LIZIZ;
                creationData2.setCommentVideoModel(this.LIZ.LJIJ());
                creationData2.getSafeData().setExtractFramesModel(this.LIZ.LJJJJZ());
                creationData2.setMainBusinessData(this.LIZ.LJLI());
                this.LIZIZ.getPoiExtraModel().setDefaultSelectStickerPoi(this.LIZ.LJJIJLIJ);
                List<AVMusic> listLJLJLJ = this.LIZ.LJLJLJ();
                if (listLJLJLJ != null) {
                    creationData2.getTodoData().setMusicSyncMusicList(CollectionsKt___CollectionsKt.toMutableList((Collection) listLJLJLJ));
                }
                if (creationData2.getEditReportModel().getDraftSaveFrom() == -2) {
                    creationData2.getEditReportModel().setDraftSaveFrom(this.LIZ.LLIIIL());
                }
                creationData2.questionInfoModel = this.LIZ.LLIFFJFJJ();
                creationData2.getEditReportModel().setDraftId(this.LIZ.LJJIJIIJIL());
                InfiniShootModel shootModel = creationData2.getShootModel();
                if (this.LIZ.LLIILZL() == 0) {
                    iLLIILZL = creationData2.getEditContextModel().getShootMode();
                } else {
                    iLLIILZL = this.LIZ.LLIILZL();
                }
                shootModel.setShootMode(iLLIILZL);
                creationData2.getEditReportModel().setRealFromDraft(this.LIZ.LJJLIIIIJ());
                MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataLJLJI = this.LIZ.LJLJI();
                if (multiEditVideoStatusRecordDataLJLJI != null && multiEditVideoStatusRecordDataLJLJI.version < 1) {
                    multiEditVideoStatusRecordDataLJLJI.version = 1;
                    MultiEditVideoRecordData multiEditVideoRecordData = multiEditVideoStatusRecordDataLJLJI.curMultiEditVideoRecordData;
                    if (multiEditVideoRecordData != null) {
                        C0S71.LJII(multiEditVideoRecordData.segmentDataList);
                        Intrinsics.checkNotNull(multiEditVideoRecordData);
                        long j = multiEditVideoRecordData.endTime;
                        long j2 = multiEditVideoRecordData.startTime;
                        C0S71.LJI(multiEditVideoRecordData, j2, j);
                        multiEditVideoRecordData.startTime = 0L;
                        multiEditVideoRecordData.endTime = j - j2;
                    }
                    MultiEditVideoRecordData multiEditVideoRecordData2 = multiEditVideoStatusRecordDataLJLJI.originMultiEditRecordData;
                    if (multiEditVideoRecordData2 != null) {
                        C0S71.LJII(multiEditVideoRecordData2.segmentDataList);
                    }
                    MultiEditVideoRecordData multiEditVideoRecordData3 = multiEditVideoStatusRecordDataLJLJI.restoreMultiEditVideoRecordData;
                    if (multiEditVideoRecordData3 != null) {
                        C0S71.LJII(multiEditVideoRecordData3.segmentDataList);
                        Intrinsics.checkNotNull(multiEditVideoRecordData3);
                        long j3 = multiEditVideoRecordData3.endTime;
                        long j4 = multiEditVideoRecordData3.startTime;
                        C0S71.LJI(multiEditVideoRecordData3, j4, j3);
                        multiEditVideoRecordData3.startTime = 0L;
                        multiEditVideoRecordData3.endTime = j3 - j4;
                    }
                    MultiEditVideoRecordData multiEditVideoRecordData4 = multiEditVideoStatusRecordDataLJLJI.singleRestoreMultiEditRecordData;
                    if (multiEditVideoRecordData4 != null) {
                        C0S71.LJII(multiEditVideoRecordData4.segmentDataList);
                    }
                }
                creationData2.getShootModel().setMultiEditVideoRecordData(multiEditVideoStatusRecordDataLJLJI);
                creationData2.getShootModel().setDynamicRecordActivityInfo(this.LIZ.LJJJIL());
                creationData2.getRecordBeautyModel().setBeautySegmentInfo(this.LIZ.LJIIIIZZ());
                creationData2.getRecordPropModel().setAiEffectCaptionModelList(this.LIZ.LIZIZ());
            }

            @Override // X.InterfaceC428300Gk5
            public final void LIZLLL() {
                AVNationalTask aVNationalTask;
                C750150TNy c750150TNy = this.LIZ;
                c750150TNy.LLLLIIIILLL(this.LIZIZ.getCommentVideoModel());
                c750150TNy.LLLLLJLJLL(this.LIZIZ.getSafeData().getExtractFramesModel());
                c750150TNy.LLLZLL(this.LIZIZ.getEditReportModel().getDraftSaveFrom());
                c750150TNy.LLLLLZL(this.LIZIZ.getMainBusinessData());
                c750150TNy.LJJIJLIJ = this.LIZIZ.getPoiExtraModel().getDefaultSelectStickerPoi();
                if (CreationReviewerExtKt.g(this.LIZIZ) && !FileUtils.LIZJ(this.LIZIZ.getPublishModel().getCoverImagePath())) {
                    InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.LIZIZ.getEditorData().getPackData());
                    if (FileUtils.LIZJ(infiniPackData.getCoverUrl())) {
                        c750150TNy.LLLLLLZZ(infiniPackData.getCoverUrl());
                    }
                }
                c750150TNy.LLLZIIL(this.LIZIZ.questionInfoModel);
                c750150TNy.LLLLIILL(this.LIZIZ.getEditReportModel().getDraftId());
                String creationId = this.LIZIZ.getEditContextModel().getCreationId();
                if (creationId != null && !StringsKt__StringsKt.isBlank(creationId)) {
                    c750150TNy.LLLLIIL(creationId);
                }
                c750150TNy.LLLLLLLLL(this.LIZIZ.getEditReportModel().getRealFromDraft());
                c750150TNy.LLLZZIL(this.LIZIZ.getShootModel().getShootMode());
                c750150TNy.LLLLZ(this.LIZIZ.getShootModel().getMultiEditVideoRecordData());
                String dynamicRecordActivityInfo = this.LIZIZ.getShootModel().getDynamicRecordActivityInfo();
                ArrayList<AIEffectCaptionModel> arrayListLIZ = null;
                if (dynamicRecordActivityInfo == null && ((aVNationalTask = C701690RXo.LJ().LIZLLL) == null || (dynamicRecordActivityInfo = aVNationalTask.getDynamicRecordActivityInfo()) == null)) {
                    AVChallenge aVChallenge = C701580RXd.LIZ;
                    if (aVChallenge != null) {
                        dynamicRecordActivityInfo = aVChallenge.dynamicRecordActivityInfo;
                    } else {
                        dynamicRecordActivityInfo = null;
                    }
                }
                c750150TNy.LLLLILI(dynamicRecordActivityInfo);
                c750150TNy.LLLL(this.LIZIZ.getRecordBeautyModel().getBeautySegmentInfo());
                c750150TNy.LLLLZI(this.LIZIZ.getTodoData().getMusicSyncMusicList());
                List<AIEffectCaptionModel> aiEffectCaptionModelList = this.LIZIZ.getRecordPropModel().getAiEffectCaptionModelList();
                if (aiEffectCaptionModelList != null) {
                    arrayListLIZ = C567970M9g.LIZ(aiEffectCaptionModelList);
                }
                c750150TNy.LLLJL(arrayListLIZ);
            }

            {
                Intrinsics.checkNotNullParameter(c750150TNyLJJJJI, "extras");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZ = c750150TNyLJJJJI;
                this.LIZIZ = creationData;
                this.LIZJ = "AVDraftExtra";
            }
        };
        InterfaceC428300Gk5 interfaceC428300Gk52 = new InterfaceC428300Gk5(creationData, awemeDraft) { // from class: X.0TO0
            public final AwemeDraft LIZ;
            public final CreationData LIZIZ;
            public final String LIZJ;

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC428300Gk5
            public final void LIZLLL() {
                String str;
                BizData bizData;
                Map<String, String> publishTrackJson;
                InfiniAudioModel audioData = this.LIZIZ.getEditorData().getAudioData();
                this.LIZ.LLLLJI(audioData.getMusic());
                this.LIZ.LLLLLIL(audioData.getMusicStartTime());
                this.LIZ.LLLLJ(audioData.getMusicStartTime() + audioData.getMusicDuration());
                this.LIZ.LLLLL(audioData.getMusicFilePath());
                this.LIZ.LLLZ(this.LIZIZ.getTtsAndVCRefIDsModel());
                NoteEditModel noteEditModel = this.LIZIZ.getNoteEditModel();
                if (noteEditModel != null) {
                    noteEditModel.setUseImageTemplate(Boolean.valueOf(CreationReviewerExtKt.LLILII(this.LIZIZ)));
                }
                this.LIZ.LLLLLLIL(this.LIZIZ.getNoteEditModel());
                if (CreationReviewerExtKt.LLLIIL(this.LIZIZ)) {
                    AwemeDraft awemeDraft2 = this.LIZ;
                    Creation creation = this.LIZIZ.getCreation();
                    if (creation != null && (bizData = creation.getBizData()) != null && (publishTrackJson = bizData.getPublishTrackJson()) != null) {
                        str = publishTrackJson.get("notice_comment_id");
                    } else {
                        str = null;
                    }
                    awemeDraft2.LLLLLLJ(str);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r10v0, types: [com.ss.ugc.aweme.creation.Activity] */
            /* JADX WARN: Type inference failed for: r12v0, types: [com.ss.ugc.aweme.creation.PoiInfo] */
            /* JADX WARN: Type inference failed for: r13v0, types: [com.ss.ugc.aweme.creation.IMInfo] */
            /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r22v0, types: [java.lang.Boolean] */
            /* JADX WARN: Type inference failed for: r24v0, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r25v0, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r27v0, types: [java.lang.Boolean] */
            /* JADX WARN: Type inference failed for: r29v0, types: [java.lang.Boolean] */
            /* JADX WARN: Type inference failed for: r32v0, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r33v0, types: [com.ss.ugc.aweme.creation.TmpChunJieConfig] */
            /* JADX WARN: Type inference failed for: r34v0, types: [com.ss.ugc.aweme.creation.DyliteRedPacket] */
            /* JADX WARN: Type inference failed for: r36v0, types: [java.lang.Boolean] */
            /* JADX WARN: Type inference failed for: r38v0, types: [com.ss.ugc.aweme.creation.FriendStoryEntranceType] */
            /* JADX WARN: Type inference failed for: r39v0, types: [com.ss.ugc.aweme.creation.ApiParameterAppender] */
            @Override // X.InterfaceC428300Gk5
            public final void LIZ() {
                Map<String, String> publishTrackJson;
                this.LIZIZ.getPublishMobData().setPublishStage(this.LIZ.LJLJLLL());
                CreationData creationData2 = this.LIZIZ;
                TTSAndVCRefIDsModel tTSAndVCRefIDsModelLLII = this.LIZ.LLII();
                if (tTSAndVCRefIDsModelLLII == null) {
                    tTSAndVCRefIDsModelLLII = new TTSAndVCRefIDsModel(null, null, null, null);
                }
                creationData2.setTtsAndVCRefIDsModel(tTSAndVCRefIDsModelLLII);
                String str = null;
                this.LIZIZ.setDraftEditTransferModel(new DraftEditTransferModel(this.LIZ.LJJIJIIJI(), null));
                this.LIZIZ.setNoteEditModel(this.LIZ.LJLJI());
                String strLJLJJI = this.LIZ.LJLJJI();
                if (strLJLJJI != null && strLJLJJI.length() != 0) {
                    if (this.LIZIZ.getCreation() == null) {
                        str = null;
                        this.LIZIZ.setCreation(new Creation(null, null, null, null, null, null, null, null, null, null, null, null, null, null, new CreationTmpResource(null), null, null, null, null, null, null, null, null, null));
                    }
                    Creation creation = this.LIZIZ.getCreation();
                    if (creation != null) {
                        if (creation.getBizData() == null) {
                            creation.setBizData(new BizData(str, str, new LinkedHashMap(), str, new LinkedHashMap(), str, str, str, str, str, str, str, str, new LinkedHashMap(), str, str, new ArrayList(), str, str, str, str, new LinkedHashMap(), str, str, str, str, str, str, str, str, str, str, str, str, str));
                        }
                        BizData bizData = creation.getBizData();
                        if (bizData != null && (publishTrackJson = bizData.getPublishTrackJson()) != null) {
                            String strLJLJJI2 = this.LIZ.LJLJJI();
                            Intrinsics.checkNotNullExpressionValue(strLJLJJI2, "getNoticeCommentId(...)");
                            publishTrackJson.put("notice_comment_id", strLJLJJI2);
                        }
                    }
                }
                if (!Intrinsics.areEqual(this.LIZIZ.getQuickStoryModel().is24Story(), Boolean.TRUE) && !C0TEH.LIZ(this.LIZIZ)) {
                    return;
                }
                C748950TJi c748950TJi = C748950TJi.LIZIZ;
                QuickStoryModel quickStoryModel = this.LIZIZ.getQuickStoryModel();
                EditPermissionModel editPermissionModel = this.LIZIZ.getEditPermissionModel();
                Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
                String shootWay = this.LIZIZ.getEditReportModel().getShootWay();
                String creationId = this.LIZIZ.getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                c748950TJi.LJIIJ(quickStoryModel, editPermissionModel, shootWay, creationId);
            }

            {
                Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZ = awemeDraft;
                this.LIZIZ = creationData;
                this.LIZJ = "AwemeDraft";
            }
        };
        InterfaceC428300Gk5 interfaceC428300Gk53 = new InterfaceC428300Gk5(creationData) { // from class: X.0TKo
            public final CreationData LIZ;
            public final String LIZIZ;

            @Override // X.InterfaceC428300Gk5
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC428300Gk5
            public final String LIZIZ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC428300Gk5
            public final void LIZ() {
                HotSpotModel hotSpotModel = this.LIZ.getHotSpotModel();
                hotSpotModel.setHotSpotTag(this.LIZ.getPublishModel().getHotSpotWord());
                hotSpotModel.setHotSpotSentence(this.LIZ.getHotSpotModel().getSentenceId());
            }

            {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZ = creationData;
                this.LIZIZ = "Runtime";
            }
        };
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(arrayListArrayListOf);
        arrayList.addAll(CollectionsKt__CollectionsKt.arrayListOf(interfaceC428300Gk5, interfaceC428300Gk52, interfaceC428300Gk53));
        return arrayList;
    }
}
