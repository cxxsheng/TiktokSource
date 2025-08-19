package com.bytedance.android.ad.rewarded.download;

import X.C12GU;
import X.C21465818sn;
import X.InterfaceC21454918r2;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.excitingvideo.IDownloadListener;
import com.ss.android.excitingvideo.IDownloadStatus;
import com.ss.android.excitingvideo.model.AdDownloadInfo;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.ExcitingDownloadAdEventModel;
import com.ss.android.excitingvideo.model.ImageInfo;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class InnerDownloader implements IDownloadListener, InterfaceC21454918r2 {
    public static final Companion Companion = new Companion();
    public static final C12GU LIZ = new C12GU();

    public static ITTDownloaderDepend LIZ() {
        ITTDownloaderDepend iTTDownloaderDepend = (ITTDownloaderDepend) BDAServiceManager.getService(ITTDownloaderDepend.class, null);
        if (iTTDownloaderDepend == null) {
            return LIZ;
        }
        return iTTDownloaderDepend;
    }

    @Override // X.InterfaceC21454918r2
    public final JSONObject getDownloadInfo() {
        return LIZ().getDownloadModelInfo();
    }

    /* loaded from: classes35.dex */
    public static final class Companion {
        @JvmStatic
        public final boolean enableInnerDownloader() {
            BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
            if (settings == null || !settings.LJIILJJIL()) {
                return false;
            }
            return true;
        }

        @JvmStatic
        public final void setupInnerDownloader() {
            BDAServiceManager.unRegisterServiceFactory(IDownloadListener.class);
            BDAServiceManager.unRegisterServiceFactory(InterfaceC21454918r2.class);
            InnerDownloader innerDownloader = new InnerDownloader();
            BDAServiceManager.registerService(IDownloadListener.class, innerDownloader);
            BDAServiceManager.registerService(InterfaceC21454918r2.class, innerDownloader);
        }
    }

    @Override // com.ss.android.excitingvideo.IDownloadListener
    public final boolean isDownloaded(Activity activity, String str) {
        if (activity == null || str == null || str.length() == 0) {
            return false;
        }
        return LIZ().isDownloaded(activity, str);
    }

    @Override // com.ss.android.excitingvideo.IDownloadListener
    public final void unbind(Activity activity, String str, BaseAd baseAd) {
        if (activity != null && str != null && str.length() != 0 && baseAd != null) {
            LIZ().unbind(activity, str, str.hashCode());
        }
    }

    @Override // com.ss.android.excitingvideo.IDownloadListener
    public final void download(Context context, String str, BaseAd baseAd) {
        AdDownloadEventConfig adDownloadEventConfigBuild;
        if (context != null && str != null && str.length() != 0 && baseAd != null) {
            ITTDownloaderDepend iTTDownloaderDependLIZ = LIZ();
            long id = baseAd.getId();
            if (baseAd.getDownloadEvent() != null) {
                ExcitingDownloadAdEventModel downloadEvent = baseAd.getDownloadEvent();
                AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
                builder.setClickTag(downloadEvent.getClickTag());
                builder.setClickLabel(downloadEvent.getClickLabel());
                builder.setClickStartTag(downloadEvent.getClickStartTag());
                builder.setClickStartLabel(downloadEvent.getClickStartLabel());
                builder.setClickPauseTag(downloadEvent.getClickPauseTag());
                builder.setClickPauseLabel(downloadEvent.getClickPauseLabel());
                builder.setClickContinueTag(downloadEvent.getClickContinueTag());
                builder.setClickContinueLabel(downloadEvent.getClickContinueLabel());
                builder.setClickInstallTag(downloadEvent.getClickInstallTag());
                builder.setClickInstallLabel(downloadEvent.getClickInstallLabel());
                builder.setClickOpenTag(downloadEvent.getClickOpenTag());
                builder.setClickOpenLabel(downloadEvent.getClickOpenLabel());
                builder.setOpenTag(downloadEvent.getOpenTag());
                builder.setOpenLabel(downloadEvent.getOpenLabel());
                builder.setClickButtonTag(downloadEvent.getClickButtonTag());
                builder.setClickItemTag(downloadEvent.getClickItemTag());
                builder.setCompletedEventTag(downloadEvent.getCompletedEventTag());
                builder.setIsEnableClickEvent(downloadEvent.isEnableClickEvent());
                builder.setIsEnableCompletedEvent(downloadEvent.isEnableCompletedEvent());
                builder.setIsEnableV3Event(false);
                builder.setIsEnableNoChargeClickEvent(downloadEvent.isEnableNoChargeClickEvent());
                builder.setRefer(downloadEvent.getClickRefer());
                builder.setExtraJson(downloadEvent.getExtraJson());
                builder.setExtraEventObject(downloadEvent.getExtraEventObject());
                builder.hasShowPkgInfo(downloadEvent.getHasShowPkgInfo());
                builder.setAppPkgInfo(downloadEvent.getAppPkgInfo());
                adDownloadEventConfigBuild = builder.build();
            } else {
                AdDownloadEventConfig.Builder builder2 = new AdDownloadEventConfig.Builder();
                builder2.setClickTag("detail_ad");
                builder2.setClickStartTag("detail_ad");
                builder2.setClickPauseTag("detail_ad");
                builder2.setClickContinueTag("detail_ad");
                builder2.setClickInstallTag("detail_ad");
                builder2.setClickOpenTag("detail_ad");
                builder2.setOpenTag("detail_ad");
                builder2.setClickButtonTag("detail_ad");
                builder2.setClickItemTag("detail_ad");
                builder2.setCompletedEventTag("detail_ad");
                builder2.setIsEnableV3Event(false);
                builder2.setRefer("button");
                adDownloadEventConfigBuild = builder2.build();
            }
            AdDownloadController.Builder builder3 = new AdDownloadController.Builder();
            builder3.setLinkMode(baseAd.getAutoOpen());
            builder3.setDownloadMode(baseAd.getDownloadMode());
            builder3.setIsEnableBackDialog(true);
            builder3.setExtraOperation(baseAd);
            builder3.setExtraObject(baseAd);
            iTTDownloaderDependLIZ.action(context, str, id, 2, adDownloadEventConfigBuild, builder3.build());
        }
    }

    @Override // com.ss.android.excitingvideo.IDownloadListener
    public final void bind(Activity activity, long j, String str, final IDownloadStatus iDownloadStatus, BaseAd baseAd) {
        DownloadStatusChangeListener downloadStatusChangeListener;
        String url;
        Object extraEventObject;
        JSONObject jSONObject;
        if (activity != null && j > 0 && str != null && str.length() != 0 && baseAd != null) {
            ITTDownloaderDepend iTTDownloaderDependLIZ = LIZ();
            int iHashCode = str.hashCode();
            JSONObject jSONObject2 = null;
            if (iDownloadStatus != null) {
                downloadStatusChangeListener = new DownloadStatusChangeListener(iDownloadStatus) { // from class: X.19Ht
                    public final IDownloadStatus a;

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onIdle() {
                        this.a.onIdle();
                    }

                    {
                        Intrinsics.checkNotNullParameter(iDownloadStatus, "callback");
                        this.a = iDownloadStatus;
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadFailed(DownloadShortInfo shortInfo) {
                        Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                        this.a.onFail(new AdDownloadInfo(shortInfo.currentBytes, shortInfo.totalBytes));
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadFinished(DownloadShortInfo shortInfo) {
                        Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                        this.a.onFinish(new AdDownloadInfo(shortInfo.currentBytes, shortInfo.totalBytes));
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onInstalled(DownloadShortInfo shortInfo) {
                        Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                        this.a.onInstalled(new AdDownloadInfo(shortInfo.currentBytes, shortInfo.totalBytes));
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                        this.a.onDownloadStart();
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadActive(DownloadShortInfo shortInfo, int i) {
                        Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                        this.a.onDownloading(new AdDownloadInfo(shortInfo.currentBytes, shortInfo.totalBytes, i));
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadPaused(DownloadShortInfo shortInfo, int i) {
                        Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                        this.a.onPause(new AdDownloadInfo(shortInfo.currentBytes, shortInfo.totalBytes, i));
                    }
                };
            } else {
                downloadStatusChangeListener = null;
            }
            AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
            builder.setAdId(baseAd.getId());
            builder.setLogExtra(baseAd.getLogExtra());
            builder.setPackageName(baseAd.getPackageName());
            builder.setDownloadUrl(baseAd.getDownloadUrl());
            ImageInfo imageInfo = baseAd.getImageInfo();
            if (imageInfo != null) {
                url = imageInfo.getUrl();
            } else {
                url = null;
            }
            builder.setAppIcon(url);
            builder.setAppName(baseAd.getAppName());
            builder.setClickTrackUrl(baseAd.getClickTrackUrl());
            builder.setDeepLink(new DeepLink(baseAd.getOpenUrl(), baseAd.getWebUrl(), baseAd.getWebTitle()));
            JSONObject jSONObject3 = new JSONObject();
            ExcitingDownloadAdEventModel downloadEvent = baseAd.getDownloadEvent();
            if (downloadEvent != null) {
                extraEventObject = downloadEvent.getExtraEventObject();
            } else {
                extraEventObject = null;
            }
            if (extraEventObject instanceof JSONObject) {
                jSONObject = (JSONObject) extraEventObject;
            } else {
                jSONObject = null;
            }
            ExtensionsKt.putAll(jSONObject3, jSONObject);
            C21465818sn adExtraDataModel = baseAd.getAdExtraDataModel();
            if (adExtraDataModel != null) {
                jSONObject2 = adExtraDataModel.LIZ;
            }
            ExtensionsKt.putAll(jSONObject3, jSONObject2);
            builder.setExtra(jSONObject3);
            builder.setSdkMonitorScene("rewarded_ad_sdk");
            iTTDownloaderDependLIZ.bind(activity, iHashCode, downloadStatusChangeListener, builder.build());
        }
    }
}
