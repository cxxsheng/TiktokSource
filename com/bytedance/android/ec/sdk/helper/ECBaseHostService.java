package com.bytedance.android.ec.sdk.helper;

import X.C0O7I;
import X.C0O7N;
import X.InterfaceC594200NCd;
import X.InterfaceC605650NiS;
import X.InterfaceC605880Nip;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.service.ECServiceManager;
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
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.host.api.share.IECSaveQrCodeService;
import com.bytedance.android.ec.host.api.sp.IECSPService;
import com.bytedance.android.ec.host.api.split.IECPadSplitService;
import com.bytedance.android.ec.host.api.ttwebview.ITTWebWarmUpService;
import com.bytedance.android.ec.host.api.ug.IECUGHostService;
import com.bytedance.android.ec.host.api.user.IECHostUserService;
import com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService;
import com.bytedance.android.ecom.service_annotation.ServiceDefaultImpl;
import com.bytedance.lynx.service.api.ILynxKitService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECBaseHostService implements IECHostService {
    public static final ECBaseHostService INSTANCE = new ECBaseHostService();
    public static IECHostService realService;

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public Application getApplication() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public InterfaceC605650NiS getCalendarService() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECAnnieXHostService getECAnnieXHostService() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostDeviceInfoService getECHostDeviceInfoService() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostSearchService getECHostSearchService() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public void initBullet() {
        getService().initBullet();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public void registerServices() {
        getService().registerServices();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public boolean enableBoe() {
        return getService().enableBoe();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IHostAccountService getAccountService() {
        return getService().getAccountService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IHostAudioMuteService getAudioMuteService() {
        return getService().getAudioMuteService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IChooseMediaAbility getChooseMediaAbility() {
        return getService().getChooseMediaAbility();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public InterfaceC605880Nip getClientAiService() {
        getService().getClientAiService();
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECBTMService getECBTMService() {
        return getService().getECBTMService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECForestHostService getECForestHostService() {
        return getService().getECForestHostService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECLynxHostService getECLynxHostService() {
        return getService().getECLynxHostService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECUGHostService getECUGHostService() {
        return getService().getECUGHostService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHunterPopupService getHunterPopupService() {
        return getService().getHunterPopupService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECContactService getIECContactService() {
        return getService().getIECContactService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECDownloadAppService getIECDownloadAppService() {
        return getService().getIECDownloadAppService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostALogService getIECHostALogService() {
        return getService().getIECHostALogService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostAppInfo getIECHostAppInfo() {
        return getService().getIECHostAppInfo();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public C0O7I getIECHostCustomControllerService() {
        getService().getIECHostCustomControllerService();
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostFrescoService getIECHostFrescoService() {
        return getService().getIECHostFrescoService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostLogService getIECHostLogService() {
        return getService().getIECHostLogService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostMiniAppService getIECHostMiniAppService() {
        return getService().getIECHostMiniAppService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostNetService getIECHostNetService() {
        return getService().getIECHostNetService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostRouterManager getIECHostRouterManager() {
        return getService().getIECHostRouterManager();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public C0O7N getIECHostUIService() {
        return getService().getIECHostUIService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostUserService getIECHostUserService() {
        return getService().getIECHostUserService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECIMService getIECIMService() {
        return getService().getIECIMService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECLivePluginService getIECLivePluginService() {
        return getService().getIECLivePluginService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public InterfaceC594200NCd getIECPluginService() {
        return getService().getIECPluginService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECSPService getIECSPService() {
        return getService().getIECSPService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECSaveQrCodeService getIECSaveQrCodeService() {
        return getService().getIECSaveQrCodeService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECSharePanelToShareImageService getIECShareImageService() {
        return getService().getIECShareImageService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IOrderShowOffService getIOrderShowOffService() {
        return getService().getIOrderShowOffService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public ITTWebWarmUpService getITTWebWarmUpService() {
        return getService().getITTWebWarmUpService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IHostLocationService getLocationService() {
        return getService().getLocationService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECPadSplitService getPadSplitService() {
        return getService().getPadSplitService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public boolean getRecommendStatus() {
        return getService().getRecommendStatus();
    }

    private final IECHostService getDefaultServiceByReflect() throws IllegalAccessException, InstantiationException {
        Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ecom_service.generated.DefaultImpl_IECHostService").newInstance();
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.android.ec.host.api.service.IECHostService");
        return (IECHostService) objNewInstance;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public ILynxKitService geIlynxKitService() {
        if (ECLynxAnnieXService.LIZJ()) {
            return null;
        }
        return getService().geIlynxKitService();
    }

    private final IECHostService getService() throws IllegalAccessException, InstantiationException {
        IECHostService defaultServiceByReflect = realService;
        if (defaultServiceByReflect == null) {
            defaultServiceByReflect = (IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class);
            if (defaultServiceByReflect == null) {
                defaultServiceByReflect = INSTANCE.getDefaultServiceByReflect();
            }
            if (defaultServiceByReflect.getClass().getAnnotation(ServiceDefaultImpl.class) == null) {
                realService = defaultServiceByReflect;
            }
        }
        return defaultServiceByReflect;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public void postCommentEvent(String str) {
        getService().postCommentEvent(str);
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public boolean getHandleBackToOtherAppIfNeed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return getService().getHandleBackToOtherAppIfNeed(activity);
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IUploadMediaFileAbility getIECUploadMediaFileAbility(IECSendJsEventCallBack callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return getService().getIECUploadMediaFileAbility(callback);
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IUploadMultiFileAbility getIECUploadMultiFileAbility(IECSendJsEventCallBack callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return getService().getIECUploadMultiFileAbility(callback);
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IUploadMultiFileWithProgressAbility getIECUploadMultiFileWithProgressAbility(IECSendJsEventCallBack callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return getService().getIECUploadMultiFileWithProgressAbility(callback);
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IUploadFileAbility getUploadFileAbility(IECSendJsEventCallBack callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return getService().getUploadFileAbility(callback);
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public void openSystemSettingPage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        getService().openSystemSettingPage(context);
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public Typeface getDouyinTextFont(Context context, String fontName) {
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        return getService().getDouyinTextFont(context, fontName);
    }
}
