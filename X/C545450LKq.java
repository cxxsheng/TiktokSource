package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.composer.CreationTmpResource;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo;
import com.ss.android.ugc.aweme.services.external.ui.IScanService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerDownloadConfig;
import com.ss.android.ugc.aweme.services.video.VideoRecordEntranceServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.router.AVRouterIntentParse;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.teen.TeenRecordActivity;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LKq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545450LKq extends RecordServiceBaseImpl implements IScanService {
    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void getCutSameIntent(Activity activity, String templateId, int i, int i2, String lastGroupId, String creationId, Function1<? super Intent, Unit> function1, Function1<? super Integer, Unit> function12) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(lastGroupId, "lastGroupId");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void recordActivityResult(Activity activity, int i, int i2, Intent intent) {
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startAICreationPage(Activity context, Creation creation, AICreationModel aiCreationModel, String aiEnterFrom, RecordInspireModel recordInspireModel, boolean z, boolean z2, Aweme aweme, Map<String, String> map, List<String> loraInspireCoverUrl, String str, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(aiCreationModel, "aiCreationModel");
        Intrinsics.checkNotNullParameter(aiEnterFrom, "aiEnterFrom");
        Intrinsics.checkNotNullParameter(loraInspireCoverUrl, "loraInspireCoverUrl");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startAiCreationPage(Activity context, AICreationModel aiCreationModel, String enterFrom, String shootWay, String shootEnterFrom, String aiEnterFrom, String str, String str2, Integer num, String str3, String str4, RecordInspireModel recordInspireModel, String str5, String str6, String str7, boolean z, InteractStickerStruct interactStickerStruct, boolean z2, AICreationStickerInfo aICreationStickerInfo, Aweme aweme, Map<String, String> map, Creation creation, List<String> loraInspireCoverUrl, String str8, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aiCreationModel, "aiCreationModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(shootEnterFrom, "shootEnterFrom");
        Intrinsics.checkNotNullParameter(aiEnterFrom, "aiEnterFrom");
        Intrinsics.checkNotNullParameter(loraInspireCoverUrl, "loraInspireCoverUrl");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startChooseMedia(Context context, RecordConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startChooseMediaByXiguaLongVideo(Context context, RecordConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startNoteImageTemplate(Activity context, Effect effect, String str, Creation creation) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startNoteImageTemplate(Activity context, Effect effect, String str, RecordConfig recordConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startNotePixelTemplate(Activity activity, String id, PixelPlasticContextModel contextModel, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(contextModel, "contextModel");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startRecordAndChooseMediaFromGallery(Activity activity, int i, int i2, int i3, int i4, int i5, String str, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startRecordAndChooseMediaFromGalleryUseFragment(Fragment fragment, int i, int i2, int i3, int i4, int i5, String str, boolean z, String str2, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startRecordMV(Context context, RecordConfig config, StickerDownloadConfig stickerDownloadConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(stickerDownloadConfig, "stickerDownloadConfig");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startTemplateChooseMedia(Activity activity, String mvId, RecordConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startTemplateDetailActivity(Activity activity, String mvId, RecordConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startXEmojiFaceRecord(Context context, Bundle argus) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(argus, "argus");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startXiguaVideoManager(Context context, RecordConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final InterfaceC545460LKr createLocalChooseMediaController() {
        return new C434200Gtb();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void setAllowCameraReopen(boolean z) {
        C0RZI.LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl, com.ss.android.ugc.aweme.services.external.ui.IRecordService, com.ss.android.ugc.aweme.services.external.ui.IScanService
    public final void mobShootEvent(RecordConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AVRouterIntentParse.LJ(config);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startTeenRecord(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) TeenRecordActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IScanService
    public final void startScan(Context context, RecordConfig recordConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        Intent intentBasicIntent = basicIntent(recordConfig);
        if (context instanceof Activity) {
            if (((Activity) context).getIntent().getBooleanExtra("extra_recreate_record_activity_for_lightning", false)) {
                intentBasicIntent.putExtra("extra_recreate_record_activity_for_lightning", true);
            }
            if (((Activity) context).getIntent().getBooleanExtra("recordscene_from_checkpoint", false)) {
                intentBasicIntent.putExtra("recordscene_from_checkpoint", true);
            }
        }
        this.LIZ.LJI(null, false);
        if (!Intrinsics.areEqual(recordConfig.getKeepChallenges(), Boolean.TRUE)) {
            C701580RXd.LIZ = null;
        }
        VideoRecordEntranceServiceImpl.Companion.getINSTANCE().startScanPermissionActivity(context, intentBasicIntent);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final Creation buildCreationForAIGC(String enterFrom, String shootWay, String shootEnterFrom, String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7, InteractStickerStruct interactStickerStruct, AICreationStickerInfo aICreationStickerInfo) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(shootEnterFrom, "shootEnterFrom");
        return new Creation(null, null, null, null, null, null, null, null, null, null, null, null, null, null, new CreationTmpResource(null), null, null, null, null, null, null, null, null, null);
    }
}
