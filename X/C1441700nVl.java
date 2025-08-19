package X;

import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.toolbar.PreviewToolbarDataContext;
import com.bytedance.android.live.effect.view.EffectLivePreviewActivityProxy;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441700nVl {
    public final InterfaceC1442040nWJ LIZ;
    public final PreviewToolbarDataContext LIZIZ;
    public final StartLiveViewModel LIZJ;
    public final EffectLivePreviewActivityProxy LIZLLL;
    public final boolean LJ;
    public final Lazy LJFF;
    public final List<String> LJI;
    public final List<String> LJII;
    public final List<String> LJIIIIZZ;
    public final List<String> LJIIIZ;

    public final List<InterfaceC1444970nb2> LIZ(LiveMode liveMode) {
        List<InterfaceC1444970nb2> list;
        boolean zContains;
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Map map = (Map) this.LJFF.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (liveMode == LiveMode.MEDIA) {
                zContains = this.LJIIIIZZ.contains(entry.getKey());
            } else {
                zContains = this.LJI.contains(entry.getKey());
            }
            if (zContains) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Collection collectionValues = linkedHashMap.values();
        if (collectionValues != null && (list = CollectionsKt___CollectionsKt.toList(collectionValues)) != null) {
            return list;
        }
        return new ArrayList();
    }

    public final List<InterfaceC1444970nb2> LIZIZ(LiveMode liveMode) {
        List<InterfaceC1444970nb2> list;
        boolean zContains;
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Map map = (Map) this.LJFF.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (liveMode == LiveMode.MEDIA) {
                zContains = this.LJIIIZ.contains(entry.getKey());
            } else {
                zContains = this.LJII.contains(entry.getKey());
            }
            if (zContains) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Collection collectionValues = linkedHashMap.values();
        if (collectionValues != null && (list = CollectionsKt___CollectionsKt.toList(collectionValues)) != null) {
            return list;
        }
        return new ArrayList();
    }

    public C1441700nVl(StartLiveScene startLiveScene, PreviewToolbarDataContext dataContext, StartLiveViewModel startLiveViewModel, EffectLivePreviewActivityProxy effectLivePreviewActivityProxy, boolean z) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(startLiveViewModel, "startLiveViewModel");
        this.LIZ = startLiveScene;
        this.LIZIZ = dataContext;
        this.LIZJ = startLiveViewModel;
        this.LIZLLL = effectLivePreviewActivityProxy;
        this.LJ = z;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 217));
        C1441530nVU c1441530nVU = C1441530nVU.LIZ;
        List<String> listLJFF = c1441530nVU.getValue().LJFF();
        this.LJI = listLJFF == null ? CollectionsKt__CollectionsKt.mutableListOf("SelectLiveTypeRadicalWidget", "PreviewSelectTitleWidget", "StartLiveWidget", "PreviewCoverPickerWidget", "PreviewToolbarMainAreaWidget", "PreviewNewTopInfoAreaWidget", "PreviewGroupSchemaHandlerWidget", "PreviewLocationAndPOIWidget") : listLJFF;
        List<String> listLJII = c1441530nVU.getValue().LJII();
        this.LJII = listLJII == null ? CollectionsKt__CollectionsKt.mutableListOf("BroadcastDownLoadWidget", "PreviewVIPLiveWidget", "SCREEN_SCALE", "GAME_ORIENTATION", "PreviewTitleTypeChangeWidget", "PreviewSingleToolbarItemWidget_left", "PreviewSingleToolbarItemWidget_right", "PreviewDailyVisibilityWidget", "PreviewDailyPoiWidget", "PreviewDailyPositionWidget", "PreviewDailyTitleWidget", "PreviewDailyPlayScrollerWidget", "PC_COUNT", "OGC_ACTIVITY_DECLARE", "ACTIVITY_ZONE", "PreviewAddPoiWidgetConfig", "OPEN_LIVE_NOTICE", "PreviewInteractModeChooserWidget", "PreviewAudioInteractModeWidget", "PreviewAudioRoomLayoutWidget", "AUDIO_THEME", "PreviewBackWidget", "PreviewBannerWidget", "BEAUTY", "HELP", "PreviewCompanionDownloadTipWidget", "PreviewCompanionPermissionButtonWidget", "PreviewCompanionPermissionDetailWidget", "SelectLiveTypeCompanionWidget", "PreviewCustomerServiceCompanionWidget", "PreviewBackCompanionWidget", "PreviewConfirmReplayWidget", "PreviewCustomerServiceWidget", "DOU_PLUS", "PreviewFocusWidget", "PreviewGameCategoryWidget", "PreviewGroupFansWidget", "GROUP_PURCHASE", "LITTLE_GAME", "LIVE_DESIRE", "PreviewLiveInformationWidget", "PreviewLiveTagWidget", "PreviewLiveTopicWidget", "PreviewLocationWidget", "PreviewMediaAlertWidget", "TIMOR", "NETWORK_DIAGNOSTICS", "PreviewPaidLiveInfoWidget", "PAID_LIVE", "PreviewPaidLiveRecallWidget", "PreviewPerformanceMonitorServiceWidget", "PROGRAMME_LIST", "RESOLUTION_CHOOSE", "ROOM_INTRO_MEDIA", "ROOM_INTRO", "PreviewSelectPlayModeWidget", "SETTING", "SHARE", "ALL_TYPE_STAR_GRAPH_TASK", "PreviewStartZoomWidget", "PreviewStickerDesignerInfoWidget", "PreviewStickerTipWidget", "STICKER", "TASK", "BROADCAST_MIRROR", "PreviewVideoInteractModeChooserWidget", "PreviewVideoLiveThemeWidget", "PreviewVisibilityContainerServiceWidget", "PreviewVisibilityTrialSchemaHandlerWidget", "PreviewRoomMemberCountLimitWidget", "PreviewVoiceLiveThemeWidget", "WELFARE_V2", "PUBLIC_SCREEN_SETTING_V4", "UrgeBubbleWidget", "PreviewInteractToolServiceWidget", "PreviewStickerSelectServiceWidget", "DUAL_DEVICE_AWEME", "PreviewLiveAnchorInfoWidget", "PreviewLiveCloseWidget", "PreviewLivePopularRankWidget", "PreviewLiveAudienceCountWidget", "PreviewLiveGuideWidget", "PreviewLiveCommentWidget", "PreviewLiveMoreWidget", "PreviewLivePkWidget", "PreviewLiveStartWidget", "EXTERNAL_CAMERA_AWEME") : listLJII;
        List<String> listLIZJ = c1441530nVU.getValue().LIZJ();
        this.LJIIIIZZ = listLIZJ == null ? CollectionsKt__CollectionsKt.mutableListOf("SelectLiveTypeRadicalWidget", "PreviewSelectTitleWidget", "StartLiveWidget", "PreviewNewTopInfoAreaWidget", "PreviewCoverPickerWidget", "PreviewToolbarMainAreaWidget") : listLIZJ;
        List<String> listLIZLLL = c1441530nVU.getValue().LIZLLL();
        if (listLIZLLL == null) {
            listLIZLLL = CollectionsKt__CollectionsKt.mutableListOf("OGC_ACTIVITY_DECLARE", "PreviewBackWidget", "BEAUTY", "PreviewFocusWidget", "PreviewMediaAlertWidget", "NETWORK_DIAGNOSTICS", "PreviewPerformanceMonitorServiceWidget", "ROOM_INTRO_MEDIA", "SETTING", "SHARE", "ALL_TYPE_STAR_GRAPH_TASK", "PreviewStartZoomWidget", "PreviewVisibilityContainerServiceWidget", "PreviewRoomMemberCountLimitWidget", "WELFARE_V2", "PUBLIC_SCREEN_SETTING_V4");
            if (C0PM4.LIZ.getValue().getLive_anchor_support_media()) {
                listLIZLLL.add("RESOLUTION_CHOOSE");
            }
        }
        this.LJIIIZ = listLIZLLL;
    }
}
