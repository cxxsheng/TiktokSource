package X;

import Y.AObjectS171S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.SurfaceView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.aweme.im.platform.host.business.creativetools.ImMessageHandleHelper;
import com.aweme.im.platform.host.business.creativetools.publish.IMPublishVideoEditHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment$recognizeSenseMsgCallback$1;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.album.AlbumKitInitializer;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.FaceFeaturePickMessage;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.im.abtest.IMEditUseIncreaseModeExp;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseActivity;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.camera.ImShootBaseData;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthdayMvViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.decrypt.VideoDecryption;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IShortVideoConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.external.IConfigService;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.external.ability.IAbilityService;
import com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.setting.CreateImageAlbumNoteFeedExperiment;
import com.ss.android.ugc.aweme.utils.ToolsServiceHelper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS123S0201000_34;
import kotlin.jvm.internal.ALambdaS22S0010000_12;
import kotlin.jvm.internal.ALambdaS34S2100000_12;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19XH, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19XH implements InterfaceC1745160vPD {
    public static final C19XH LIZ = new C19XH();
    public static final int LIZIZ = 2;
    public static final String LIZJ = "inside_flashback";
    public static final String LIZLLL = "shoot_enter_from";
    public static final String LJ = "duration";
    public static final String LJFF = "failed_reason";
    public static final String LJI = "params_for_activity";
    public static final String LJII = "click_content";
    public static final String LJIIIIZZ = "im_shoot";
    public static final String LJIIIZ = "comment_share";
    public static final String LJIIJ = "params_for_activity";
    public static final String LJIIJJI = "content_source";
    public static final String LJIIL = "shoot_way";
    public static final int LJIILIIL = 16384;

    @Override // X.InterfaceC1745160vPD
    public final String LIZ() {
        return LJI;
    }

    @Override // X.InterfaceC1745160vPD
    public final String LJ() {
        return LJIIJ;
    }

    @Override // X.InterfaceC1745160vPD
    public final String LJIIL() {
        return LJIIIZ;
    }

    @Override // X.InterfaceC1745160vPD
    public final String LJIJ() {
        return LIZLLL;
    }

    @Override // X.InterfaceC1745160vPD
    public final String LJIJJLI() {
        return LIZJ;
    }

    @Override // X.InterfaceC1745160vPD
    public final int LJJ() {
        return LJIILIIL;
    }

    @Override // X.InterfaceC1745160vPD
    public final String LJJII() {
        return LJFF;
    }

    @Override // X.InterfaceC1745160vPD
    public final String LJJIIZI() {
        return LJIIL;
    }

    @Override // X.InterfaceC1745160vPD
    public final String LJJIJLIJ() {
        return LJII;
    }

    @Override // X.InterfaceC1745160vPD
    public final String LJJIZ() {
        return LJ;
    }

    @Override // X.InterfaceC1745160vPD
    public final String LJJJJ() {
        return LJIIJJI;
    }

    @Override // X.InterfaceC1745160vPD
    public final String LJJJJI() {
        return LJIIIIZZ;
    }

    @Override // X.InterfaceC1745160vPD
    public final int LJJJJIZL() {
        return LIZIZ;
    }

    @Override // X.InterfaceC1745160vPD
    public final /* bridge */ /* synthetic */ IAVProcessService LJIIIIZZ() {
        return LJJJJZI();
    }

    @Override // X.InterfaceC1745160vPD
    public final boolean LJJIFFI() {
        Lazy lazy = ToolsServiceHelper.LIZ;
        return ToolsServiceHelper.LJI();
    }

    @Override // X.InterfaceC1745160vPD
    public final boolean LJJIJIIJI() {
        return CreateImageAlbumNoteFeedExperiment.getEnable();
    }

    @Override // X.InterfaceC1745160vPD
    public final IExternalService LJJIL() {
        return ToolsServiceHelper.LIZ();
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJJJJLL() {
        Lazy lazy = ToolsServiceHelper.LIZ;
        AlbumKitInitializer.LIZ();
    }

    @Override // X.InterfaceC1745160vPD
    public final boolean LJIIZILJ() {
        if (ToolsServiceHelper.LIZ() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1745160vPD
    public final boolean abHitCameraScan() {
        return AvOutsideServiceImpl.LIZ().abTestService().abHitCameraScan();
    }

    public static IAVProcessService LJJJJZI() {
        IAbilityService iAbilityServiceAbilityService;
        IExternalService iExternalServiceLIZ = ToolsServiceHelper.LIZ();
        if (iExternalServiceLIZ != null && (iAbilityServiceAbilityService = iExternalServiceLIZ.abilityService()) != null) {
            return iAbilityServiceAbilityService.processService();
        }
        return null;
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJFF() {
        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS22S0010000_12(false, 0));
    }

    @Override // X.InterfaceC1745160vPD
    public final boolean LJII() {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().isDeviceSupportLivePhoto(null);
    }

    @Override // X.InterfaceC1745160vPD
    public final boolean LJJIJIL() {
        IBenchmarkService iBenchmarkServiceBenchmarkService;
        IExternalService iExternalServiceLIZ = ToolsServiceHelper.LIZ();
        if (iExternalServiceLIZ != null && (iBenchmarkServiceBenchmarkService = iExternalServiceLIZ.benchmarkService()) != null) {
            iBenchmarkServiceBenchmarkService.startBenchmark(3);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1745160vPD
    public final boolean LJJJI() {
        IConfigService iConfigServiceConfigService;
        IShortVideoConfig iShortVideoConfigShortVideoConfig;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null || (iConfigServiceConfigService = orNull.configService()) == null || (iShortVideoConfigShortVideoConfig = iConfigServiceConfigService.shortVideoConfig()) == null || !iShortVideoConfigShortVideoConfig.isRecording()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1745160vPD
    public final void initBDUploadSDKConfigDir() {
        IAbilityService iAbilityServiceAbilityService;
        IAVProcessService iAVProcessServiceProcessService;
        IExternalService iExternalServiceLIZ = ToolsServiceHelper.LIZ();
        if (iExternalServiceLIZ != null && (iAbilityServiceAbilityService = iExternalServiceLIZ.abilityService()) != null && (iAVProcessServiceProcessService = iAbilityServiceAbilityService.processService()) != null) {
            iAVProcessServiceProcessService.initBDUploadSDKConfigDir();
        } else {
            IMLog.LIZJ("initBDUploadSDKConfigDir service null");
        }
    }

    @Override // X.InterfaceC1745160vPD
    public final boolean stopBenchmark() {
        IBenchmarkService iBenchmarkServiceBenchmarkService;
        IExternalService iExternalServiceLIZ = ToolsServiceHelper.LIZ();
        if (iExternalServiceLIZ != null && (iBenchmarkServiceBenchmarkService = iExternalServiceLIZ.benchmarkService()) != null) {
            iBenchmarkServiceBenchmarkService.stopBenchmark();
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1745160vPD
    public final boolean LJIILLIIL() {
        IExternalService iExternalServiceLIZ = ToolsServiceHelper.LIZ();
        if (iExternalServiceLIZ == null) {
            return false;
        }
        if (!iExternalServiceLIZ.configService().shortVideoConfig().isRecording() && !iExternalServiceLIZ.publishService().isPublishing()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1745160vPD
    public final void LIZJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1854700yFt.LIZ(activity).d.setValue(Boolean.TRUE);
    }

    @Override // X.InterfaceC1745160vPD
    public final boolean LJIILIIL(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IExternalService.Companion companion = IExternalService.Companion;
        if (companion.isInjected() && IExternalService.Companion.getOrDefault$default(companion, null, 1, null).imageTemplateService(enterFrom).enableImageTemplateAnchorInAllPlace()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1745160vPD
    public final Map LJJJJLI(IconInfo iconInfo) {
        Intrinsics.checkNotNullParameter(iconInfo, "iconInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (iconInfo instanceof IconInfo) {
            Map<String, String> mapBuilder = C1388950m8g.LIZ(iconInfo).builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            linkedHashMap.putAll(mapBuilder);
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1745160vPD
    public final boolean isLivePhoto(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().isLivePhoto(path);
    }

    @Override // X.InterfaceC1745160vPD
    public final void showFlashbackCloseNotice(Activity context) {
        IMemoriesService iMemoriesServiceMemoriesService;
        ILocalMemoryHelper iLocalMemoryHelperLocalMemoryHelper;
        Intrinsics.checkNotNullParameter(context, "context");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iMemoriesServiceMemoriesService = orNull.memoriesService()) != null && (iLocalMemoryHelperLocalMemoryHelper = iMemoriesServiceMemoriesService.localMemoryHelper()) != null) {
            iLocalMemoryHelperLocalMemoryHelper.showFlashbackCloseNotice(context);
        }
    }

    @Override // X.InterfaceC1745160vPD
    public final MediaModel LJJJJZ(InterfaceC560800LsJ model) {
        int i;
        Intrinsics.checkNotNullParameter(model, "model");
        com.ss.android.ugc.aweme.im.service.model.MediaModel mediaModel = (com.ss.android.ugc.aweme.im.service.model.MediaModel) model;
        MediaModel mediaModel2 = new MediaModel(mediaModel.getId());
        mediaModel2.setMimeType(mediaModel.getMimeType());
        MediaHelper.INSTANCE.getClass();
        mediaModel2.setFileLocalUriPath(MediaHelper.LJ(model));
        mediaModel2.setRelativePath("");
        mediaModel2.setWidth(mediaModel.getWidth());
        mediaModel2.setHeight(mediaModel.getHeight());
        if (C0M6X.LIZ(mediaModel.getMimeType())) {
            i = 4;
        } else {
            i = 1;
        }
        mediaModel2.setType(i);
        mediaModel2.setDuration(mediaModel.getDuration());
        return mediaModel2;
    }

    @Override // X.InterfaceC1745160vPD
    public final boolean LJJIIJZLJL(String str, String str2) {
        return FileAdapterUtils.LIZJ(str, str2);
    }

    @Override // X.InterfaceC1745160vPD
    public final void launchStoryRecordActivity(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        ToolsServiceHelper.LJ(context, intent);
    }

    @Override // X.InterfaceC1745160vPD
    public final void startRecognizeSenseShoot(Activity activity, IMRecognizeSenseEntryData entryData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryData, "entryData");
        Lazy lazy = ToolsServiceHelper.LIZ;
        ToolsServiceHelper.LJIIL(activity, entryData);
    }

    @Override // X.InterfaceC1745160vPD
    public final void LIZIZ(FragmentActivity activity, String effectID) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(effectID, "effectID");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS34S2100000_12(activity, "IMMessage", effectID, 0));
    }

    @Override // X.InterfaceC1745160vPD
    public final boolean LJIIJJI(InterfaceC1732810v5I interfaceC1732810v5I, String enterFrom) {
        ShareAwemeContent.ContentAnchorInfo anchorInfo;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ShareAwemeContent shareAwemeContent = (ShareAwemeContent) interfaceC1732810v5I;
        if (!LJIILIIL(enterFrom) || shareAwemeContent == null || (anchorInfo = shareAwemeContent.getAnchorInfo()) == null || !anchorInfo.isImageTemplateSticker()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJJIJ(FragmentActivity activity, C19XI params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS517S0200000_44(activity, params, 0));
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJI(String videoFilePath, final Function1 callback) {
        IAbilityService iAbilityServiceAbilityService;
        IAVInfoService iAVInfoServiceInfoService;
        Intrinsics.checkNotNullParameter(videoFilePath, "videoFilePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IExternalService iExternalServiceLIZ = ToolsServiceHelper.LIZ();
        if (iExternalServiceLIZ != null && (iAbilityServiceAbilityService = iExternalServiceLIZ.abilityService()) != null && (iAVInfoServiceInfoService = iAbilityServiceAbilityService.infoService()) != null) {
            iAVInfoServiceInfoService.videoInfo(videoFilePath, true, new IAVInfoService.IGetInfoCallback<int[]>() { // from class: X.18JF
                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService.IGetInfoCallback
                public final void finish(int[] iArr) {
                    callback.invoke(iArr);
                }
            });
        }
    }

    @Override // X.InterfaceC1745160vPD
    public final C515730K4i LJJIJIIJIL(String imagePath, String videoPath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        C515720K4h c515720K4hEncodeLivePhoto = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().encodeLivePhoto(imagePath, videoPath, 0L);
        List<String> list = c515720K4hEncodeLivePhoto.LIZ;
        boolean z = c515720K4hEncodeLivePhoto.LIZIZ;
        return new C515730K4i(c515720K4hEncodeLivePhoto.LIZJ, list, c515720K4hEncodeLivePhoto.LJ, z, c515720K4hEncodeLivePhoto.LIZLLL);
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJJJJJL(int i, Activity activity, Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AwemeAdRankUtilsKt.LIZJ(new ALambdaS123S0201000_34(aweme, i, activity, 0));
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJIJJ(Activity activity, Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(message, "message");
        if (!(baseContent instanceof BaseContent)) {
            baseContent = null;
        }
        ImMessageHandleHelper.LIZ(activity, message, baseContent, "edit_chat_mesage", null);
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJJIIZ(Activity activity, C543160LBv params, C0LC3 c0lc3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        new IMPublishVideoEditHelper(activity, params, c0lc3).LIZ();
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJJJ(FragmentActivity activity, IMGuessFacialFragment fragment, FaceFeaturePickMessage msg) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Lazy lazy = ToolsServiceHelper.LIZ;
        ToolsServiceHelper.LJII(activity, fragment, msg);
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJJJJL(MediaChooseActivity activity, ArrayList mediaModelList, Map map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mediaModelList, "mediaModelList");
        Lazy lazy = ToolsServiceHelper.LIZ;
        ToolsServiceHelper.LJIIIIZZ(activity, IMEditUseIncreaseModeExp.LIZ(), mediaModelList, map);
    }

    @Override // X.InterfaceC1745160vPD
    public final void startEditPageForAlbum(Activity activity, IMStartEditPageParam param, String str) {
        IStoryService iStoryServiceStoryService;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        IExternalService iExternalServiceLIZ = ToolsServiceHelper.LIZ();
        if (iExternalServiceLIZ != null && (iStoryServiceStoryService = iExternalServiceLIZ.storyService()) != null) {
            iStoryServiceStoryService.startEditPageForAlbum(activity, param, str);
        }
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJIL(Activity activity, InterfaceC560800LsJ model, Intent intent) {
        IStoryService iStoryServiceStoryService;
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(intent, "intent");
        com.ss.android.ugc.aweme.im.service.model.MediaModel mediaModel = (com.ss.android.ugc.aweme.im.service.model.MediaModel) model;
        IExternalService iExternalServiceLIZ = ToolsServiceHelper.LIZ();
        if (iExternalServiceLIZ != null && (iStoryServiceStoryService = iExternalServiceLIZ.storyService()) != null) {
            if (C0M6X.LIZ(mediaModel.getMimeType())) {
                i = 4;
            } else {
                i = 1;
            }
            iStoryServiceStoryService.startEditActivity(activity, i, intent);
        }
    }

    @Override // X.InterfaceC1745160vPD
    public final int LJJIJL(String imagePath, String videoPath, String outPath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().encodeLivePhoto(imagePath, videoPath, 0L, outPath);
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJJJIL(Context context, String effectId, final Function1<? super String, Unit> function1) {
        IExternalService iExternalServiceLIZ;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (context == null || (iExternalServiceLIZ = ToolsServiceHelper.LIZ()) == null) {
            return;
        }
        final C0GU1 c0gu1GenEffectPlatform = iExternalServiceLIZ.legacyService().genEffectPlatform(context);
        IMLog2.LJIIJ(IMModuleTag.RECOGNIZE_SENSE, "start fetch Effect", null);
        c0gu1GenEffectPlatform.LIZ(CollectionsKt__CollectionsKt.arrayListOf(effectId), null, new IFetchEffectListByIdsListener() { // from class: X.0GnC
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
            public final void onFail(ExceptionResult exceptionResult) {
                IMLog2.LJIIJ(IMModuleTag.RECOGNIZE_SENSE, "fetch Effect fail", null);
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke("");
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectListResponse effectListResponse) {
                List<Effect> data;
                Effect effect;
                EffectListResponse effectListResponse2 = effectListResponse;
                if (effectListResponse2 != null && (data = effectListResponse2.getData()) != null && (effect = (Effect) CollectionsKt___CollectionsKt.getOrNull(data, 0)) != null) {
                    C0GU1 c0gu1 = c0gu1GenEffectPlatform;
                    final Function1<String, Unit> function12 = function1;
                    if (!c0gu1.LJIJI(effect)) {
                        c0gu1.LJIILLIIL(effect, true, new IEffectDownloadProgressListener() { // from class: X.0GnB
                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                            public final void onProgress(Effect effect2, int i, long j) {
                            }

                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onStart(Effect effect2) {
                            }

                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final void onSuccess(Effect effect2) {
                                String unzipPath;
                                String unzipPath2;
                                Effect effect3 = effect2;
                                IMModuleTag iMModuleTag = IMModuleTag.RECOGNIZE_SENSE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("loadEffect success, path: ");
                                if (effect3 != null) {
                                    unzipPath = effect3.getUnzipPath();
                                } else {
                                    unzipPath = null;
                                }
                                sb.append(unzipPath);
                                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                Function1<String, Unit> function13 = function12;
                                if (function13 != null) {
                                    if (effect3 == null || (unzipPath2 = effect3.getUnzipPath()) == null) {
                                        unzipPath2 = "";
                                    }
                                    function13.invoke(unzipPath2);
                                }
                            }

                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onFail(Effect effect2, ExceptionResult e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                IMLog2.LJIIJ(IMModuleTag.RECOGNIZE_SENSE, "loadEffect fail", null);
                                Function1<String, Unit> function13 = function12;
                                if (function13 != null) {
                                    function13.invoke("");
                                }
                            }
                        });
                        return;
                    }
                    IMLog2.LJIIJ(IMModuleTag.RECOGNIZE_SENSE, "effect is ready", null);
                    if (function12 == null) {
                        return;
                    }
                    String unzipPath = effect.getUnzipPath();
                    if (unzipPath == null) {
                        unzipPath = "";
                    }
                    function12.invoke(unzipPath);
                }
            }
        });
    }

    @Override // X.InterfaceC1745160vPD
    public final C1744510vOA LJIIJ(String path, String imagePath, String videoPath) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        LivePhotoExportModel livePhotoExportModelDecodeLivePhoto = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().decodeLivePhoto(path, videoPath, imagePath, true);
        if (livePhotoExportModelDecodeLivePhoto == null) {
            return null;
        }
        return new C1744510vOA(livePhotoExportModelDecodeLivePhoto.getImageModel().getFileLocalUriPath(), livePhotoExportModelDecodeLivePhoto.getVideoModel().getFileLocalUriPath(), Integer.valueOf(livePhotoExportModelDecodeLivePhoto.getImageModel().getWidth()), Integer.valueOf(livePhotoExportModelDecodeLivePhoto.getImageModel().getHeight()));
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJIILL(C21447318po compileParam, C21446518pg c21446518pg, Function4 function4) {
        Intrinsics.checkNotNullParameter(compileParam, "compileParam");
        IAVProcessService iAVProcessServiceLJJJJZI = LJJJJZI();
        if (iAVProcessServiceLJJJJZI != null) {
            IAVProcessService.CompileParam compileParam2 = new IAVProcessService.CompileParam();
            compileParam2.setRawVideoPath(compileParam.LIZ);
            compileParam2.setVideoWidth(compileParam.LIZIZ);
            compileParam2.setVideoHeight(compileParam.LIZJ);
            compileParam2.setMaxCheckPicWidth(compileParam.LIZLLL);
            compileParam2.setMaxCheckPicHeight(compileParam.LJ);
            compileParam2.setNeedCompress(compileParam.LJI);
            compileParam2.setSendRaw(compileParam.LJFF);
            compileParam2.setMaxBps(compileParam.LJIIIIZZ);
            compileParam2.setMaxFps(compileParam.LJIIIZ);
            compileParam2.setMaxVideoWidth(compileParam.LJIIJJI);
            compileParam2.setMaxVideoHeight(compileParam.LJIIL);
            compileParam2.setCompressRate(compileParam.LJIIJ);
            compileParam2.setCompressOpt(compileParam.LJIILIIL);
            Intrinsics.checkNotNullParameter(c21446518pg, "<this>");
            iAVProcessServiceLJJJJZI.compileVideo(compileParam2, new C1774420wAP(c21446518pg), function4);
        }
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJJJJJ(FragmentActivity activity, SingleSessionInfo singleSessionInfo, C413690G3w birthdayWishMovie) {
        String uid;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(singleSessionInfo, "singleSessionInfo");
        Intrinsics.checkNotNullParameter(birthdayWishMovie, "birthdayWishMovie");
        if (ToolsServiceHelper.LIZ() == null) {
            return;
        }
        BirthdayMvViewModel birthdayMvViewModelLIZ = C1854700yFt.LIZ(activity);
        String str = birthdayWishMovie.LIZIZ;
        Object obj = birthdayWishMovie.LIZJ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.effectmanager.effect.model.Effect>");
        birthdayMvViewModelLIZ.Yk1(activity, str, singleSessionInfo, (List) obj);
        new C1854550yFe();
        IMUser fromUser = singleSessionInfo.getFromUser();
        if (fromUser != null) {
            uid = fromUser.getUid();
        } else {
            uid = null;
        }
        HashMap map = new HashMap();
        map.put("to_user_id", uid);
        C1866710yZG.LJFF("birthday_card_click", map);
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJIIIZ(boolean z, Context context, Function1<Object, Unit> function1, Function0<Unit> function0) {
        ToolsServiceHelper.LJFF(z, context, function1, function0);
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJIILJJIL(FragmentActivity activity, LifecycleOwner owner, AObjectS171S0100000_34 effectListObserver, AObjectS171S0100000_34 dismissMVCardObserver) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(effectListObserver, "effectListObserver");
        Intrinsics.checkNotNullParameter(dismissMVCardObserver, "dismissMVCardObserver");
        final BirthdayMvViewModel birthdayMvViewModelLIZ = C1854700yFt.LIZ(activity);
        birthdayMvViewModelLIZ.getClass();
        IExternalService iExternalServiceLIZ = ToolsServiceHelper.LIZ();
        if (iExternalServiceLIZ != null) {
            iExternalServiceLIZ.legacyService().genEffectPlatform(activity).LJJIJL(0, 0, 0, new IFetchCategoryEffectListener() { // from class: X.0G21
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
                public final void onFail(ExceptionResult exceptionResult) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(CategoryPageModel categoryPageModel) {
                    CategoryEffectModel categoryEffects;
                    List<Effect> effects;
                    CategoryPageModel categoryPageModel2 = categoryPageModel;
                    if (categoryPageModel2 != null && (categoryEffects = categoryPageModel2.getCategoryEffects()) != null && (effects = categoryEffects.getEffects()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Effect effect : effects) {
                            String extra = effect.getExtra();
                            if (extra != null && extra.length() != 0) {
                                try {
                                    String strOptString = new JSONObject(extra).optString("template_picture_cover");
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(categoryPageModel2.getUrl_prefix().get(0));
                                    sb.append(strOptString);
                                    arrayList.add(new C413690G3w(StringBuilderCache.release(sb), effect.getEffectId(), effects));
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.mes2.bir.BirthdayMvViewModel$fetchEffectInfo$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                        }
                        birthdayMvViewModelLIZ.c.setValue(arrayList);
                    }
                }
            }, "videotemplate", "birthday2", "", false);
        }
        birthdayMvViewModelLIZ.c.observe(activity, effectListObserver);
        birthdayMvViewModelLIZ.d.observe(owner, dismissMVCardObserver);
    }

    @Override // X.InterfaceC1745160vPD
    public final Uri LIZLLL(Context context, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(context, "context");
        return FileAdapterUtils.LJJ(context, str, str2, str3, str4, false);
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJJIII(Context context, String inputPath, String outputPath, String decryptKey, Function1<? super Pair<Boolean, String>, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(decryptKey, "decryptKey");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        VideoDecryption.LIZ(context, inputPath, outputPath, decryptKey, onComplete);
    }

    @Override // X.InterfaceC1745160vPD
    public final void getImVideoFirstFramePath(String videoPath, String outCoverPath, int i, int i2, Function1<? super Boolean, Unit> callBack) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(outCoverPath, "outCoverPath");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        IAVProcessService iAVProcessServiceLJJJJZI = LJJJJZI();
        if (iAVProcessServiceLJJJJZI != null) {
            iAVProcessServiceLJJJJZI.getImVideoFirstFramePath(videoPath, outCoverPath, i, i2, callBack);
        }
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJIJI(FragmentActivity activity, IMGuessFacialFragment fragment, String imagePath, SurfaceView surfaceView, String effectPath, IMGuessFacialFragment$recognizeSenseMsgCallback$1 iMGuessFacialFragment$recognizeSenseMsgCallback$1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(effectPath, "effectPath");
        Lazy lazy = ToolsServiceHelper.LIZ;
        ToolsServiceHelper.LJIIIZ(activity, fragment, imagePath, surfaceView, effectPath, iMGuessFacialFragment$recognizeSenseMsgCallback$1);
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJJIIJ(Context context, String inputPath, String outputPath, String decryptKey, Function0 onComplete, Function1 onError) {
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(decryptKey, "decryptKey");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onError, "onError");
        VideoDecryption.LIZJ(context, inputPath, outputPath, decryptKey, onComplete, onError);
    }

    @Override // X.InterfaceC1745160vPD
    public final void LJJI(Activity context, String str, Long l, Integer num, String str2, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        ImShootBaseData baseData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        InfiniIMShareModel infiniIMShareModel = new InfiniIMShareModel(false, false, false, false, false, new HashMap(), null, null, null, null, null, null, null, null, 0, null, false, false, false, false, false, null, null, null, null, null, false, null, false, new IMStartEditPageParam(new ImShootBaseData(), 0, false, null, null, -1, null, null, false));
        infiniIMShareModel.setAigcEffect(z);
        infiniIMShareModel.setStickerId(str2);
        infiniIMShareModel.setTaskId(str3);
        IMStartEditPageParam startEditPageParam = infiniIMShareModel.getStartEditPageParam();
        if (startEditPageParam != null && (baseData = startEditPageParam.getBaseData()) != null) {
            baseData.setConversationId(str);
            baseData.setShootWay("im_mango");
            baseData.setConversationShortId(String.valueOf(l));
            baseData.setStartActivityClass(context.getClass().getCanonicalName());
            baseData.setConversationType(num);
            baseData.setUgTaskId(str4);
            baseData.setUgTaskToken(str5);
            baseData.setUgTaskGroup(str6);
            baseData.setEnterFrom(str7);
            baseData.setEnterMethod(str8);
            baseData.setShareImageUrl(str9);
        }
        String strValueOf = String.valueOf(C1754620veT.LJ(str));
        if (Intrinsics.areEqual(strValueOf, GeckoXAdapter.INVALID_BUCKET_ID)) {
            strValueOf = "";
        }
        infiniIMShareModel.setToUserId(strValueOf);
        intent.putExtra("im_shoot_in_data", infiniIMShareModel);
        ToolsServiceHelper.LJ(context, intent);
    }
}
