package com.bytedance.android.ec.host.api.service;

import X.C0O7I;
import X.C0O7N;
import X.InterfaceC594200NCd;
import X.InterfaceC605650NiS;
import X.InterfaceC605880Nip;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import com.bytedance.android.ec.host.api.account.IHostAccountService;
import com.bytedance.android.ec.host.api.alog.IECHostALogService;
import com.bytedance.android.ec.host.api.btm.IECBTMService;
import com.bytedance.android.ec.host.api.contact.IECContactService;
import com.bytedance.android.ec.host.api.download.IECDownloadAppService;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.ec.host.api.hunter.IECHunterPopupService;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService;
import com.bytedance.android.ec.host.api.hybrid.IECForestHostService;
import com.bytedance.android.ec.host.api.hybrid.IECLynxHostService;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.host.api.im.IECIMService;
import com.bytedance.android.ec.host.api.im.IECSharePanelToShareImageService;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.host.api.info.IECHostDeviceInfoService;
import com.bytedance.android.ec.host.api.location.IHostLocationService;
import com.bytedance.android.ec.host.api.log.IECHostLogService;
import com.bytedance.android.ec.host.api.media.IChooseMediaAbility;
import com.bytedance.android.ec.host.api.media.IUploadFileAbility;
import com.bytedance.android.ec.host.api.media.IUploadMediaFileAbility;
import com.bytedance.android.ec.host.api.media.IUploadMultiFileAbility;
import com.bytedance.android.ec.host.api.media.IUploadMultiFileWithProgressAbility;
import com.bytedance.android.ec.host.api.mini.IECHostMiniAppService;
import com.bytedance.android.ec.host.api.net.IECHostNetService;
import com.bytedance.android.ec.host.api.order.IOrderShowOffService;
import com.bytedance.android.ec.host.api.player.IHostAudioMuteService;
import com.bytedance.android.ec.host.api.plugin.IECLivePluginService;
import com.bytedance.android.ec.host.api.router.IECHostRouterManager;
import com.bytedance.android.ec.host.api.search.IECHostSearchService;
import com.bytedance.android.ec.host.api.share.IECSaveQrCodeService;
import com.bytedance.android.ec.host.api.sp.IECSPService;
import com.bytedance.android.ec.host.api.split.IECPadSplitService;
import com.bytedance.android.ec.host.api.ttwebview.ITTWebWarmUpService;
import com.bytedance.android.ec.host.api.ug.IECUGHostService;
import com.bytedance.android.ec.host.api.user.IECHostUserService;
import com.bytedance.lynx.service.api.ILynxKitService;
import kotlin.Deprecated;

/* loaded from: classes7.dex */
public interface IECHostService {
    boolean enableBoe();

    ILynxKitService geIlynxKitService();

    IHostAccountService getAccountService();

    Application getApplication();

    IHostAudioMuteService getAudioMuteService();

    InterfaceC605650NiS getCalendarService();

    IChooseMediaAbility getChooseMediaAbility();

    InterfaceC605880Nip getClientAiService();

    Typeface getDouyinTextFont(Context context, String str);

    IECAnnieXHostService getECAnnieXHostService();

    IECBTMService getECBTMService();

    IECForestHostService getECForestHostService();

    IECHostDeviceInfoService getECHostDeviceInfoService();

    IECHostSearchService getECHostSearchService();

    IECLynxHostService getECLynxHostService();

    IECUGHostService getECUGHostService();

    boolean getHandleBackToOtherAppIfNeed(Activity activity);

    IECHunterPopupService getHunterPopupService();

    IECContactService getIECContactService();

    IECDownloadAppService getIECDownloadAppService();

    IECHostALogService getIECHostALogService();

    IECHostAppInfo getIECHostAppInfo();

    C0O7I getIECHostCustomControllerService();

    IECHostFrescoService getIECHostFrescoService();

    IECHostLogService getIECHostLogService();

    IECHostMiniAppService getIECHostMiniAppService();

    IECHostNetService getIECHostNetService();

    IECHostRouterManager getIECHostRouterManager();

    C0O7N getIECHostUIService();

    IECHostUserService getIECHostUserService();

    IECIMService getIECIMService();

    IECLivePluginService getIECLivePluginService();

    InterfaceC594200NCd getIECPluginService();

    IECSPService getIECSPService();

    IECSaveQrCodeService getIECSaveQrCodeService();

    IECSharePanelToShareImageService getIECShareImageService();

    IUploadMediaFileAbility getIECUploadMediaFileAbility(IECSendJsEventCallBack iECSendJsEventCallBack);

    IUploadMultiFileAbility getIECUploadMultiFileAbility(IECSendJsEventCallBack iECSendJsEventCallBack);

    IUploadMultiFileWithProgressAbility getIECUploadMultiFileWithProgressAbility(IECSendJsEventCallBack iECSendJsEventCallBack);

    IOrderShowOffService getIOrderShowOffService();

    ITTWebWarmUpService getITTWebWarmUpService();

    IHostLocationService getLocationService();

    IECPadSplitService getPadSplitService();

    boolean getRecommendStatus();

    IUploadFileAbility getUploadFileAbility(IECSendJsEventCallBack iECSendJsEventCallBack);

    @Deprecated(message = "Do not use on xigua or toutiao")
    void initBullet();

    void openSystemSettingPage(Context context);

    void postCommentEvent(String str);

    void registerServices();

    public static final class DefaultImpls {
        public static /* synthetic */ Typeface getDouyinTextFont$default(IECHostService iECHostService, Context context, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    str = "DouyinSansBold.otf";
                }
                return iECHostService.getDouyinTextFont(context, str);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDouyinTextFont");
        }
    }
}
