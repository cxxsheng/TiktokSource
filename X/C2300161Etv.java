package X;

import android.app.Application;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.address.ChooseAddressHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.device.MakePhoneApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.feedback.OpenFeedbackApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.info.GetHostInfoSyncApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.info.GetSystemInfoTwinApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability.GetCjPayInfoSyncHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability.HandlePageEventListenerApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability.OpenSchemaApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability.SendGlobalEventToLynxApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.launchoption.GetLaunchOptionSyncHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.location.OpenLocationHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui.HideToastApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui.ShowActionSheetApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui.ShowModalApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui.ShowToastApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.ext.handler.approute.NavigateToMiniProgramApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsAuthenticateRealNameApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsGetInnerTokenSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsGetMoreGamesInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsShowSuspendDialogApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.account.CheckSessionApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.account.GetAnonymousIdSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.account.GetLocalPhoneNumberApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.account.GetLocalPhoneNumberTokenApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.account.GetPhoneNumberApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.account.GetUserInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.account.LoginApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.CreateBannerAdApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.CreateVideoAdApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateBannerAdApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateGamePanelApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateInterstitialAdApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateVideoAdApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.ShowECommerceAdApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.UpdateBannerAdApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.adInteration.OperateGridGamePanel;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.OperateFeedbackLogApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.PageTimelineApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportAnalyticsApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportAppLogApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportGameTimelineApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportJsRuntimeErrorApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportMetricsApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportTimeLinePointsApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportTimelineApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.SendRealtimeLogApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.SendUmengEventV1ApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.SetAnalyticsConfigSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.SystemLogApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.appnavigate.NavigateBackMiniProgramApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.asyncupdate.ApplyUpdateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.calendar.ApiAddCalendarHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.canvas.CreateCanvasEnvSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.canvas.CreateHeliumCameraEnvSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.cloudgame.ResponseApiToCloudGameApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.CompassApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.DeviceOrientationStartListenApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.DeviceOrientationStopListenApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.EnableAccelerometerApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetBatteryInfoTwinApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetClipboardDataApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetConnectedWifiApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetCpuInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetGpuInfoSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetMemInfoSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetNetworkTypeApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetScreenBrightnessApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetSystemVolumeApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetThermalInfoSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetWifiListApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ListenWifiListStateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.OperateGyroscopeApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ScanCodeApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.SetClipboardDataApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.SetDeviceOrientationApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.SetKeepScreenOnApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.SetScreenBrightnessApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.SetSystemVolumeApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.VibrateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.event.EventTrackerApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.extconfig.GetExtConfigTwinApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.extra.ApiCanLaunchAppHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.extra.ApiCheckAppInstallHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.extra.ApiLaunchAppDirectlyHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.extra.LaunchAppHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToFavoritesApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToUserFavoritesApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.GetFavoritesListApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.IsInUserFavoritesSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.RemoveFromFavoritesApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.ShowFavoriteGuideApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.SortFavoritesApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.ApiGetFileInfoHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.ApiGetSavedFileInfoHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.ApiGetSavedFileListHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.ApiRemoveSavedFileHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiAccessHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiAppendFileHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiCloseHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiCopyFileHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiFstatHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiFtruncateHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiMkDirHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiOpenHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiProtocolPathToAbsPathHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiReadCompressedFileHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiReadDirHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiReadFileHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiReadHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiReadZipEntryHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiRenameHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiRmDirHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiSaveFileHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiStatHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiTruncateHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiUnLinkHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiUnZipHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiWriteFileHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiWriteHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.follow.ApiCheckFollowStateHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.follow.ApiCreateFollowButtonHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.follow.ApiFollowOfficialAccountHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.follow.ApiOperateFollowButtonHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.game.dxpp.CreateDxppTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.game.dxpp.GetDxppTaskStatusApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.game.dxpp.OperateDxppTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.gameclub.GetGameClubDataApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.gamegift.CloseGiftPanelApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.gamegift.UpdateGiftEntryStatusApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.goldcoin.GetGoldCoinConfirmResultApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.host.DealUserRelationApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.host.OpenCustomerServiceApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.host.OpenUserProfileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.host.method.AddHostEventListenerApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.host.method.CallHostMethodApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.host.method.CallHostMethodSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.host.method.RemoveHostEventListenerApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.im.JoinChatGroupApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.info.GetAppInfoSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.info.GetAppbrandSettingsSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.info.GetPerformanceTimingSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.info.GetRenderEnvSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.GetGeneralInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.GetRecentAppListApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.GetUseDurationApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.PreloadMiniProgramApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.ReflectApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.RemoveRecentAppsApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.SentryReportApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.ShowErrorPageApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.modalwebview.CloseModalWebviewApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.modalwebview.OpenModalWebviewApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.modalwebview.OperateModalWebviewStateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.lifecycle.ApiExitMiniProgramHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.lifecycle.ApiGetHostLaunchQueryHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.lifecycle.OnBeforeCloseReturnSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.live.GetRoomInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.loading.UpdateLoadingProgressHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.location.ChooseLocationApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.location.GetLocationApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.audio.CreateAudioInstanceApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.audio.DestroyAudioInstanceApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.audio.GetAudioStateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.audio.OperateAudioApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.audio.SetAudioStateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.doc.OpenDocumentApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.image.Base64ToTempFilePathTwinApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.image.ChooseImageApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.image.CompressImageApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.image.GetImageInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.image.PrefetchImagesApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.image.PreviewImageApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.image.SaveImageToAlbumApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.recorder.OperateRecorderApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.video.ChooseVideoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.video.OperatePreloadVideoTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.video.SaveVideoToAlbumApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.CheckDownloadAppEnabledApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateDownloadGameAppTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateDownloadTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateRequestTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateSocketTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateUploadTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.OperateDownloadTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.OperateRequestTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.OperateSocketTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.OperateUploadTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.AwemeCheckGroupInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.AwemeCreateGroupInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.AwemeJoinGroupApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.CheckFollowAwemeStateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.FollowDesignateAwemeUserApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.InnerJoinUnionGroupApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.NavigateToVideoViewApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.OpenAwemeUserProfileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.OpenCardProfileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.ShowDouyinOpenAuthApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.ShowEncourageCardApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.opendata.ResizeGameScreenApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.verify.StartFacialRecognitionVerifyApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.verify.StartPayFacialRecognitionVerifyApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.opendata.ApiGetCloudStorageByRelationHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.opendata.ApiGetUserCloudStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.opendata.ApiRemoveUserCloudStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.opendata.ApiSetUserCloudStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.path.GetPkgDirRealPathApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.path.GetUserDirRealPathHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.pay.RequestLynxPaymentApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.pay.RequestPaymentApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.pay.RequestWXH5PaymentApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.pay.RequestWXPaymentApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.permission.AuthorizeApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.preference.GetSettingApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.preference.OpenSettingApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.rank.GetRankDataProgramApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.rank.GetRankListProgramApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.rank.SetRankDataProgramApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.reportpoints.ReportPointsProgramApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.restart.RestartMiniProgramApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.revisit.ShowRevisitGuideApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.scene.OperateSceneApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.scene.ReportSceneEventApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.screenrecord.OperateUserScreenRecordAbilityApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.share.SendMessageToFriendApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.share.SetShareMenuVisibleApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.share.ShareAppMessageDirectlyApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.shortcut.ApiAddShortcutHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.shortcut.ApiCheckShortcutHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiClearStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiGetStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiGetStorageInfoHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiInnerGetStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiInnerSetStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiOptInternalStorageSyncHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiRemoveStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiSetStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.storage.GetStorageFilePathApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.subscribe.CheckSubscribeFeedApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.subscribe.RequestSubscribeFeedApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.subscribe.SubscribeMessageApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.udpsocket.OperateUdpSocketSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ui.ShowActivityEnterApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ui.canvas.CanvasMeasureTxtAPiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ui.keyboard.HideKeyboardApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ui.titlebar.GetMenuButtonBoundingClientRectApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ui.titlebar.SetMenuButtonVisibilityApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ui.titlebar.ShowMorePanelApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.user.HostLoginApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.vconsole.SetEnableDebugApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.vconsole.ShowVConsoleHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.video.MergeVideoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.adcommerce.AdTrackUrlsApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.adcommerce.SendAdLogApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.adcommerce.SendLogV3ApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CallContainerApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudUploadFileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CreateCloudSocketTaskSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CreateInnerGatewayRequestApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.OperateCloudSocketTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.audio.AddAudioTrackApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.audio.GetVolumeControlStreamApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.audio.SetVolumeControlStreamApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.banner.OperateGameBannerApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.btn.CreateInteractiveButtonApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.btn.OperateInteractiveButtonApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.keyboard.ShowKeyboardApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.keyboard.UpdateKeyboardApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.live.OperateGameLiveApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.live.ShowLiveGuidePanelApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.pay.OnPayStateChangedApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.rank.ApiGetRankDataHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.rank.ApiSetRankDataHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.rank.ApiSetUserGroupHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.record.ApiOperateScreenRecorderHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.rtc.CreateRtcEngineApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.rtc.OperateRtcEngineApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.social.CreateInvitePanelApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.subpkg.CreateLoadSubPkgTaskHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.subpkg.CreateLoadSubPkgTaskHandlerSync;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.uc.CallUNMethodApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.uc.UcGetOrderStatusApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.uc.UcPayCompleteApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.uc.UcPayFailApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.uc.UcPaySuccessApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.component.nativeview.api.InsertWebViewApiHandler;
import com.minigame.merge.miniapp.component.nativeview.api.RemoveWebViewApiHandler;
import com.minigame.merge.miniapp.component.nativeview.api.UpdateWebViewApiHandler;
import com.minigame.merge.miniapp.component.nativeview.video.InsertVideoPlayerApiHandler;
import com.minigame.merge.miniapp.component.nativeview.video.RemoveVideoPlayerApiHandler;
import com.minigame.merge.miniapp.component.nativeview.video.UpdateVideoPlayerApiHandler;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.game.health.GameHealthService;
import com.minigame.merge.miniapp.game.more.api.handler.ShowMoreGamesModalApiHandler;
import com.minigame.merge.miniapp.game.more.common.MGUtil;
import com.minigame.merge.miniapp.game.more.common.entity.MGMetaInfoDataEntity;
import com.minigame.merge.miniapp.game.more.v2.io.MGBoxIPCFileUtil;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.mix.IUnityMixService;
import com.minigame.merge.miniapp.mix.UnityPluginLoadingService;
import com.minigame.merge.miniapp.mix.loading.entity.CustomLoadingConfig;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Etv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2300161Etv implements IApiHandlerFetcher {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
    public final AbsApiHandler fetchApiHandler(final IApiRuntime iApiRuntime, ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        apiName.getClass();
        switch (apiName.hashCode()) {
            case -2139808842:
                if (apiName.equals("appendFile")) {
                    return new ApiAppendFileHandler(iApiRuntime, C2300171Etw.n0);
                }
                return null;
            case -2118744116:
                if (apiName.equals("ftruncate")) {
                    return new ApiFtruncateHandler(iApiRuntime, C2300171Etw.D0);
                }
                return null;
            case -2107296591:
                if (apiName.equals("destroyAudioInstance")) {
                    return new DestroyAudioInstanceApiHandler(iApiRuntime, C2300171Etw.LLLLZI);
                }
                return null;
            case -2101490372:
                if (apiName.equals("setImRankData")) {
                    return new SetRankDataProgramApiHandler(iApiRuntime, C2300171Etw.LLLZLL);
                }
                return null;
            case -2092248670:
                if (apiName.equals("operateGameLive")) {
                    return new OperateGameLiveApiHandler(iApiRuntime, C2300171Etw.LJJJJ);
                }
                return null;
            case -2073025383:
                if (apiName.equals("saveFile")) {
                    return new ApiSaveFileHandler(iApiRuntime, C2300171Etw.a0);
                }
                return null;
            case -2056950218:
                if (apiName.equals("requestWXPayment")) {
                    return new RequestWXPaymentApiHandler(iApiRuntime, C2300171Etw.G0);
                }
                return null;
            case -2056786814:
                if (apiName.equals("removeHostEventListener")) {
                    return new RemoveHostEventListenerApiHandler(iApiRuntime, C2300171Etw.LLZL);
                }
                return null;
            case -2050074504:
                if (apiName.equals("setRankData")) {
                    return new ApiSetRankDataHandler(iApiRuntime, C2300171Etw.LJJIIZ);
                }
                return null;
            case -2029320615:
                if (apiName.equals("sortFavorites")) {
                    return new SortFavoritesApiHandler(iApiRuntime, C2300171Etw.LLILZ);
                }
                return null;
            case -1998156817:
                if (apiName.equals("openFeedback")) {
                    return new OpenFeedbackApiHandler(iApiRuntime, C2300171Etw.LJIILJJIL);
                }
                return null;
            case -1995982721:
                if (apiName.equals("removeSavedFile")) {
                    return new ApiRemoveSavedFileHandler(iApiRuntime, C2300171Etw.LLLIZZ);
                }
                return null;
            case -1978676430:
                if (apiName.equals("cloudUploadFile")) {
                    return new CloudUploadFileApiHandler(iApiRuntime, C2300171Etw.i1);
                }
                return null;
            case -1977595937:
                if (apiName.equals("getFavoritesList")) {
                    return new GetFavoritesListApiHandler(iApiRuntime, C2300171Etw.LLILLJJLI);
                }
                return null;
            case -1961494676:
                if (apiName.equals("getRankData")) {
                    return new ApiGetRankDataHandler(iApiRuntime, C2300171Etw.LJJIIJZLJL);
                }
                return null;
            case -1925380643:
                if (apiName.equals("chooseAddress")) {
                    return new ChooseAddressHandler(iApiRuntime, C2300171Etw.LJIILL);
                }
                return null;
            case -1920105040:
                if (apiName.equals("showModal")) {
                    return new ShowModalApiHandler(iApiRuntime, C2300171Etw.LJIIJ);
                }
                return null;
            case -1913642710:
                if (apiName.equals("showToast")) {
                    return new ShowToastApiHandler(iApiRuntime, C2300171Etw.LJIIIIZZ);
                }
                return null;
            case -1908087954:
                if (apiName.equals("clearStorage")) {
                    return new ApiClearStorageHandler(iApiRuntime, C2300171Etw.y);
                }
                return null;
            case -1871877439:
                if (apiName.equals("navigateToMiniProgram")) {
                    return new NavigateToMiniProgramApiHandler(iApiRuntime, C2300171Etw.LJII);
                }
                return null;
            case -1865144703:
                if (apiName.equals("setVolumeControlStream")) {
                    return new SetVolumeControlStreamApiHandler(iApiRuntime, C2300171Etw.LJJIJLIJ);
                }
                return null;
            case -1851209669:
                if (apiName.equals("getSavedFileInfo")) {
                    return new ApiGetSavedFileInfoHandler(iApiRuntime, C2300171Etw.LLLILZLLLI);
                }
                return null;
            case -1851124693:
                if (apiName.equals("getSavedFileList")) {
                    return new ApiGetSavedFileListHandler(iApiRuntime, C2300171Etw.LLLILZJ);
                }
                return null;
            case -1845550614:
                if (apiName.equals("innerSetStorageSync")) {
                    return new ApiInnerSetStorageHandler(iApiRuntime, C2300171Etw.LLLL);
                }
                return null;
            case -1839641016:
                if (apiName.equals("getExtConfigSync")) {
                    return new GetExtConfigTwinApiHandler(iApiRuntime, C2300171Etw.LJLJJL);
                }
                return null;
            case -1813890125:
                if (apiName.equals("responseApiToCloudGame")) {
                    return new ResponseApiToCloudGameApiHandler(iApiRuntime, C2300171Etw.LJLLI);
                }
                return null;
            case -1813545045:
                if (apiName.equals("measureText")) {
                    return new CanvasMeasureTxtAPiHandler(iApiRuntime, C2300171Etw.e1);
                }
                return null;
            case -1812996649:
                if (apiName.equals("applyUpdate")) {
                    return new ApplyUpdateApiHandler(iApiRuntime, C2300171Etw.f4856m);
                }
                return null;
            case -1809877787:
                if (apiName.equals("startGameRecord")) {
                    return new ApiOperateScreenRecorderHandler(iApiRuntime, C2300171Etw.LJJIJ);
                }
                return null;
            case -1798801137:
                if (apiName.equals("followDesignateAwemeUser")) {
                    return new FollowDesignateAwemeUserApiHandler(iApiRuntime, C2300171Etw.LLLLIIL);
                }
                return null;
            case -1796610084:
                if (apiName.equals("shareVideo")) {
                    return new ShareAppMessageDirectlyApiHandler(iApiRuntime, C2300171Etw.LJLJLLL);
                }
                return null;
            case -1786198341:
                if (apiName.equals("addToFavorites")) {
                    return new AddToFavoritesApiHandler(iApiRuntime, C2300171Etw.LLILL);
                }
                return null;
            case -1756355064:
                if (apiName.equals("getConnectedWifi")) {
                    return new GetConnectedWifiApiHandler(iApiRuntime, C2300171Etw.LLJJJJLIIL);
                }
                return null;
            case -1753281062:
                if (apiName.equals("offGetWifiList")) {
                    return new ListenWifiListStateApiHandler(iApiRuntime, C2300171Etw.LLJL);
                }
                return null;
            case -1722052042:
                if (apiName.equals("checkFeedSubscribeStatus")) {
                    return new CheckSubscribeFeedApiHandler(iApiRuntime, C2300171Etw.LL);
                }
                return null;
            case -1711159612:
                if (apiName.equals("launchAppDirectly")) {
                    return new ApiLaunchAppDirectlyHandler(iApiRuntime, C2300171Etw.LLZLL);
                }
                return null;
            case -1701611132:
                if (apiName.equals("chooseImage")) {
                    return new ChooseImageApiHandler(iApiRuntime, C2300171Etw.LLLLLLJ);
                }
                return null;
            case -1689721692:
                if (apiName.equals("chooseVideo")) {
                    return new ChooseVideoApiHandler(iApiRuntime, C2300171Etw.LLLLZLLLI);
                }
                return null;
            case -1685952733:
                if (apiName.equals("stopGyroscope")) {
                    return new OperateGyroscopeApiHandler(iApiRuntime, C2300171Etw.LLJJJIL);
                }
                return null;
            case -1650151807:
                if (apiName.equals("openAwemeUserProfile")) {
                    return new OpenAwemeUserProfileApiHandler(iApiRuntime, C2300171Etw.LLLLIIIILLL);
                }
                return null;
            case -1650105360:
                if (apiName.equals("getLaunchOptionsSync")) {
                    return new GetLaunchOptionSyncHandler(iApiRuntime, C2300171Etw.LJIJI);
                }
                return null;
            case -1648185211:
                if (apiName.equals("stopGameRecord")) {
                    return new ApiOperateScreenRecorderHandler(iApiRuntime, C2300171Etw.LJJIJIIJI);
                }
                return null;
            case -1643210392:
                if (apiName.equals("createLoadSubPackageTaskSync")) {
                    return new CreateLoadSubPkgTaskHandlerSync(iApiRuntime, C2300171Etw.LJJLIIIJILLIZJL);
                }
                return null;
            case -1641549650:
                if (apiName.equals("getSystemInfoSync")) {
                    return new GetSystemInfoTwinApiHandler(iApiRuntime, C2300171Etw.LJIIZILJ);
                }
                return null;
            case -1605261470:
                if (apiName.equals("startFacialRecognitionVerify")) {
                    return new StartFacialRecognitionVerifyApiHandler(iApiRuntime, C2300171Etw.LLLLJI);
                }
                return null;
            case -1600367225:
                if (apiName.equals("readZipEntry")) {
                    return new ApiReadZipEntryHandler(iApiRuntime, C2300171Etw.l0);
                }
                return null;
            case -1595667102:
                if (apiName.equals("createVideoAd")) {
                    return new CreateVideoAdApiHandler(iApiRuntime, C2300171Etw.F);
                }
                return null;
            case -1594782195:
                if (apiName.equals("getExtConfig")) {
                    return new GetExtConfigTwinApiHandler(iApiRuntime, C2300171Etw.LJLJJI);
                }
                return null;
            case -1575574577:
                if (apiName.equals("openCardProfile")) {
                    return new OpenCardProfileApiHandler(iApiRuntime, C2300171Etw.LLLLIILL);
                }
                return null;
            case -1574561970:
                if (apiName.equals("unlinkSync")) {
                    return new ApiUnLinkHandler(iApiRuntime, C2300171Etw.f0);
                }
                return null;
            case -1562073347:
                if (apiName.equals("requestFeedSubscribe")) {
                    return new RequestSubscribeFeedApiHandler(iApiRuntime, C2300171Etw.LJZL);
                }
                return null;
            case -1528590803:
                if (apiName.equals("rmdirSync")) {
                    return new ApiRmDirHandler(iApiRuntime, C2300171Etw.Z);
                }
                return null;
            case -1432920999:
                if (apiName.equals("restartMiniProgramSync")) {
                    return new RestartMiniProgramApiHandler(iApiRuntime, C2300171Etw.LJLLJ);
                }
                return null;
            case -1428214935:
                if (apiName.equals("ucPaySuccess")) {
                    return new UcPaySuccessApiHandler(iApiRuntime, C2300171Etw.LJJJJZ);
                }
                return null;
            case -1423461020:
                if (apiName.equals("access")) {
                    return new ApiAccessHandler(iApiRuntime, C2300171Etw.f4853O);
                }
                return null;
            case -1406748165:
                if (apiName.equals("writeFile")) {
                    return new ApiWriteFileHandler(iApiRuntime, C2300171Etw.i0);
                }
                return null;
            case -1406345446:
                if (apiName.equals("writeSync")) {
                    return new ApiWriteHandler(iApiRuntime, C2300171Etw.w0);
                }
                return null;
            case -1383206285:
                if (apiName.equals("previewImage")) {
                    return new PreviewImageApiHandler(iApiRuntime, C2300171Etw.LLLLLLLLL);
                }
                return null;
            case -1360764789:
                if (apiName.equals("vibrateLong")) {
                    return new VibrateApiHandler(iApiRuntime, C2300171Etw.LJLIL);
                }
                return null;
            case -1351071995:
                if (apiName.equals("getUseDuration")) {
                    return new GetUseDurationApiHandler(iApiRuntime, C2300171Etw.Z0);
                }
                return null;
            case -1350947233:
                if (apiName.equals("setScreenBrightness")) {
                    return new SetScreenBrightnessApiHandler(iApiRuntime, C2300171Etw.LJJLIIJ);
                }
                return null;
            case -1337695621:
                if (apiName.equals("_webviewGetPhoneNumber")) {
                    return new GetPhoneNumberApiHandler(iApiRuntime, C2300171Etw.LLFII);
                }
                return null;
            case -1334556682:
                if (apiName.equals("openModalWebview")) {
                    return new OpenModalWebviewApiHandler(iApiRuntime, C2300171Etw.LLZZZZ);
                }
                return null;
            case -1333141828:
                if (apiName.equals("hideShareMenu")) {
                    return new SetShareMenuVisibleApiHandler(iApiRuntime, C2300171Etw.LJLJL);
                }
                return null;
            case -1330493515:
                if (apiName.equals("saveImageToPhotosAlbum")) {
                    return new SaveImageToAlbumApiHandler(iApiRuntime, C2300171Etw.LLLLLLL);
                }
                return null;
            case -1321203688:
                if (apiName.equals("removeVideoPlayer")) {
                    return new RemoveVideoPlayerApiHandler(iApiRuntime, C2300171Etw.LIZLLL);
                }
                return null;
            case -1316780025:
                if (apiName.equals("addShortcut")) {
                    return new ApiAddShortcutHandler(iApiRuntime, C2300171Etw.LLFFF);
                }
                return null;
            case -1309201344:
                if (apiName.equals("showEncourageCard")) {
                    return new ShowEncourageCardApiHandler(iApiRuntime, C2300171Etw.LLLLILI);
                }
                return null;
            case -1305252249:
                if (apiName.equals("createRtcEngine")) {
                    return new CreateRtcEngineApiHandler(iApiRuntime, C2300171Etw.LJJJJL);
                }
                return null;
            case -1274627634:
                if (apiName.equals("getStorageInfoSync")) {
                    return new ApiGetStorageInfoHandler(iApiRuntime, C2300171Etw.f4857t);
                }
                return null;
            case -1272165862:
                if (apiName.equals("getSetting")) {
                    return new GetSettingApiHandler(iApiRuntime, C2300171Etw.LLIL);
                }
                return null;
            case -1266638902:
                if (apiName.equals("operateUploadTask")) {
                    return new OperateUploadTaskApiHandler(iApiRuntime, C2300171Etw.S0);
                }
                return null;
            case -1265308152:
                if (apiName.equals("getGameClubData")) {
                    return new GetGameClubDataApiHandler(iApiRuntime, C2300171Etw.LLJJIII);
                }
                return null;
            case -1258610977:
                if (apiName.equals("operateRtcEngine")) {
                    return new OperateRtcEngineApiHandler(iApiRuntime, C2300171Etw.LJJJJLI);
                }
                return null;
            case -1257945945:
                if (!apiName.equals("showSuspendDialog")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity = C2300171Etw.LJJIII;
                return new AbsShowSuspendDialogApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0wnY
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
                    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsShowSuspendDialogApiHandler
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void handleApi(com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsShowSuspendDialogApiHandler.ParamParser r7, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r8) throws org.json.JSONException {
                        /*
                            r6 = this;
                            java.lang.String r0 = "paramParser"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                            java.lang.String r0 = "apiInvokeInfo"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            java.lang.Integer r0 = r7.cmd
                            if (r0 == 0) goto L5d
                            int r1 = r0.intValue()
                            r0 = 100
                            if (r0 != r1) goto L5d
                            org.json.JSONObject r1 = r7.extra
                            java.lang.String r0 = "code"
                            r5 = -1
                            int r4 = r1.optInt(r0, r5)
                            org.json.JSONObject r2 = r7.extra
                            java.lang.String r1 = "message"
                            java.lang.String r0 = ""
                            java.lang.String r3 = r2.optString(r1, r0)
                            if (r5 == r4) goto L39
                            boolean r0 = android.text.TextUtils.isEmpty(r3)
                            if (r0 == 0) goto L3c
                            if (r5 == r4) goto L39
                            java.lang.String r0 = "extra.message"
                        L35:
                            r6.callbackInvalidInput(r0)
                            return
                        L39:
                            java.lang.String r0 = "extra.code"
                            goto L35
                        L3c:
                            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.getContext()
                            java.lang.Class<com.minigame.merge.miniapp.game.health.GameHealthService> r0 = com.minigame.merge.miniapp.game.health.GameHealthService.class
                            com.bytedance.bdp.appbase.context.service.ContextService r2 = r1.getService(r0)
                            java.lang.String r0 = "null cannot be cast to non-null type com.minigame.merge.miniapp.game.health.AntiAddictionMgr"
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
                            com.minigame.merge.miniapp.game.health.AntiAddictionMgr r2 = (com.minigame.merge.miniapp.game.health.AntiAddictionMgr) r2
                            r0 = -15098(0xffffffffffffc506, float:NaN)
                            if (r4 != r0) goto L5b
                            r1 = 1
                        L52:
                            X.0wnZ r0 = new X.0wnZ
                            r0.<init>()
                            r2.applyOverpayment(r3, r1, r0)
                            return
                        L5b:
                            r1 = 0
                            goto L52
                        L5d:
                            java.lang.String r0 = "cmd"
                            r6.callbackInvalidInput(r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1798690wnY.handleApi(com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsShowSuspendDialogApiHandler$ParamParser, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
                    }
                };
            case -1251412231:
                if (apiName.equals("renameSync")) {
                    return new ApiRenameHandler(iApiRuntime, C2300171Etw.f4854X);
                }
                return null;
            case -1225644142:
                if (apiName.equals("setKeepScreenOn")) {
                    return new SetKeepScreenOnApiHandler(iApiRuntime, C2300171Etw.LJJLJ);
                }
                return null;
            case -1196745559:
                if (apiName.equals("requestWXH5Payment")) {
                    return new RequestWXH5PaymentApiHandler(iApiRuntime, C2300171Etw.H0);
                }
                return null;
            case -1193916087:
                if (apiName.equals("createDownloadTask")) {
                    return new CreateDownloadTaskApiHandler(iApiRuntime, C2300171Etw.N0);
                }
                return null;
            case -1166168941:
                if (apiName.equals("getStorageInfo")) {
                    return new ApiGetStorageInfoHandler(iApiRuntime, C2300171Etw.s);
                }
                return null;
            case -1165860224:
                if (apiName.equals("getStorageSync")) {
                    return new ApiGetStorageHandler(iApiRuntime, C2300171Etw.r);
                }
                return null;
            case -1161747819:
                if (apiName.equals("removeUserCloudStorage")) {
                    return new ApiRemoveUserCloudStorageHandler(iApiRuntime, C2300171Etw.LLIIZ);
                }
                return null;
            case -1142033889:
                if (apiName.equals("accessSync")) {
                    return new ApiAccessHandler(iApiRuntime, C2300171Etw.P);
                }
                return null;
            case -1130801871:
                if (apiName.equals("sendRealtimeLog")) {
                    return new SendRealtimeLogApiHandler(iApiRuntime, C2300171Etw.LLLIILIL);
                }
                return null;
            case -1122086302:
                if (apiName.equals("operateRecorder")) {
                    return new OperateRecorderApiHandler(iApiRuntime, C2300171Etw.LLLLLZIL);
                }
                return null;
            case -1099734237:
                if (apiName.equals("mergeVideo")) {
                    return new MergeVideoApiHandler(iApiRuntime, C2300171Etw.LLLZIL);
                }
                return null;
            case -1093043208:
                if (apiName.equals("operateInnerUploadTask")) {
                    return new OperateUploadTaskApiHandler(iApiRuntime, C2300171Etw.U0);
                }
                return null;
            case -1086481308:
                if (apiName.equals("preloadMiniProgram")) {
                    return new PreloadMiniProgramApiHandler(iApiRuntime, C2300171Etw.LLZZZIL);
                }
                return null;
            case -1072939728:
                if (apiName.equals("addToUserFavorites")) {
                    return new AddToUserFavoritesApiHandler(iApiRuntime, C2300171Etw.LLILLIZIL);
                }
                return null;
            case -1055945373:
                if (apiName.equals("showDouyinOpenAuth")) {
                    return new ShowDouyinOpenAuthApiHandler(iApiRuntime, C2300171Etw.LLLLJ);
                }
                return null;
            case -996417679:
                if (apiName.equals("appendFileSync")) {
                    return new ApiAppendFileHandler(iApiRuntime, C2300171Etw.o0);
                }
                return null;
            case -992303044:
                if (apiName.equals("operateSocketTask")) {
                    return new OperateSocketTaskApiHandler(iApiRuntime, C2300171Etw.W0);
                }
                return null;
            case -985649064:
                if (apiName.equals("updateBannerAd")) {
                    return new UpdateBannerAdApiHandler(iApiRuntime, C2300171Etw.D);
                }
                return null;
            case -983696235:
                if (apiName.equals("operateInternalStorageSync")) {
                    return new ApiOptInternalStorageSyncHandler(iApiRuntime, C2300171Etw.A);
                }
                return null;
            case -971782057:
                if (apiName.equals("closeGiftPanelSync")) {
                    return new CloseGiftPanelApiHandler(iApiRuntime, C2300171Etw.LLJJI);
                }
                return null;
            case -963432642:
                if (!apiName.equals("authenticateRealName")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity2 = C2300171Etw.LJJII;
                return new AbsAuthenticateRealNameApiHandler(iApiRuntime, apiInfoEntity2) { // from class: X.0wn4
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(final ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0wn2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                IAppInfo appInfo;
                                final C1798390wn4 c1798390wn4 = this.a;
                                c1798390wn4.getClass();
                                String appId = HostAppInfoUtil.getInstance().getAppId();
                                BdpAppContext context = c1798390wn4.getContext();
                                String appId2 = null;
                                if ((context instanceof BdpAppContext) && context != null && (appInfo = context.getAppInfo()) != null) {
                                    appId2 = appInfo.getAppId();
                                }
                                Intrinsics.checkNotNull(appId2);
                                if (!TextUtils.isEmpty(appId) && !TextUtils.isEmpty(appId2)) {
                                    C0JJ3 hostClientUserInfo = ((UserInfoManager) c1798390wn4.getContext().getService(UserInfoManager.class)).getHostClientUserInfo();
                                    String strLIZJ = C483820IrR.LIZJ(appId2);
                                    if (hostClientUserInfo.LJFF && !TextUtils.isEmpty(hostClientUserInfo.LJI) && !TextUtils.isEmpty(strLIZJ)) {
                                        long jNowDiff = TimeMeter.nowDiff(C475030IdG.LIZ);
                                        ContextService service = c1798390wn4.getContext().getService(GameHealthService.class);
                                        Intrinsics.checkNotNull(service, "null cannot be cast to non-null type com.minigame.merge.miniapp.game.health.AntiAddictionMgr");
                                        ((AntiAddictionMgr) service).getAntiConfig().getClass();
                                        if (jNowDiff > PageSessionHandleDelay.DEFAULT) {
                                            c1798390wn4.callbackNotTriggerByGesture();
                                            return;
                                        }
                                        GameHealthService gameHealthService = (GameHealthService) c1798390wn4.getContext().getService(GameHealthService.class);
                                        if (gameHealthService.isShipRealNameAuth()) {
                                            return;
                                        }
                                        Boolean isUserVerifiedFromCache = gameHealthService.getIsUserVerifiedFromCache();
                                        Boolean bool = Boolean.TRUE;
                                        if (Intrinsics.areEqual(bool, isUserVerifiedFromCache)) {
                                            c1798390wn4.callbackAlreadyAuthenticated();
                                            return;
                                        }
                                        if (!Intrinsics.areEqual(Boolean.FALSE, isUserVerifiedFromCache)) {
                                            JSONObject jSONObjectRequestIsUserVerified = ((GameHealthService) c1798390wn4.getContext().getService(GameHealthService.class)).requestIsUserVerified(appId, appId2, strLIZJ);
                                            if (jSONObjectRequestIsUserVerified == null) {
                                                c1798390wn4.callbackInternalError();
                                                return;
                                            }
                                            if (jSONObjectRequestIsUserVerified.has("__error__")) {
                                                if (3 == jSONObjectRequestIsUserVerified.optInt("__error__")) {
                                                    c1798390wn4.callbackNetworkError();
                                                    return;
                                                } else {
                                                    c1798390wn4.callbackInternalError();
                                                    return;
                                                }
                                            }
                                            int iOptInt = jSONObjectRequestIsUserVerified.optInt("errcode");
                                            JSONObject jSONObjectOptJSONObject = jSONObjectRequestIsUserVerified.optJSONObject("data");
                                            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("isVerified")) {
                                                if (iOptInt != 0) {
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append('(');
                                                    sb.append(iOptInt);
                                                    sb.append(')');
                                                    c1798390wn4.callbackAuthFailed(StringBuilderCache.release(sb));
                                                    return;
                                                }
                                                if (Intrinsics.areEqual(bool, Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("isVerified")))) {
                                                    c1798390wn4.callbackAlreadyAuthenticated();
                                                    return;
                                                }
                                            } else {
                                                c1798390wn4.callbackDataError();
                                                return;
                                            }
                                        }
                                        ContextService service2 = c1798390wn4.getContext().getService(GameHealthService.class);
                                        Intrinsics.checkNotNull(service2, "null cannot be cast to non-null type com.minigame.merge.miniapp.game.health.AntiAddictionMgr");
                                        ((AntiAddictionMgr) service2).applyVerifyGuide("api", new InterfaceC1797940wmL() { // from class: X.0wn3
                                            @Override // X.InterfaceC1797940wmL
                                            public final void LIZ(int i, JSONObject jSONObject) {
                                                String strRelease;
                                                AppBrandLogger.i("AuthenticateRealNameApiHandler", "API apply VerifyGuide Failed", Integer.valueOf(i));
                                                if (i != 0) {
                                                    if (i != 2) {
                                                        if (jSONObject != null && jSONObject.has("__error__")) {
                                                            int iOptInt2 = jSONObject.optInt("__error__");
                                                            if (6 == iOptInt2) {
                                                                callbackNetworkError();
                                                                return;
                                                            }
                                                            if (50010 == iOptInt2) {
                                                                callbackAlreadyAuthenticated();
                                                                return;
                                                            }
                                                            StringBuilder sb2 = StringBuilderCache.get();
                                                            sb2.append('(');
                                                            sb2.append(iOptInt2);
                                                            sb2.append(')');
                                                            strRelease = StringBuilderCache.release(sb2);
                                                        } else {
                                                            strRelease = "";
                                                        }
                                                        callbackAuthFailed(strRelease);
                                                        return;
                                                    }
                                                    callbackAuthCanceled();
                                                    return;
                                                }
                                                callbackOk();
                                            }
                                        });
                                        return;
                                    }
                                    c1798390wn4.callbackUnLogged();
                                    return;
                                }
                                c1798390wn4.callbackNativeException(new RuntimeException("empty aid or appId"));
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity2);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity2, "apiInfoEntity");
                    }
                };
            case -949275885:
                if (apiName.equals("operateInterstitialAd")) {
                    return new OperateInterstitialAdApiHandler(iApiRuntime, C2300171Etw.H);
                }
                return null;
            case -944934523:
                if (apiName.equals("openDocument")) {
                    return new OpenDocumentApiHandler(iApiRuntime, C2300171Etw.LLLZL);
                }
                return null;
            case -944833327:
                if (apiName.equals("followOfficialAccount")) {
                    return new ApiFollowOfficialAccountHandler(iApiRuntime, C2300171Etw.LLIIJLIL);
                }
                return null;
            case -934594754:
                if (apiName.equals("rename")) {
                    return new ApiRenameHandler(iApiRuntime, C2300171Etw.W);
                }
                return null;
            case -933251701:
                if (apiName.equals("createBannerAd")) {
                    return new CreateBannerAdApiHandler(iApiRuntime, C2300171Etw.C);
                }
                return null;
            case -900183454:
                if (apiName.equals("operateGameBanner")) {
                    return new OperateGameBannerApiHandler(iApiRuntime, C2300171Etw.LJJJI);
                }
                return null;
            case -891002358:
                if (apiName.equals("scanCode")) {
                    return new ScanCodeApiHandler(iApiRuntime, C2300171Etw.LJJLIIIJLLLLLLLZ);
                }
                return null;
            case -888091149:
                if (apiName.equals("getImageInfo")) {
                    return new GetImageInfoApiHandler(iApiRuntime, C2300171Etw.LLLLLLZ);
                }
                return null;
            case -886619478:
                if (apiName.equals("getClipboardData")) {
                    return new GetClipboardDataApiHandler(iApiRuntime, C2300171Etw.LLJJJJJIL);
                }
                return null;
            case -885048637:
                if (apiName.equals("insertVideoPlayer")) {
                    return new InsertVideoPlayerApiHandler(iApiRuntime, C2300171Etw.LIZ);
                }
                return null;
            case -881434273:
                if (apiName.equals("createFollowButton")) {
                    return new ApiCreateFollowButtonHandler(iApiRuntime, C2300171Etw.LLIIIL);
                }
                return null;
            case -867956686:
                if (apiName.equals("readFile")) {
                    return new ApiReadFileHandler(iApiRuntime, C2300171Etw.g0);
                }
                return null;
            case -867553967:
                if (apiName.equals("readSync")) {
                    return new ApiReadHandler(iApiRuntime, C2300171Etw.y0);
                }
                return null;
            case -857925820:
                if (apiName.equals("reportPageTimeline")) {
                    return new PageTimelineApiHandler(iApiRuntime, C2300171Etw.LLLF);
                }
                return null;
            case -855847359:
                if (apiName.equals("operateModalWebviewState")) {
                    return new OperateModalWebviewStateApiHandler(iApiRuntime, C2300171Etw.b);
                }
                return null;
            case -847413691:
                if (apiName.equals("getStorage")) {
                    return new ApiGetStorageHandler(iApiRuntime, C2300171Etw.q);
                }
                return null;
            case -841811261:
                if (apiName.equals("showFavoriteGuide")) {
                    return new ShowFavoriteGuideApiHandler(iApiRuntime, C2300171Etw.LLILZIL);
                }
                return null;
            case -840447469:
                if (apiName.equals("unlink")) {
                    return new ApiUnLinkHandler(iApiRuntime, C2300171Etw.e0);
                }
                return null;
            case -808937432:
                if (apiName.equals("getMemInfoSync")) {
                    return new GetMemInfoSyncApiHandler(iApiRuntime, C2300171Etw.LJL);
                }
                return null;
            case -805738695:
                if (apiName.equals("canLaunchAppSync")) {
                    return new ApiCanLaunchAppHandler(iApiRuntime, C2300171Etw.LLZLLIL);
                }
                return null;
            case -801459998:
                if (apiName.equals("callHostMethodSync")) {
                    return new CallHostMethodSyncApiHandler(iApiRuntime, C2300171Etw.LLLZZIL);
                }
                return null;
            case -799949100:
                if (apiName.equals("saveFileSync")) {
                    return new ApiSaveFileHandler(iApiRuntime, C2300171Etw.b0);
                }
                return null;
            case -761087521:
                if (apiName.equals("createInvitePanel")) {
                    return new CreateInvitePanelApiHandler(iApiRuntime, C2300171Etw.LJJJLZIJ);
                }
                return null;
            case -734965087:
                if (apiName.equals("hostLogin")) {
                    return new HostLoginApiHandler(iApiRuntime, C2300171Etw.c);
                }
                return null;
            case -734079374:
                if (apiName.equals("readdirSync")) {
                    return new ApiReadDirHandler(iApiRuntime, C2300171Etw.V);
                }
                return null;
            case -732466452:
                if (apiName.equals("chooseLocation")) {
                    return new ChooseLocationApiHandler(iApiRuntime, C2300171Etw.LJJLIIIJJIZ);
                }
                return null;
            case -719369591:
                if (apiName.equals("onPayStatesChanged")) {
                    return new OnPayStateChangedApiHandler(iApiRuntime, C2300171Etw.LJJIFFI);
                }
                return null;
            case -691363368:
                if (apiName.equals("ucGetOrderStatus")) {
                    return new UcGetOrderStatusApiHandler(iApiRuntime, C2300171Etw.LJJJJLL);
                }
                return null;
            case -688781993:
                if (apiName.equals("removeStorage")) {
                    return new ApiRemoveStorageHandler(iApiRuntime, C2300171Etw.u);
                }
                return null;
            case -680743539:
                if (apiName.equals("stopDeviceMotionListening")) {
                    return new DeviceOrientationStopListenApiHandler(iApiRuntime, C2300171Etw.LJJLIIIJLJLI);
                }
                return null;
            case -675409121:
                if (apiName.equals("checkDownloadGameEnabled")) {
                    return new CheckDownloadAppEnabledApiHandler(iApiRuntime, C2300171Etw.X0);
                }
                return null;
            case -675127954:
                if (apiName.equals("launchApp")) {
                    return new LaunchAppHandler(iApiRuntime, C2300171Etw.LLD);
                }
                return null;
            case -672255559:
                if (apiName.equals("reflectMethodSync")) {
                    return new ReflectApiHandler(iApiRuntime, C2300171Etw.d);
                }
                return null;
            case -666010662:
                if (apiName.equals("operateVideoAd")) {
                    return new OperateVideoAdApiHandler(iApiRuntime, C2300171Etw.G);
                }
                return null;
            case -652258705:
                if (apiName.equals("showActivityAd")) {
                    return new ShowActivityEnterApiHandler(iApiRuntime, C2300171Etw.f4852J);
                }
                return null;
            case -650072649:
                if (apiName.equals("getLocalPhoneNumberToken")) {
                    return new GetLocalPhoneNumberTokenApiHandler(iApiRuntime, C2300171Etw.LLIFFJFJJ);
                }
                return null;
            case -619058524:
                if (apiName.equals("closeModalWebview")) {
                    return new CloseModalWebviewApiHandler(iApiRuntime, C2300171Etw.a);
                }
                return null;
            case -617633438:
                if (apiName.equals("getLocalPhoneNumber")) {
                    return new GetLocalPhoneNumberApiHandler(iApiRuntime, C2300171Etw.LLI);
                }
                return null;
            case -550543988:
                if (apiName.equals("showActionSheet")) {
                    return new ShowActionSheetApiHandler(iApiRuntime, C2300171Etw.LJIIJJI);
                }
                return null;
            case -546373279:
                if (apiName.equals("callInnerHostMethod")) {
                    return new CallHostMethodApiHandler(iApiRuntime, C2300171Etw.LLZIL);
                }
                return null;
            case -529913756:
                if (apiName.equals("checkScene")) {
                    return new OperateSceneApiHandler(iApiRuntime, C2300171Etw.LLIZLLLIL);
                }
                return null;
            case -516489038:
                if (apiName.equals("reportAnalytics")) {
                    return new ReportAnalyticsApiHandler(iApiRuntime, C2300171Etw.LLJLIL);
                }
                return null;
            case -516304011:
                if (apiName.equals("joinGroup")) {
                    return new AwemeJoinGroupApiHandler(iApiRuntime, C2300171Etw.LLLLLILLIL);
                }
                return null;
            case -515309424:
                if (apiName.equals("operateRequestTask")) {
                    return new OperateRequestTaskApiHandler(iApiRuntime, C2300171Etw.K0);
                }
                return null;
            case -506374511:
                if (apiName.equals("copyFile")) {
                    return new ApiCopyFileHandler(iApiRuntime, C2300171Etw.Q);
                }
                return null;
            case -504659963:
                if (apiName.equals("openSync")) {
                    return new ApiOpenHandler(iApiRuntime, C2300171Etw.u0);
                }
                return null;
            case -482496333:
                if (apiName.equals("closeSync")) {
                    return new ApiCloseHandler(iApiRuntime, C2300171Etw.s0);
                }
                return null;
            case -479918196:
                if (apiName.equals("enableAccelerometer")) {
                    return new EnableAccelerometerApiHandler(iApiRuntime, C2300171Etw.LLJJIJI);
                }
                return null;
            case -474342443:
                if (apiName.equals("getPkgDirRealPathSync")) {
                    return new GetPkgDirRealPathApiHandler(iApiRuntime, C2300171Etw.LLLIIIIL);
                }
                return null;
            case -453970459:
                if (apiName.equals("onBeforeCloseReturnSync")) {
                    return new OnBeforeCloseReturnSyncApiHandler(iApiRuntime, C2300171Etw.n);
                }
                return null;
            case -431751154:
                if (apiName.equals("operateGamePanel")) {
                    return new OperateGamePanelApiHandler(iApiRuntime, C2300171Etw.LLJILJILJ);
                }
                return null;
            case -430902094:
                if (apiName.equals("operateAudio")) {
                    return new OperateAudioApiHandler(iApiRuntime, C2300171Etw.LLLLZ);
                }
                return null;
            case -417988553:
                if (apiName.equals("sendUmengEventV1")) {
                    return new SendUmengEventV1ApiHandler(iApiRuntime, C2300171Etw.LLLIL);
                }
                return null;
            case -348232188:
                if (apiName.equals("showKeyboard")) {
                    return new ShowKeyboardApiHandler(iApiRuntime, C2300171Etw.LJJJJJ);
                }
                return null;
            case -345211634:
                if (apiName.equals("readCompressedFileSync")) {
                    return new ApiReadCompressedFileHandler(iApiRuntime, C2300171Etw.A0);
                }
                return null;
            case -334289232:
                if (apiName.equals("stopCompass")) {
                    return new CompassApiHandler(iApiRuntime, C2300171Etw.LLJJIJIL);
                }
                return null;
            case -330496154:
                if (apiName.equals("showECommerceAd")) {
                    return new ShowECommerceAdApiHandler(iApiRuntime, C2300171Etw.I);
                }
                return null;
            case -327434368:
                if (apiName.equals("updateLoadingProgress")) {
                    return new UpdateLoadingProgressHandler(iApiRuntime, C2300171Etw.LLLFZ);
                }
                return null;
            case -316023509:
                if (apiName.equals("getLocation")) {
                    return new GetLocationApiHandler(iApiRuntime, C2300171Etw.LJJLIIIJJI);
                }
                return null;
            case -311904710:
                if (apiName.equals("showErrorPage")) {
                    return new ShowErrorPageApiHandler(iApiRuntime, C2300171Etw.LLZZJLIL);
                }
                return null;
            case -309598258:
                if (apiName.equals("getRecentAppList")) {
                    return new GetRecentAppListApiHandler(iApiRuntime, C2300171Etw.LLZLLLL);
                }
                return null;
            case -295926431:
                if (apiName.equals("setAnalyticsConfigSync")) {
                    return new SetAnalyticsConfigSyncApiHandler(iApiRuntime, C2300171Etw.LLJLILLLLZIIL);
                }
                return null;
            case -271906454:
                if (apiName.equals("mkdirSync")) {
                    return new ApiMkDirHandler(iApiRuntime, C2300171Etw.T);
                }
                return null;
            case -262852276:
                if (apiName.equals("createCloudSocketTaskSync")) {
                    return new CreateCloudSocketTaskSyncApiHandler(iApiRuntime, C2300171Etw.g1);
                }
                return null;
            case -253179333:
                if (apiName.equals("shareAppMessageDirectly")) {
                    return new ShareAppMessageDirectlyApiHandler(iApiRuntime, C2300171Etw.LJLJLJ);
                }
                return null;
            case -238006873:
                if (apiName.equals("callHostMethod")) {
                    return new CallHostMethodApiHandler(iApiRuntime, C2300171Etw.LLZ);
                }
                return null;
            case -212986520:
                if (apiName.equals("operateGridGamePanel")) {
                    return new OperateGridGamePanel(iApiRuntime, C2300171Etw.LLJILLL);
                }
                return null;
            case -198427820:
                if (apiName.equals("navigateToVideoView")) {
                    return new NavigateToVideoViewApiHandler(iApiRuntime, C2300171Etw.LLLLIL);
                }
                return null;
            case -190555469:
                if (apiName.equals("updateVideoPlayer")) {
                    return new UpdateVideoPlayerApiHandler(iApiRuntime, C2300171Etw.LIZIZ);
                }
                return null;
            case -174193941:
                if (apiName.equals("enableUserScreenRecord")) {
                    return new OperateUserScreenRecordAbilityApiHandler(iApiRuntime, C2300171Etw.LLLLLL);
                }
                return null;
            case -159139010:
                if (apiName.equals("eventTracker")) {
                    return new EventTrackerApiHandler(iApiRuntime, C2300171Etw.LLLI);
                }
                return null;
            case -129445612:
                if (apiName.equals("createCanvasEnvSync")) {
                    return new CreateCanvasEnvSyncApiHandler(iApiRuntime, C2300171Etw.b1);
                }
                return null;
            case -128762883:
                if (apiName.equals("joinChatGroup")) {
                    return new JoinChatGroupApiHandler(iApiRuntime, C2300171Etw.LJZ);
                }
                return null;
            case -125689406:
                if (apiName.equals("reportSceneEvent")) {
                    return new ReportSceneEventApiHandler(iApiRuntime, C2300171Etw.LLJI);
                }
                return null;
            case -121795425:
                if (apiName.equals("getPerformanceTimingSync")) {
                    return new GetPerformanceTimingSyncApiHandler(iApiRuntime, C2300171Etw.k);
                }
                return null;
            case -73814410:
                if (apiName.equals("innerGetStorageSync")) {
                    return new ApiInnerGetStorageHandler(iApiRuntime, C2300171Etw.LLLJIL);
                }
                return null;
            case -61586946:
                if (apiName.equals("showMoreGamesModal")) {
                    return new ShowMoreGamesModalApiHandler(iApiRuntime, C2300171Etw.LJJIZ);
                }
                return null;
            case -28600637:
                if (apiName.equals("startGyroscope")) {
                    return new OperateGyroscopeApiHandler(iApiRuntime, C2300171Etw.LLJJJ);
                }
                return null;
            case -2804421:
                if (apiName.equals("innerGetStorage")) {
                    return new ApiInnerGetStorageHandler(iApiRuntime, C2300171Etw.LLLJ);
                }
                return null;
            case -1491591:
                if (apiName.equals("sendAdLog")) {
                    return new SendAdLogApiHandler(iApiRuntime, C2300171Etw.m1);
                }
                return null;
            case -1055902:
                if (apiName.equals("checkAppInstall")) {
                    return new ApiCheckAppInstallHandler(iApiRuntime, C2300171Etw.LLZLI);
                }
                return null;
            case 3417674:
                if (apiName.equals("open")) {
                    return new ApiOpenHandler(iApiRuntime, C2300171Etw.t0);
                }
                return null;
            case 3496342:
                if (apiName.equals("read")) {
                    return new ApiReadHandler(iApiRuntime, C2300171Etw.x0);
                }
                return null;
            case 3540564:
                if (apiName.equals("stat")) {
                    return new ApiStatHandler(iApiRuntime, C2300171Etw.c0);
                }
                return null;
            case 9019961:
                if (apiName.equals("sendLogV3")) {
                    return new SendLogV3ApiHandler(iApiRuntime, C2300171Etw.l1);
                }
                return null;
            case 38556058:
                if (apiName.equals("createInnerRequestTask")) {
                    return new CreateRequestTaskApiHandler(iApiRuntime, C2300171Etw.L0);
                }
                return null;
            case 40254432:
                if (apiName.equals("requestLynxPayment")) {
                    return new RequestLynxPaymentApiHandler(iApiRuntime, C2300171Etw.I0);
                }
                return null;
            case 46741753:
                if (apiName.equals("cloudDownloadFile")) {
                    return new CloudDownloadFileApiHandler(iApiRuntime, C2300171Etw.j1);
                }
                return null;
            case 58331922:
                if (apiName.equals("getHostLaunchQuerySync")) {
                    return new ApiGetHostLaunchQueryHandler(iApiRuntime, C2300171Etw.p);
                }
                return null;
            case 67666159:
                if (apiName.equals("reportMetrics")) {
                    return new ReportMetricsApiHandler(iApiRuntime, C2300171Etw.LLJZIJLIL);
                }
                return null;
            case 69620612:
                if (!apiName.equals("getMoreGamesInfo")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity3 = C2300171Etw.LJJJ;
                return new AbsGetMoreGamesInfoApiHandler(iApiRuntime, apiInfoEntity3) { // from class: X.0Iz2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity3);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity3, "apiInfoEntity");
                    }

                    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsGetMoreGamesInfoApiHandler
                    public final void handleApi(final AbsGetMoreGamesInfoApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getMoreGamesInfo: {appId=");
                        sb.append(paramParser.appId);
                        sb.append(", ticket=");
                        sb.append(paramParser.ticket);
                        sb.append('}');
                        AppBrandLogger.d("_MG_GET.Info", StringBuilderCache.release(sb));
                        final IAppInfo appInfo = getContext().getAppInfo();
                        MetaInfo metaInfo = appInfo.getMetaInfo();
                        if (metaInfo != null && metaInfo.isGameCenter) {
                            if (!TextUtils.equals(MiniAppSchemaParseHelper.INSTANCE.getBizLocation(appInfo.getSchemeInfo()), paramParser.appId)) {
                                callbackIncorrectOriginAppId();
                                return;
                            } else if (TextUtils.isEmpty(paramParser.ticket)) {
                                callbackReadDataFailed("incorrect ticket");
                                return;
                            } else {
                                BdpThreadUtil.runOnWorkIO(new Runnable() { // from class: X.0Iyz
                                    public CallbackRunnable _d_p;

                                    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0275: IF  (r13 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:103:? (LINE:524917), block:B:76:0x0275 */
                                    /* JADX WARN: Type inference failed for: r5v0, types: [X.0Iz6] */
                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException {
                                        FileLock fileLock;
                                        FileLock fileLockLock;
                                        BdpAppContext appContext = getContext();
                                        Application applicationContext = getContext().getApplicationContext();
                                        String appId = appInfo.getAppId();
                                        AbsGetMoreGamesInfoApiHandler.ParamParser paramParser2 = paramParser;
                                        String originId = paramParser2.appId;
                                        String ticket = paramParser2.ticket;
                                        final C488530Iz2 c488530Iz2 = this.a;
                                        ?? r5 = new Object() { // from class: X.0Iz6
                                            public final void LIZ(String str) {
                                                callbackReadDataFailed(str);
                                            }

                                            public final void LIZIZ(JSONObject response) {
                                                Intrinsics.checkNotNullParameter(response, "response");
                                                callbackOk(new SandboxJsonObject(response));
                                            }
                                        };
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("callGetMoreGamesInfo: ");
                                        sb2.append(originId);
                                        sb2.append(",『");
                                        sb2.append(ticket);
                                        sb2.append("』");
                                        AppBrandLogger.d("_MG_C.api", StringBuilderCache.release(sb2));
                                        StringBuilder sb3 = new StringBuilder();
                                        String strBuildDelimiter = MGUtil.buildDelimiter(applicationContext, appId);
                                        synchronized (MGBoxIPCFileUtil.class) {
                                            Intrinsics.checkNotNullParameter(appContext, "appContext");
                                            Intrinsics.checkNotNullParameter(originId, "originId");
                                            Intrinsics.checkNotNullParameter(ticket, "ticket");
                                            BdpLogger.d("_MG_MGBoxFileIPCUtil", "readData start");
                                            File fileLIZIZ = MGBoxIPCFileUtil.LIZIZ(appContext, originId, false);
                                            String str = null;
                                            try {
                                                if (fileLIZIZ == null) {
                                                    BdpLogger.d("_MG_MGBoxFileIPCUtil", "originFile is not exist");
                                                } else {
                                                    try {
                                                        fileLockLock = new RandomAccessFile(fileLIZIZ, "rw").getChannel().lock();
                                                        if (fileLockLock == null) {
                                                            BdpLogger.d("_MG_MGBoxFileIPCUtil", "file lock failed");
                                                        } else {
                                                            try {
                                                                byte[] bytes = IOUtils.readBytes(fileLIZIZ.getAbsolutePath());
                                                                if (bytes == null) {
                                                                    BdpLogger.e("_MG_MGBoxFileIPCUtil", "readData: no data content");
                                                                    sb3.append("target DATA CONTENT is empty");
                                                                    try {
                                                                        fileLockLock.release();
                                                                    } catch (IOException e) {
                                                                        CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.v2.io.mg", "read", "java/io/IOException", ProfileManager.VERSION);
                                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                                    }
                                                                } else {
                                                                    Charset UTF_8 = StandardCharsets.UTF_8;
                                                                    Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                                                                    String content = MGUtil.decrypt(new String(bytes, UTF_8), ticket, strBuildDelimiter);
                                                                    Intrinsics.checkNotNullExpressionValue(content, "content");
                                                                    if (content.length() == 0) {
                                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                                        sb4.append("readData: data content:");
                                                                        sb4.append(content);
                                                                        BdpLogger.e("_MG_MGBoxFileIPCUtil", StringBuilderCache.release(sb4));
                                                                        sb3.append("target DATA CONTENT is empty");
                                                                        try {
                                                                            fileLockLock.release();
                                                                        } catch (IOException e2) {
                                                                            CatcherTrace.reportThrowable(e2, "c.mi.me.m.gam.mor.v2.io.mg", "read", "java/io/IOException", ProfileManager.VERSION);
                                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                                                        }
                                                                    } else {
                                                                        MGBoxIPCFileUtil.LIZJ(appContext, new JSONObject(content));
                                                                        JSONObject jSONObject = new JSONObject(content);
                                                                        String strOptString = jSONObject.optString("originInfo", null);
                                                                        if (strOptString != null) {
                                                                            MGMetaInfoDataEntity mGMetaInfoDataEntityStr2AppMetaInfoData = MGUtil.str2AppMetaInfoData(strOptString);
                                                                            if (mGMetaInfoDataEntityStr2AppMetaInfoData != null) {
                                                                                str = mGMetaInfoDataEntityStr2AppMetaInfoData.a;
                                                                            }
                                                                            if (TextUtils.equals(str, originId)) {
                                                                                StringBuilder sb5 = StringBuilderCache.get();
                                                                                sb5.append("checkReadContent: succeed. ");
                                                                                sb5.append(jSONObject);
                                                                                BdpLogger.d("_MG_MGBoxFileIPCUtil", StringBuilderCache.release(sb5));
                                                                                try {
                                                                                    fileLockLock.release();
                                                                                } catch (IOException e3) {
                                                                                    CatcherTrace.reportThrowable(e3, "c.mi.me.m.gam.mor.v2.io.mg", "read", "java/io/IOException", ProfileManager.VERSION);
                                                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                                                                }
                                                                                JSONObject jSONObjectLIZ = new C477550IhK(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).LIZ();
                                                                                if (jSONObjectLIZ.has("originInfo")) {
                                                                                    MGMetaInfoDataEntity mGMetaInfoDataEntityStr2AppMetaInfoData2 = MGUtil.str2AppMetaInfoData(jSONObjectLIZ.optString("originInfo"));
                                                                                    C477550IhK c477550IhK = new C477550IhK();
                                                                                    if (mGMetaInfoDataEntityStr2AppMetaInfoData2 != null) {
                                                                                        ((ArrayMap) c477550IhK.LIZIZ).put("appId", mGMetaInfoDataEntityStr2AppMetaInfoData2.a);
                                                                                        ((ArrayMap) c477550IhK.LIZIZ).put("appName", mGMetaInfoDataEntityStr2AppMetaInfoData2.b);
                                                                                        ((ArrayMap) c477550IhK.LIZIZ).put("ttid", mGMetaInfoDataEntityStr2AppMetaInfoData2.i);
                                                                                        ((ArrayMap) c477550IhK.LIZIZ).put("location", mGMetaInfoDataEntityStr2AppMetaInfoData2.h);
                                                                                        c477550IhK.LIZIZ(mGMetaInfoDataEntityStr2AppMetaInfoData2.c, "icon");
                                                                                    }
                                                                                    try {
                                                                                        jSONObjectLIZ.put("originInfo", c477550IhK.LIZ());
                                                                                    } catch (JSONException e4) {
                                                                                        CatcherTrace.reportThrowable(e4, "c.mi.me.m.gam.mor.v2.mgb", "calgmorgami", "org/json/JSONException", ProfileManager.VERSION);
                                                                                        AppBrandLogger.e("_MG_C.api", "callGetMoreGamesInfo put origin failed", e4);
                                                                                    }
                                                                                }
                                                                                if (jSONObjectLIZ.has("targetInfoMap")) {
                                                                                    jSONObjectLIZ.remove("targetInfoMap");
                                                                                }
                                                                                r5.LIZIZ(jSONObjectLIZ);
                                                                                StringBuilder sb6 = StringBuilderCache.get();
                                                                                sb6.append("callGetMoreGamesInfo: resp ");
                                                                                sb6.append(jSONObjectLIZ);
                                                                                AppBrandLogger.d("_MG_C.api", StringBuilderCache.release(sb6));
                                                                                return;
                                                                            }
                                                                        }
                                                                        sb3.append("target DATA CONTENT incorrect");
                                                                        try {
                                                                            fileLockLock.release();
                                                                        } catch (IOException e5) {
                                                                            CatcherTrace.reportThrowable(e5, "c.mi.me.m.gam.mor.v2.io.mg", "read", "java/io/IOException", ProfileManager.VERSION);
                                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.v2.io.mg", "read", "java/lang/Exception", ProfileManager.VERSION);
                                                                BdpLogger.e("_MG_MGBoxFileIPCUtil", "writeData: io exception", e);
                                                                if (fileLockLock != null) {
                                                                    try {
                                                                        fileLockLock.release();
                                                                    } catch (IOException e7) {
                                                                        CatcherTrace.reportThrowable(e7, "c.mi.me.m.gam.mor.v2.io.mg", "read", "java/io/IOException", ProfileManager.VERSION);
                                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                                                                    }
                                                                }
                                                                r5.LIZ(sb3.toString());
                                                            }
                                                        }
                                                    } catch (Exception e8) {
                                                        e = e8;
                                                        fileLockLock = null;
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                                r5.LIZ(sb3.toString());
                                            } catch (Throwable th2) {
                                                if (fileLock != null) {
                                                    try {
                                                        fileLock.release();
                                                    } catch (IOException e9) {
                                                        CatcherTrace.reportThrowable(e9, "c.mi.me.m.gam.mor.v2.io.mg", "read", "java/io/IOException", ProfileManager.VERSION);
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e9);
                                                        throw th2;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                });
                                return;
                            }
                        }
                        callbackCurrentNotGameCenter();
                    }
                };
            case 84278199:
                if (apiName.equals("reportAppLog")) {
                    return new ReportAppLogApiHandler(iApiRuntime, C2300171Etw.LLLIIIL);
                }
                return null;
            case 94388255:
                if (apiName.equals("openLocation")) {
                    return new OpenLocationHandler(iApiRuntime, C2300171Etw.LJIILIIL);
                }
                return null;
            case 94756344:
                if (apiName.equals("close")) {
                    return new ApiCloseHandler(iApiRuntime, C2300171Etw.r0);
                }
                return null;
            case 97739706:
                if (apiName.equals("fstat")) {
                    return new ApiFstatHandler(iApiRuntime, C2300171Etw.B0);
                }
                return null;
            case 103149417:
                if (apiName.equals("login")) {
                    return new LoginApiHandler(iApiRuntime, C2300171Etw.LLII);
                }
                return null;
            case 103950895:
                if (apiName.equals("mkdir")) {
                    return new ApiMkDirHandler(iApiRuntime, C2300171Etw.S);
                }
                return null;
            case 108032109:
                if (!apiName.equals("customLoadingHide")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity4 = C2300171Etw.LJJLI;
                return new AbstractC495010JMq(iApiRuntime, apiInfoEntity4) { // from class: X.0JMp
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ((UnityPluginLoadingService) this.LIZ.getService(UnityPluginLoadingService.class)).hideLoading();
                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity4);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity4, "apiInfoEntity");
                    }
                };
            case 108359208:
                if (!apiName.equals("customLoadingShow")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity5 = C2300171Etw.LJJJZ;
                return new C0JHP(iApiRuntime, apiInfoEntity5) { // from class: X.0JHO
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Object objCreateFailure;
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        SandboxJsonObject jsonParams = apiInvokeInfo2.getJsonParams();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loading config:");
                        sb.append(jsonParams);
                        BdpLogger.i("CustomLoadingShowApiHandler", StringBuilderCache.release(sb));
                        try {
                            C345870DaQ c345870DaQ = C345870DaQ.LIZIZ;
                            objCreateFailure = (CustomLoadingConfig) C345870DaQ.LIZIZ.LIZ.fromJson(jsonParams.toString(), CustomLoadingConfig.class);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.mi.me.m.mix1.loa5.ha.CustomLoadingShowApiHandler", "hapi", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                            objCreateFailure = null;
                        }
                        CustomLoadingConfig customLoadingConfig = (CustomLoadingConfig) objCreateFailure;
                        if (customLoadingConfig == null) {
                            ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "config is required", 20000).build();
                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildLoadingConfigInvalid()");
                            return apiCallbackDataBuild;
                        }
                        ((MiniGameViewService) this.LIZ.getService(MiniGameViewService.class)).getMiniGameActivityProxy().removeLoadingLayout();
                        ((UnityPluginLoadingService) this.LIZ.getService(UnityPluginLoadingService.class)).showLoading(customLoadingConfig);
                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity5);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity5, "apiInfoEntity");
                    }
                };
            case 108628082:
                if (apiName.equals("rmdir")) {
                    return new ApiRmDirHandler(iApiRuntime, C2300171Etw.f4855Y);
                }
                return null;
            case 111449576:
                if (apiName.equals("unzip")) {
                    return new ApiUnZipHandler(iApiRuntime, C2300171Etw.k0);
                }
                return null;
            case 113399775:
                if (apiName.equals("write")) {
                    return new ApiWriteHandler(iApiRuntime, C2300171Etw.v0);
                }
                return null;
            case 123253395:
                if (apiName.equals("ucPayComplete")) {
                    return new UcPayCompleteApiHandler(iApiRuntime, C2300171Etw.LJJJLIIL);
                }
                return null;
            case 127274383:
                if (apiName.equals("getCloudStorageByRelation")) {
                    return new ApiGetCloudStorageByRelationHandler(iApiRuntime, C2300171Etw.LLIIL);
                }
                return null;
            case 145875379:
                if (apiName.equals("createPreloadVideoTask")) {
                    return new CreatePreloadVideoTaskApiHandler(iApiRuntime, C2300171Etw.LLLZI);
                }
                return null;
            case 167325728:
                if (apiName.equals("navigateToScene")) {
                    return new OperateSceneApiHandler(iApiRuntime, C2300171Etw.LLJ);
                }
                return null;
            case 180138151:
                if (apiName.equals("getHostInfoSync")) {
                    return new GetHostInfoSyncApiHandler(iApiRuntime, C2300171Etw.LJIILLIIL);
                }
                return null;
            case 185176220:
                if (apiName.equals("clipVideoForRecorder")) {
                    return new ApiOperateScreenRecorderHandler(iApiRuntime, C2300171Etw.LJJIJIIJIL);
                }
                return null;
            case 192780627:
                if (apiName.equals("getScreenBrightness")) {
                    return new GetScreenBrightnessApiHandler(iApiRuntime, C2300171Etw.LJJLIL);
                }
                return null;
            case 238253184:
                if (apiName.equals("getGeneralInfo")) {
                    return new GetGeneralInfoApiHandler(iApiRuntime, C2300171Etw.j);
                }
                return null;
            case 244868847:
                if (apiName.equals("createAudioInstance")) {
                    return new CreateAudioInstanceApiHandler(iApiRuntime, C2300171Etw.LLLLLZL);
                }
                return null;
            case 249761080:
                if (apiName.equals("checkFollowState")) {
                    return new ApiCheckFollowStateHandler(iApiRuntime, C2300171Etw.LLIIJI);
                }
                return null;
            case 251270750:
                if (apiName.equals("startPayFacialRecognitionVerify")) {
                    return new StartPayFacialRecognitionVerifyApiHandler(iApiRuntime, C2300171Etw.LLLLLJLJLL);
                }
                return null;
            case 285565044:
                if (apiName.equals("getAppInfoSync")) {
                    return new GetAppInfoSyncApiHandler(iApiRuntime, C2300171Etw.h);
                }
                return null;
            case 303279837:
                if (apiName.equals("operateDxppTask")) {
                    return new OperateDxppTaskApiHandler(iApiRuntime, C2300171Etw.f);
                }
                return null;
            case 304800088:
                if (apiName.equals("setDeviceOrientation")) {
                    return new SetDeviceOrientationApiHandler(iApiRuntime, C2300171Etw.LJJLJLI);
                }
                return null;
            case 332589195:
                if (apiName.equals("openSchema")) {
                    return new OpenSchemaApiHandler(iApiRuntime, C2300171Etw.LJIJJ);
                }
                return null;
            case 343518847:
                if (apiName.equals("operateInnerDownloadTask")) {
                    return new OperateDownloadTaskApiHandler(iApiRuntime, C2300171Etw.Q0);
                }
                return null;
            case 344806259:
                if (apiName.equals("getSystemInfo")) {
                    return new GetSystemInfoTwinApiHandler(iApiRuntime, C2300171Etw.LJIJ);
                }
                return null;
            case 347617535:
                if (apiName.equals("base64ToTempFilePath")) {
                    return new Base64ToTempFilePathTwinApiHandler(iApiRuntime, C2300171Etw.LLLLLLZZ);
                }
                return null;
            case 356637605:
                if (apiName.equals("checkGroupInfo")) {
                    return new AwemeCheckGroupInfoApiHandler(iApiRuntime, C2300171Etw.LLLLLIL);
                }
                return null;
            case 364199515:
                if (apiName.equals("createDownloadGameTask")) {
                    return new CreateDownloadGameAppTaskApiHandler(iApiRuntime, C2300171Etw.Y0);
                }
                return null;
            case 369860521:
                if (apiName.equals("removeFromFavorites")) {
                    return new RemoveFromFavoritesApiHandler(iApiRuntime, C2300171Etw.LLILLL);
                }
                return null;
            case 389068739:
                if (apiName.equals("checkFollowAwemeState")) {
                    return new CheckFollowAwemeStateApiHandler(iApiRuntime, C2300171Etw.LLLLII);
                }
                return null;
            case 413795712:
                if (apiName.equals("createInnerUploadTask")) {
                    return new CreateUploadTaskApiHandler(iApiRuntime, C2300171Etw.T0);
                }
                return null;
            case 419722080:
                if (apiName.equals("getBatteryInfoSync")) {
                    return new GetBatteryInfoTwinApiHandler(iApiRuntime, C2300171Etw.LJJZZI);
                }
                return null;
            case 428750030:
                if (apiName.equals("setEnableDebug")) {
                    return new SetEnableDebugApiHandler(iApiRuntime, C2300171Etw.LJJIJIL);
                }
                return null;
            case 455154069:
                if (apiName.equals("reportTimeline")) {
                    return new ReportTimelineApiHandler(iApiRuntime, C2300171Etw.LLLFFI);
                }
                return null;
            case 465084304:
                if (apiName.equals("operateInteractiveButton")) {
                    return new OperateInteractiveButtonApiHandler(iApiRuntime, C2300171Etw.LJJJJIZL);
                }
                return null;
            case 470626362:
                if (apiName.equals("base64ToTempFilePathSync")) {
                    return new Base64ToTempFilePathTwinApiHandler(iApiRuntime, C2300171Etw.LLLLLZ);
                }
                return null;
            case 501246579:
                if (apiName.equals("setUserCloudStorage")) {
                    return new ApiSetUserCloudStorageHandler(iApiRuntime, C2300171Etw.LLIILZL);
                }
                return null;
            case 512616247:
                if (apiName.equals("reportPoints")) {
                    return new ReportPointsProgramApiHandler(iApiRuntime, C2300171Etw.LLLFF);
                }
                return null;
            case 535714639:
                if (apiName.equals("prefetchImages")) {
                    return new PrefetchImagesApiHandler(iApiRuntime, C2300171Etw.LLLLLLLLLL);
                }
                return null;
            case 539375333:
                if (apiName.equals("setMenuButtonVisibility")) {
                    return new SetMenuButtonVisibilityApiHandler(iApiRuntime, C2300171Etw.K);
                }
                return null;
            case 541681965:
                if (apiName.equals("createLoadSubPackageTask")) {
                    return new CreateLoadSubPkgTaskHandler(iApiRuntime, C2300171Etw.LJJLIIIJ);
                }
                return null;
            case 550098086:
                if (apiName.equals("addPhoneRepeatCalendar")) {
                    return new ApiAddCalendarHandler(iApiRuntime, C2300171Etw.LLIZ);
                }
                return null;
            case 571189794:
                if (apiName.equals("operateInnerRequestTask")) {
                    return new OperateRequestTaskApiHandler(iApiRuntime, C2300171Etw.M0);
                }
                return null;
            case 596706029:
                if (apiName.equals("getAnonymousIdSync")) {
                    return new GetAnonymousIdSyncApiHandler(iApiRuntime, C2300171Etw.LLIIIJ);
                }
                return null;
            case 597562744:
                if (apiName.equals("ucPayFail")) {
                    return new UcPayFailApiHandler(iApiRuntime, C2300171Etw.LJJJJZI);
                }
                return null;
            case 625601848:
                if (apiName.equals("callUNMethod")) {
                    return new CallUNMethodApiHandler(iApiRuntime, C2300171Etw.LJJJLL);
                }
                return null;
            case 638061061:
                if (apiName.equals("addHostEventListener")) {
                    return new AddHostEventListenerApiHandler(iApiRuntime, C2300171Etw.LLZILL);
                }
                return null;
            case 673865142:
                if (apiName.equals("getGoldCoinConfirmResult")) {
                    return new GetGoldCoinConfirmResultApiHandler(iApiRuntime, C2300171Etw.LLJILJIL);
                }
                return null;
            case 675154088:
                if (!apiName.equals("customLoadingFailed")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity6 = C2300171Etw.LJJLIIIIJ;
                return new C0JHT(iApiRuntime, apiInfoEntity6) { // from class: X.0JHS
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        String str = "";
                        String string = apiInvokeInfo2.getJsonParams().getString(BgAudioManagerClient.API_CALLBACK_ERRMSG, "");
                        if (string != null) {
                            str = string;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loading errorMsg:");
                        sb.append(str);
                        BdpLogger.i("CustomLoadingUpdateApiHandler", StringBuilderCache.release(sb));
                        if (!TextUtils.isEmpty(str)) {
                            ((UnityPluginLoadingService) this.LIZ.getService(UnityPluginLoadingService.class)).onLoadFailed(str);
                        }
                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity6);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity6, "apiInfoEntity");
                    }
                };
            case 675854625:
                if (apiName.equals("truncateSync")) {
                    return new ApiTruncateHandler(iApiRuntime, C2300171Etw.q0);
                }
                return null;
            case 678509115:
                if (apiName.equals("operatePreloadVideoTask")) {
                    return new OperatePreloadVideoTaskApiHandler(iApiRuntime, C2300171Etw.LLLZIIL);
                }
                return null;
            case 695408380:
                if (apiName.equals("getRenderEnvSync")) {
                    return new GetRenderEnvSyncApiHandler(iApiRuntime, C2300171Etw.i);
                }
                return null;
            case 717095000:
                if (apiName.equals("operateVideoContext")) {
                    return new C1793900wfp(iApiRuntime, C2300171Etw.LIZJ);
                }
                return null;
            case 725240844:
                if (apiName.equals("requestSubscribeMessage")) {
                    return new SubscribeMessageApiHandler(iApiRuntime, C2300171Etw.LJZI);
                }
                return null;
            case 737050313:
                if (apiName.equals("getWifiList")) {
                    return new GetWifiListApiHandler(iApiRuntime, C2300171Etw.LLJJL);
                }
                return null;
            case 756805781:
                if (apiName.equals("saveVideoToPhotosAlbum")) {
                    return new SaveVideoToAlbumApiHandler(iApiRuntime, C2300171Etw.LLLZ);
                }
                return null;
            case 772222029:
                if (apiName.equals("vibrateShort")) {
                    return new VibrateApiHandler(iApiRuntime, C2300171Etw.LJLILLLLZI);
                }
                return null;
            case 775088389:
                if (apiName.equals("createInnerGatewayRequest")) {
                    return new CreateInnerGatewayRequestApiHandler(iApiRuntime, C2300171Etw.k1);
                }
                return null;
            case 778171891:
                if (apiName.equals("sentryReport")) {
                    return new SentryReportApiHandler(iApiRuntime, C2300171Etw.LLJZ);
                }
                return null;
            case 813518983:
                if (apiName.equals("ftruncateSync")) {
                    return new ApiFtruncateHandler(iApiRuntime, C2300171Etw.E0);
                }
                return null;
            case 816037456:
                if (apiName.equals("startCompass")) {
                    return new CompassApiHandler(iApiRuntime, C2300171Etw.LLJJIJIIJIL);
                }
                return null;
            case 843366917:
                if (apiName.equals("hideToast")) {
                    return new HideToastApiHandler(iApiRuntime, C2300171Etw.LJIIIZ);
                }
                return null;
            case 859029025:
                if (apiName.equals("sendGlobalEventToLynx")) {
                    return new SendGlobalEventToLynxApiHandler(iApiRuntime, C2300171Etw.LJJ);
                }
                return null;
            case 890561234:
                if (apiName.equals("resizeGameScreen")) {
                    return new ResizeGameScreenApiHandler(iApiRuntime, C2300171Etw.LLLLIILLL);
                }
                return null;
            case 896469385:
                if (apiName.equals("operateCloudSocketTask")) {
                    return new OperateCloudSocketTaskApiHandler(iApiRuntime, C2300171Etw.h1);
                }
                return null;
            case 960671466:
                if (apiName.equals("removeHTMLWebView")) {
                    return new RemoveWebViewApiHandler(iApiRuntime, C2300171Etw.LJI);
                }
                return null;
            case 1011742215:
                if (apiName.equals("createInnerDownloadTask")) {
                    return new CreateDownloadTaskApiHandler(iApiRuntime, C2300171Etw.P0);
                }
                return null;
            case 1019623583:
                if (apiName.equals("getSystemVolume")) {
                    return new GetSystemVolumeApiHandler(iApiRuntime, C2300171Etw.LJJZ);
                }
                return null;
            case 1021781457:
                if (apiName.equals("operateDownloadTask")) {
                    return new OperateDownloadTaskApiHandler(iApiRuntime, C2300171Etw.O0);
                }
                return null;
            case 1065964361:
                if (apiName.equals("hideKeyboard")) {
                    return new HideKeyboardApiHandler(iApiRuntime, C2300171Etw.N);
                }
                return null;
            case 1076965653:
                if (apiName.equals("navigateBackMiniProgram")) {
                    return new NavigateBackMiniProgramApiHandler(iApiRuntime, C2300171Etw.LJLLL);
                }
                return null;
            case 1077412399:
                if (apiName.equals("exitMiniProgram")) {
                    return new ApiExitMiniProgramHandler(iApiRuntime, C2300171Etw.LJLLILLLL);
                }
                return null;
            case 1080408887:
                if (apiName.equals("readdir")) {
                    return new ApiReadDirHandler(iApiRuntime, C2300171Etw.U);
                }
                return null;
            case 1089391545:
                if (apiName.equals("setStorage")) {
                    return new ApiSetStorageHandler(iApiRuntime, C2300171Etw.w);
                }
                return null;
            case 1096215975:
                if (apiName.equals("reportGameTimeline")) {
                    return new ReportGameTimelineApiHandler(iApiRuntime, C2300171Etw.LLL);
                }
                return null;
            case 1104707566:
                if (apiName.equals("operateScreenRecorder")) {
                    return new ApiOperateScreenRecorderHandler(iApiRuntime, C2300171Etw.LJJIIZI);
                }
                return null;
            case 1114324682:
                if (apiName.equals("getUserDirRealPathSync")) {
                    return new GetUserDirRealPathHandler(iApiRuntime, C2300171Etw.LLLIIII);
                }
                return null;
            case 1116694285:
                if (apiName.equals("getVolumeControlStream")) {
                    return new GetVolumeControlStreamApiHandler(iApiRuntime, C2300171Etw.LJJIL);
                }
                return null;
            case 1118285108:
                if (!apiName.equals("customLoadingUpdate")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity7 = C2300171Etw.LJJL;
                return new C0JHU(iApiRuntime, apiInfoEntity7) { // from class: X.0JHR
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        SandboxJsonObject jsonParams = apiInvokeInfo2.getJsonParams();
                        String string = jsonParams.getString("hintText", "");
                        Number number = jsonParams.getNumber("progress", 0);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loading update config:");
                        sb.append(jsonParams);
                        BdpLogger.i("CustomLoadingUpdateApiHandler", StringBuilderCache.release(sb));
                        ((UnityPluginLoadingService) this.LIZ.getService(UnityPluginLoadingService.class)).updateLoading(number.intValue(), string);
                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity7);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity7, "apiInfoEntity");
                    }
                };
            case 1129109141:
                if (apiName.equals("systemLog")) {
                    return new SystemLogApiHandler(iApiRuntime, C2300171Etw.LLJLL);
                }
                return null;
            case 1133307672:
                if (apiName.equals("createInteractiveButton")) {
                    return new CreateInteractiveButtonApiHandler(iApiRuntime, C2300171Etw.LJJJJI);
                }
                return null;
            case 1140159543:
                if (apiName.equals("_serviceGetPhoneNumber")) {
                    return new GetPhoneNumberApiHandler(iApiRuntime, C2300171Etw.LLFZ);
                }
                return null;
            case 1157692722:
                if (apiName.equals("showMorePanel")) {
                    return new ShowMorePanelApiHandler(iApiRuntime, C2300171Etw.L);
                }
                return null;
            case 1174497238:
                if (apiName.equals("removeFromRecentAppList")) {
                    return new RemoveRecentAppsApiHandler(iApiRuntime, C2300171Etw.LLZZ);
                }
                return null;
            case 1204228051:
                if (apiName.equals("readCompressedFile")) {
                    return new ApiReadCompressedFileHandler(iApiRuntime, C2300171Etw.z0);
                }
                return null;
            case 1212877025:
                if (apiName.equals("getStorageFilePathSync")) {
                    return new GetStorageFilePathApiHandler(iApiRuntime, C2300171Etw.B);
                }
                return null;
            case 1216153450:
                if (apiName.equals("onGetWifiList")) {
                    return new ListenWifiListStateApiHandler(iApiRuntime, C2300171Etw.LLJJLIIIJLLLLLLLZ);
                }
                return null;
            case 1240524369:
                if (apiName.equals("getAudioState")) {
                    return new GetAudioStateApiHandler(iApiRuntime, C2300171Etw.LLLLZLL);
                }
                return null;
            case 1242666576:
                if (apiName.equals("disableUserScreenRecord")) {
                    return new OperateUserScreenRecordAbilityApiHandler(iApiRuntime, C2300171Etw.LLLLLLIL);
                }
                return null;
            case 1257381406:
                if (apiName.equals("showVConsole")) {
                    return new ShowVConsoleHandler(iApiRuntime, C2300171Etw.LLLII);
                }
                return null;
            case 1257785303:
                if (apiName.equals("getHostLaunchQuery")) {
                    return new ApiGetHostLaunchQueryHandler(iApiRuntime, C2300171Etw.o);
                }
                return null;
            case 1264114385:
                if (apiName.equals("showLiveGuidePanel")) {
                    return new ShowLiveGuidePanelApiHandler(iApiRuntime, C2300171Etw.LJJJIL);
                }
                return null;
            case 1317686031:
                if (apiName.equals("statSync")) {
                    return new ApiStatHandler(iApiRuntime, C2300171Etw.d0);
                }
                return null;
            case 1321118366:
                if (apiName.equals("makePhoneCall")) {
                    return new MakePhoneApiHandler(iApiRuntime, C2300171Etw.LJIIL);
                }
                return null;
            case 1326979419:
                if (apiName.equals("operateFeedbackLog")) {
                    return new OperateFeedbackLogApiHandler(iApiRuntime, C2300171Etw.LLLIIL);
                }
                return null;
            case 1334263271:
                if (apiName.equals("operateFollowButton")) {
                    return new ApiOperateFollowButtonHandler(iApiRuntime, C2300171Etw.LLIIIZ);
                }
                return null;
            case 1342041536:
                if (apiName.equals("getFileInfo")) {
                    return new ApiGetFileInfoHandler(iApiRuntime, C2300171Etw.LLLILZ);
                }
                return null;
            case 1346523697:
                if (apiName.equals("createGroupInfo")) {
                    return new AwemeCreateGroupInfoApiHandler(iApiRuntime, C2300171Etw.LLLLL);
                }
                return null;
            case 1357370868:
                if (apiName.equals("setStorageSync")) {
                    return new ApiSetStorageHandler(iApiRuntime, C2300171Etw.x);
                }
                return null;
            case 1364265769:
                if (apiName.equals("clearStorageSync")) {
                    return new ApiClearStorageHandler(iApiRuntime, C2300171Etw.z);
                }
                return null;
            case 1373910992:
                if (apiName.equals("updateKeyboard")) {
                    return new UpdateKeyboardApiHandler(iApiRuntime, C2300171Etw.LJJJJJL);
                }
                return null;
            case 1382741463:
                if (apiName.equals("handlePageEventListener")) {
                    return new HandlePageEventListenerApiHandler(iApiRuntime, C2300171Etw.LJIL);
                }
                return null;
            case 1382743845:
                if (apiName.equals("getBatteryInfo")) {
                    return new GetBatteryInfoTwinApiHandler(iApiRuntime, C2300171Etw.LJJZZIII);
                }
                return null;
            case 1387646559:
                if (apiName.equals("protocolPathToAbsPath")) {
                    return new ApiProtocolPathToAbsPathHandler(iApiRuntime, C2300171Etw.m0);
                }
                return null;
            case 1392254680:
                if (apiName.equals("reportTimelinePoints")) {
                    return new ReportTimeLinePointsApiHandler(iApiRuntime, C2300171Etw.LLJLLIL);
                }
                return null;
            case 1396826517:
                if (apiName.equals("insertHTMLWebView")) {
                    return new InsertWebViewApiHandler(iApiRuntime, C2300171Etw.LJ);
                }
                return null;
            case 1419345712:
                if (apiName.equals("getImRankData")) {
                    return new GetRankDataProgramApiHandler(iApiRuntime, C2300171Etw.LLLZLZ);
                }
                return null;
            case 1419591716:
                if (apiName.equals("getImRankList")) {
                    return new GetRankListProgramApiHandler(iApiRuntime, C2300171Etw.LLLZZ);
                }
                return null;
            case 1431909580:
                if (apiName.equals("copyFileSync")) {
                    return new ApiCopyFileHandler(iApiRuntime, C2300171Etw.R);
                }
                return null;
            case 1475610601:
                if (apiName.equals("authorize")) {
                    return new AuthorizeApiHandler(iApiRuntime, C2300171Etw.LLF);
                }
                return null;
            case 1490611021:
                if (apiName.equals("reportJsRuntimeError")) {
                    return new ReportJsRuntimeErrorApiHandler(iApiRuntime, C2300171Etw.LLJLLL);
                }
                return null;
            case 1495070426:
                if (apiName.equals("getMenuButtonBoundingClientRect")) {
                    return new GetMenuButtonBoundingClientRectApiHandler(iApiRuntime, C2300171Etw.M);
                }
                return null;
            case 1499009170:
                if (apiName.equals("removeStorageSync")) {
                    return new ApiRemoveStorageHandler(iApiRuntime, C2300171Etw.v);
                }
                return null;
            case 1548701269:
                if (apiName.equals("createDxppTask")) {
                    return new CreateDxppTaskApiHandler(iApiRuntime, C2300171Etw.e);
                }
                return null;
            case 1559173782:
                if (apiName.equals("addAudioTrack")) {
                    return new AddAudioTrackApiHandler(iApiRuntime, C2300171Etw.LJJIJL);
                }
                return null;
            case 1576904990:
                if (apiName.equals("setClipboardData")) {
                    return new SetClipboardDataApiHandler(iApiRuntime, C2300171Etw.LLJJJJ);
                }
                return null;
            case 1580328380:
                if (apiName.equals("getDxppTaskStatusSync")) {
                    return new GetDxppTaskStatusApiHandler(iApiRuntime, C2300171Etw.g);
                }
                return null;
            case 1582448962:
                if (apiName.equals("createUploadTask")) {
                    return new CreateUploadTaskApiHandler(iApiRuntime, C2300171Etw.R0);
                }
                return null;
            case 1620845941:
                if (apiName.equals("createHeliumCameraEnvSync")) {
                    return new CreateHeliumCameraEnvSyncApiHandler(iApiRuntime, C2300171Etw.c1);
                }
                return null;
            case 1640924533:
                if (apiName.equals("fstatSync")) {
                    return new ApiFstatHandler(iApiRuntime, C2300171Etw.C0);
                }
                return null;
            case 1652140151:
                if (apiName.equals("requestPayment")) {
                    return new RequestPaymentApiHandler(iApiRuntime, C2300171Etw.F0);
                }
                return null;
            case 1672690324:
                if (apiName.equals("getCjPayInfoSync")) {
                    return new GetCjPayInfoSyncHandler(iApiRuntime, C2300171Etw.LJJI);
                }
                return null;
            case 1677788020:
                if (!apiName.equals("getInnerTokenSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity8 = C2300171Etw.LLZZLLIL;
                return new AbsGetInnerTokenSyncApiHandler(iApiRuntime, apiInfoEntity8) { // from class: X.1BwT
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        String innerTokenWithParam = ((IUnityMixService) getContext().getService(IUnityMixService.class)).getInnerTokenWithParam();
                        if (innerTokenWithParam.length() == 0) {
                            ApiCallbackData apiCallbackDataBuildTokenError = buildTokenError();
                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildTokenError, "buildTokenError()");
                            return apiCallbackDataBuildTokenError;
                        }
                        AbsGetInnerTokenSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetInnerTokenSyncApiHandler.CallbackParamBuilder.create();
                        callbackParamBuilderCreate.token(innerTokenWithParam);
                        return buildOkResult(callbackParamBuilderCreate.build());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity8);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity8, "apiInfoEntity");
                    }
                };
            case 1701166019:
                if (apiName.equals("callContainer")) {
                    return new CallContainerApiHandler(iApiRuntime, C2300171Etw.f1);
                }
                return null;
            case 1713034038:
                if (apiName.equals("writeFileSync")) {
                    return new ApiWriteFileHandler(iApiRuntime, C2300171Etw.j0);
                }
                return null;
            case 1714085202:
                if (apiName.equals("getNetworkType")) {
                    return new GetNetworkTypeApiHandler(iApiRuntime, C2300171Etw.LJLJI);
                }
                return null;
            case 1717934873:
                if (apiName.equals("compressImage")) {
                    return new CompressImageApiHandler(iApiRuntime, C2300171Etw.LLLLLLLZIL);
                }
                return null;
            case 1718697190:
                if (apiName.equals("updateGiftEntryStatusSync")) {
                    return new UpdateGiftEntryStatusApiHandler(iApiRuntime, C2300171Etw.LLJJ);
                }
                return null;
            case 1768970881:
                if (apiName.equals("showRevisitGuide")) {
                    return new ShowRevisitGuideApiHandler(iApiRuntime, C2300171Etw.LLJIJIL);
                }
                return null;
            case 1789114534:
                if (apiName.equals("openSetting")) {
                    return new OpenSettingApiHandler(iApiRuntime, C2300171Etw.LLILII);
                }
                return null;
            case 1811093547:
                if (apiName.equals("operateUDPSocketSync")) {
                    return new OperateUdpSocketSyncApiHandler(iApiRuntime, C2300171Etw.a1);
                }
                return null;
            case 1811096719:
                if (apiName.equals("getUserInfo")) {
                    return new GetUserInfoApiHandler(iApiRuntime, C2300171Etw.LLIIIILZ);
                }
                return null;
            case 1848375988:
                if (apiName.equals("openUserProfile")) {
                    return new OpenUserProfileApiHandler(iApiRuntime, C2300171Etw.LJLLLL);
                }
                return null;
            case 1852984678:
                if (apiName.equals("truncate")) {
                    return new ApiTruncateHandler(iApiRuntime, C2300171Etw.p0);
                }
                return null;
            case 1856697138:
                if (apiName.equals("setUserGroup")) {
                    return new ApiSetUserGroupHandler(iApiRuntime, C2300171Etw.LJJIIJ);
                }
                return null;
            case 1856784820:
                if (apiName.equals("createSocketTask")) {
                    return new CreateSocketTaskApiHandler(iApiRuntime, C2300171Etw.V0);
                }
                return null;
            case 1862428397:
                if (apiName.equals("openInnerSchema")) {
                    return new OpenSchemaApiHandler(iApiRuntime, C2300171Etw.LJIJJLI);
                }
                return null;
            case 1890234800:
                if (apiName.equals("innerJoinUnionGroup")) {
                    return new InnerJoinUnionGroupApiHandler(iApiRuntime, C2300171Etw.LLLLLJIL);
                }
                return null;
            case 1904259487:
                if (apiName.equals("getRoomInfo")) {
                    return new GetRoomInfoApiHandler(iApiRuntime, C2300171Etw.d1);
                }
                return null;
            case 1907068440:
                if (apiName.equals("createRequestTask")) {
                    return new CreateRequestTaskApiHandler(iApiRuntime, C2300171Etw.J0);
                }
                return null;
            case 1924332654:
                if (apiName.equals("checkSession")) {
                    return new CheckSessionApiHandler(iApiRuntime, C2300171Etw.LLIIII);
                }
                return null;
            case 1930376107:
                if (apiName.equals("setSystemVolume")) {
                    return new SetSystemVolumeApiHandler(iApiRuntime, C2300171Etw.LJJLL);
                }
                return null;
            case 1934000815:
                if (apiName.equals("innerSetStorage")) {
                    return new ApiInnerSetStorageHandler(iApiRuntime, C2300171Etw.LLLJL);
                }
                return null;
            case 1941421055:
                if (apiName.equals("getGpuInfoSync")) {
                    return new GetGpuInfoSyncApiHandler(iApiRuntime, C2300171Etw.LJLIIIL);
                }
                return null;
            case 1952528449:
                if (apiName.equals("shareMessageToFriend")) {
                    return new SendMessageToFriendApiHandler(iApiRuntime, C2300171Etw.LJLL);
                }
                return null;
            case 1957417899:
                if (apiName.equals("addPhoneCalendar")) {
                    return new ApiAddCalendarHandler(iApiRuntime, C2300171Etw.LLILZLL);
                }
                return null;
            case 1959488813:
                if (apiName.equals("startDeviceMotionListening")) {
                    return new DeviceOrientationStartListenApiHandler(iApiRuntime, C2300171Etw.LJJLIIIJL);
                }
                return null;
            case 1966945002:
                if (apiName.equals("getThermalInfoSync")) {
                    return new GetThermalInfoSyncApiHandler(iApiRuntime, C2300171Etw.LJLIIL);
                }
                return null;
            case 1985626968:
                if (apiName.equals("isInUserFavoritesSync")) {
                    return new IsInUserFavoritesSyncApiHandler(iApiRuntime, C2300171Etw.LLILIL);
                }
                return null;
            case 2014655581:
                if (apiName.equals("setAudioState")) {
                    return new SetAudioStateApiHandler(iApiRuntime, C2300171Etw.LLLLZIL);
                }
                return null;
            case 2022212160:
                if (apiName.equals("getCpuInfo")) {
                    return new GetCpuInfoApiHandler(iApiRuntime, C2300171Etw.LJLI);
                }
                return null;
            case 2042289485:
                if (apiName.equals("openCustomerService")) {
                    return new OpenCustomerServiceApiHandler(iApiRuntime, C2300171Etw.LJLZ);
                }
                return null;
            case 2044974439:
                if (apiName.equals("getUserCloudStorage")) {
                    return new ApiGetUserCloudStorageHandler(iApiRuntime, C2300171Etw.LLIILII);
                }
                return null;
            case 2051718124:
                if (apiName.equals("adTrackUrls")) {
                    return new AdTrackUrlsApiHandler(iApiRuntime, C2300171Etw.n1);
                }
                return null;
            case 2071405409:
                if (apiName.equals("showShareMenu")) {
                    return new SetShareMenuVisibleApiHandler(iApiRuntime, C2300171Etw.LJLJJLL);
                }
                return null;
            case 2072157550:
                if (apiName.equals("checkShortcut")) {
                    return new ApiCheckShortcutHandler(iApiRuntime, C2300171Etw.LLFF);
                }
                return null;
            case 2091319685:
                if (apiName.equals("updateHTMLWebView")) {
                    return new UpdateWebViewApiHandler(iApiRuntime, C2300171Etw.LJFF);
                }
                return null;
            case 2112368109:
                if (apiName.equals("readFileSync")) {
                    return new ApiReadFileHandler(iApiRuntime, C2300171Etw.h0);
                }
                return null;
            case 2116294163:
                if (apiName.equals("operateBannerAd")) {
                    return new OperateBannerAdApiHandler(iApiRuntime, C2300171Etw.E);
                }
                return null;
            case 2141906060:
                if (apiName.equals("getAudioStateSync")) {
                    return new GetAudioStateApiHandler(iApiRuntime, C2300171Etw.LLLLZLLIL);
                }
                return null;
            case 2144689523:
                if (apiName.equals("dealUserRelation")) {
                    return new DealUserRelationApiHandler(iApiRuntime, C2300171Etw.LJLLLLLL);
                }
                return null;
            default:
                return null;
        }
    }

    public static void LIZ() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InsertVideoPlayerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateVideoPlayerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1793900wfp.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveVideoPlayerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InsertWebViewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateWebViewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveWebViewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(NavigateToMiniProgramApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowToastApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(HideToastApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowModalApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowActionSheetApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MakePhoneApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenLocationHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenFeedbackApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ChooseAddressHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetHostInfoSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetSystemInfoTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetSystemInfoTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetLaunchOptionSyncHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenSchemaApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenSchemaApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(HandlePageEventListenerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SendGlobalEventToLynxApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetCjPayInfoSyncHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OnPayStateChangedApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1798390wn4.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1798690wnY.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiSetUserGroupHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetRankDataHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiSetRankDataHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiOperateScreenRecorderHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiOperateScreenRecorderHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiOperateScreenRecorderHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiOperateScreenRecorderHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetEnableDebugApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AddAudioTrackApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetVolumeControlStreamApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetVolumeControlStreamApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowMoreGamesModalApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C488530Iz2.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateGameBannerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowLiveGuidePanelApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateGameLiveApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateInteractiveButtonApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateInteractiveButtonApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowKeyboardApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateKeyboardApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateRtcEngineApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateRtcEngineApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UcGetOrderStatusApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UcPaySuccessApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UcPayFailApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UcPayCompleteApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CallUNMethodApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateInvitePanelApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JHO.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JHR.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C495000JMp.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JHS.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateLoadSubPkgTaskHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateLoadSubPkgTaskHandlerSync.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetLocationApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ChooseLocationApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DeviceOrientationStartListenApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DeviceOrientationStopListenApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ScanCodeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetScreenBrightnessApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetScreenBrightnessApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetKeepScreenOnApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetDeviceOrientationApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetSystemVolumeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetSystemVolumeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetBatteryInfoTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetBatteryInfoTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetMemInfoSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetCpuInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetGpuInfoSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetThermalInfoSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(VibrateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(VibrateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetNetworkTypeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetExtConfigTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetExtConfigTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetShareMenuVisibleApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetShareMenuVisibleApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShareAppMessageDirectlyApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShareAppMessageDirectlyApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SendMessageToFriendApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ResponseApiToCloudGameApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiExitMiniProgramHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RestartMiniProgramApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(NavigateBackMiniProgramApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenUserProfileApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DealUserRelationApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenCustomerServiceApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(JoinChatGroupApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SubscribeMessageApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RequestSubscribeFeedApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CheckSubscribeFeedApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LaunchAppHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AuthorizeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCheckShortcutHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiAddShortcutHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetPhoneNumberApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetPhoneNumberApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetLocalPhoneNumberApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetLocalPhoneNumberTokenApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LoginApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CheckSessionApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetUserInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetAnonymousIdSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCreateFollowButtonHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiOperateFollowButtonHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCheckFollowStateHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiFollowOfficialAccountHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetCloudStorageByRelationHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetUserCloudStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiSetUserCloudStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRemoveUserCloudStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetSettingApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenSettingApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(IsInUserFavoritesSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AddToFavoritesApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AddToUserFavoritesApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetFavoritesListApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveFromFavoritesApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SortFavoritesApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowFavoriteGuideApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiAddCalendarHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiAddCalendarHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateSceneApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateSceneApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportSceneEventApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowRevisitGuideApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetGoldCoinConfirmResultApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateGamePanelApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateGridGamePanel.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateGiftEntryStatusApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CloseGiftPanelApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetGameClubDataApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(EnableAccelerometerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CompassApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CompassApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateGyroscopeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateGyroscopeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetClipboardDataApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetClipboardDataApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetConnectedWifiApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetWifiListApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ListenWifiListStateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ListenWifiListStateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportAnalyticsApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetAnalyticsConfigSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SystemLogApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportTimeLinePointsApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportJsRuntimeErrorApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SentryReportApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportMetricsApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportGameTimelineApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PageTimelineApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportPointsProgramApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportTimelineApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateLoadingProgressHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(EventTrackerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowVConsoleHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetUserDirRealPathHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetPkgDirRealPathApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportAppLogApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateFeedbackLogApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SendRealtimeLogApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SendUmengEventV1ApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetFileInfoHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetSavedFileListHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetSavedFileInfoHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRemoveSavedFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiInnerGetStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiInnerGetStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiInnerSetStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiInnerSetStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CheckFollowAwemeStateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenAwemeUserProfileApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FollowDesignateAwemeUserApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenCardProfileApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ResizeGameScreenApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(NavigateToVideoViewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowEncourageCardApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowDouyinOpenAuthApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StartFacialRecognitionVerifyApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AwemeCreateGroupInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AwemeCheckGroupInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AwemeJoinGroupApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InnerJoinUnionGroupApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StartPayFacialRecognitionVerifyApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateUserScreenRecordAbilityApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateUserScreenRecordAbilityApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ChooseImageApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SaveImageToAlbumApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PreviewImageApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PrefetchImagesApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CompressImageApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetImageInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(Base64ToTempFilePathTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(Base64ToTempFilePathTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateRecorderApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateAudioInstanceApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateAudioApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DestroyAudioInstanceApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetAudioStateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetAudioStateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetAudioStateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ChooseVideoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SaveVideoToAlbumApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreatePreloadVideoTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperatePreloadVideoTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MergeVideoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenDocumentApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetRankDataProgramApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetRankDataProgramApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetRankListProgramApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CallHostMethodSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CallHostMethodApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CallHostMethodApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AddHostEventListenerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveHostEventListenerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCheckAppInstallHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiLaunchAppDirectlyHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCanLaunchAppHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetRecentAppListApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveRecentAppsApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowErrorPageApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2225301BwT.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PreloadMiniProgramApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenModalWebviewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CloseModalWebviewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateModalWebviewStateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(HostLoginApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReflectApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateDxppTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateDxppTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetDxppTaskStatusApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetAppInfoSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetRenderEnvSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetGeneralInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetPerformanceTimingSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetAppbrandSettingsSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApplyUpdateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OnBeforeCloseReturnSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetHostLaunchQueryHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetHostLaunchQueryHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetStorageInfoHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetStorageInfoHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRemoveStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRemoveStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiSetStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiSetStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiClearStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiClearStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiOptInternalStorageSyncHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetStorageFilePathApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateBannerAdApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateBannerAdApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateBannerAdApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateVideoAdApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateVideoAdApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateInterstitialAdApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowECommerceAdApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowActivityEnterApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetMenuButtonVisibilityApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowMorePanelApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetMenuButtonBoundingClientRectApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(HideKeyboardApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiAccessHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiAccessHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCopyFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCopyFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiMkDirHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiMkDirHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiReadDirHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiReadDirHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRenameHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRenameHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRmDirHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRmDirHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiSaveFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiSaveFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiStatHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiStatHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiUnLinkHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiUnLinkHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiReadFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiReadFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiWriteFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiWriteFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiUnZipHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiReadZipEntryHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiProtocolPathToAbsPathHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiAppendFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiAppendFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiTruncateHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiTruncateHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCloseHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCloseHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiOpenHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiOpenHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiWriteHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiWriteHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiReadHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiReadHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiReadCompressedFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiReadCompressedFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiFstatHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiFstatHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiFtruncateHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiFtruncateHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RequestPaymentApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RequestWXPaymentApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RequestWXH5PaymentApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RequestLynxPaymentApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateRequestTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateRequestTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateRequestTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateRequestTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateDownloadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateDownloadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateDownloadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateDownloadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateUploadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateUploadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateUploadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateUploadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateSocketTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateSocketTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CheckDownloadAppEnabledApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateDownloadGameAppTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetUseDurationApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateUdpSocketSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateCanvasEnvSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateHeliumCameraEnvSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetRoomInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CanvasMeasureTxtAPiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CallContainerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateCloudSocketTaskSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateCloudSocketTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CloudUploadFileApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CloudDownloadFileApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateInnerGatewayRequestApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SendLogV3ApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SendAdLogApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AdTrackUrlsApiHandler.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.cp.apt.api.min60.fet.min96", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
    public final Map<String, AbsApiHandler> getAllBaseApiHandler(IApiRuntimeBase iApiRuntimeBase) {
        HashMap map = new HashMap();
        map.put("getAppbrandSettingsSync", new GetAppbrandSettingsSyncApiHandler(iApiRuntimeBase, C2300171Etw.l));
        return map;
    }
}
