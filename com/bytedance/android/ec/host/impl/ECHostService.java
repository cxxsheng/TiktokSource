package com.bytedance.android.ec.host.impl;

import X.C0NHX;
import X.C0O7I;
import X.C0O7N;
import X.C1292480jd5;
import X.C1894460zI1;
import X.C19824612af;
import X.C1DQ0;
import X.C1IW4;
import X.C2260981DUv;
import X.C318790CUw;
import X.C526690KeO;
import X.C536980Kuz;
import X.C618510O7q;
import X.C858503Gy;
import X.InterfaceC2259701DPx;
import X.InterfaceC594200NCd;
import X.InterfaceC594300NCn;
import X.InterfaceC605650NiS;
import X.InterfaceC605880Nip;
import Y.ACallableS3S2000000_14;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.business.AnnieBusinessUtil;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.common.api.search.vision.IECPhotoSearchService;
import com.bytedance.android.ec.host.api.account.IECAccountChangeListener;
import com.bytedance.android.ec.host.api.account.IHostAccountService;
import com.bytedance.android.ec.host.api.alog.IECHostALogService;
import com.bytedance.android.ec.host.api.btm.IECBTMService;
import com.bytedance.android.ec.host.api.contact.IECContactService;
import com.bytedance.android.ec.host.api.download.IECDownloadAppService;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.ec.host.api.hunter.IECHunterPopupService;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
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
import com.bytedance.android.ec.host.api.opt.IFpsMonitorService;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.host.api.order.IOrderShowOffService;
import com.bytedance.android.ec.host.api.player.IHostAudioMuteService;
import com.bytedance.android.ec.host.api.player.IHostMuteStatusChangeListener;
import com.bytedance.android.ec.host.api.plugin.IECLivePluginService;
import com.bytedance.android.ec.host.api.router.IDialogListener;
import com.bytedance.android.ec.host.api.router.IECHostRouterManager;
import com.bytedance.android.ec.host.api.search.IECHostSearchService;
import com.bytedance.android.ec.host.api.search.MALLSCENE;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.host.api.share.IECSaveQrCodeService;
import com.bytedance.android.ec.host.api.sp.IECSPService;
import com.bytedance.android.ec.host.api.split.IECPadSplitService;
import com.bytedance.android.ec.host.api.ttwebview.ITTWebWarmUpService;
import com.bytedance.android.ec.host.api.ug.IECUGHostService;
import com.bytedance.android.ec.host.api.ui.IECStatusView;
import com.bytedance.android.ec.host.api.ui.xelement.ECMediaType;
import com.bytedance.android.ec.host.api.ui.xelement.IECGiftListView;
import com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView;
import com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView;
import com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView;
import com.bytedance.android.ec.host.api.user.IECHostUserService;
import com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.slice.SliceInitService;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.slice.api.ISliceInitService;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.jato.jit.JitBlock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.snapboost.ClassList;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.hunter.service.HunterPopupService;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPopupService;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.calendar.EventRecord;
import com.bytedance.timon.calendar.ICalendarEventCallback;
import com.bytedance.timon.calendar.ResultCode;
import com.bytedance.timon.calendar.TimonCalendarManager;
import com.google.gson.Gson;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.Behavior;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECLiveWindWaneAB;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.EShoppingHostService;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.HostLocationService;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.forest.ECForestServiceImpl;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.im.SharePanelToShareImageService;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.info.ECHostDeviceInfoService;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostChooseMediaAbility;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadFileAbility;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileWithProgressAbility;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.order.ECOrderShowOffService;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.share.SaveQrCodeService;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECGiftListView;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.ECLiveBoxForLynx;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.SimVideoBoxForLynx;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation.MallHomePageDetailFeedAnimExtension;
import com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptConfig;
import com.ss.android.ugc.aweme.commerce.sdk.proxy.CommerceMainServiceUtil;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.experiment.CommitOptSceneAB;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.PdpPerfClassPreloadScatterExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.api.IMuteModeService;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.back.SearchBackServiceImpl;
import com.ss.android.ugc.aweme.search.vision.ECPhotoSearchServiceProviderImpl;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.setting.DeepLinkBackUrlAllowListSetting;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class ECHostService implements IECHostService {
    public IUploadFileAbility uploadFileAbility;
    public IUploadMediaFileAbility uploadMediaFileAbility;
    public IUploadMultiFileAbility uploadMultiFileAbility;
    public IUploadMultiFileWithProgressAbility uploadMultiFileWithProgressAbility;
    public final IECHostNetService netService = new C1292480jd5();
    public final InterfaceC2259701DPx iacConfig = C1DQ0.LIZ(IaC.INSTANCE).getIntegration_control().LIZ;

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public Application getApplication() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public InterfaceC605880Nip getClientAiService() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public C0O7I getIECHostCustomControllerService() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IHostAccountService getAccountService() {
        return new IHostAccountService() { // from class: X.18S5
            public static final Map<IECAccountChangeListener, IAccountService.ILoginOrLogoutListener> LIZIZ = new LinkedHashMap();

            @Override // com.bytedance.android.ec.host.api.account.IHostAccountService
            public final void addAccountChangeListener(final IECAccountChangeListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                Map<IECAccountChangeListener, IAccountService.ILoginOrLogoutListener> map = LIZIZ;
                if (map.containsKey(listener)) {
                    return;
                }
                IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
                IAccountService.ILoginOrLogoutListener iLoginOrLogoutListener = new IAccountService.ILoginOrLogoutListener() { // from class: X.18S3
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final /* synthetic */ AccountListenerParam getListenerParam() {
                        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final String getListenerTag() {
                        return "ECAccountServiceImpl";
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final void onAccountResult(final int i, final boolean z, int i2, User user) {
                        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                        final IECAccountChangeListener iECAccountChangeListener = listener;
                        iOExecutor.submit(new Runnable() { // from class: X.18S4
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                iECAccountChangeListener.onAccountResult(i, z);
                            }
                        });
                    }
                };
                map.put(listener, iLoginOrLogoutListener);
                iAccountServiceLIZLLL.addLoginOrLogoutListener(iLoginOrLogoutListener);
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IHostAudioMuteService getAudioMuteService() {
        return new IHostAudioMuteService() { // from class: X.0tPs
            public static final Map<IHostMuteStatusChangeListener, IMuteModeChangeListener> LIZIZ = new LinkedHashMap();

            @Override // com.bytedance.android.ec.host.api.player.IHostAudioMuteService
            public final boolean isGlobalMute() {
                return MuteModeService.LIZIZ.LIZIZ();
            }

            @Override // com.bytedance.android.ec.host.api.player.IHostAudioMuteService
            public final void setGlobalMuteExternal(boolean z) {
                IMuteModeService.DefaultImpls.setGlobalMuteExternal$default(MuteModeService.LIZIZ, z, null, null, null, 14, null);
            }

            @Override // com.bytedance.android.ec.host.api.player.IHostAudioMuteService
            public final void addMuteStatusChangeListener(final IHostMuteStatusChangeListener iHostMuteStatusChangeListener) {
                Map<IHostMuteStatusChangeListener, IMuteModeChangeListener> map = LIZIZ;
                if (!map.containsKey(iHostMuteStatusChangeListener) && iHostMuteStatusChangeListener != null) {
                    MuteModeService muteModeService = MuteModeService.LIZIZ;
                    IMuteModeChangeListener iMuteModeChangeListener = new IMuteModeChangeListener() { // from class: X.0tPt
                        @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
                        public final void onMuteModeHearVoiceStatusChanged(boolean z) {
                            IMuteModeChangeListener.DefaultImpls.onMuteModeHearVoiceStatusChanged(this, z);
                        }

                        @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
                        public final void onMuteModeStatusChanged(int i) {
                            iHostMuteStatusChangeListener.onMuteStatusChanged(i);
                        }
                    };
                    map.put(iHostMuteStatusChangeListener, iMuteModeChangeListener);
                    muteModeService.addMuteStatusChangeListener(iMuteModeChangeListener);
                }
            }

            @Override // com.bytedance.android.ec.host.api.player.IHostAudioMuteService
            public final void removeMuteStatusChangeListener(IHostMuteStatusChangeListener iHostMuteStatusChangeListener) {
                Map<IHostMuteStatusChangeListener, IMuteModeChangeListener> map = LIZIZ;
                IMuteModeChangeListener iMuteModeChangeListener = (IMuteModeChangeListener) ((LinkedHashMap) map).get(iHostMuteStatusChangeListener);
                if (iMuteModeChangeListener != null) {
                    MuteModeService.LIZIZ.removeMuteStatusChangeListener(iMuteModeChangeListener);
                }
                TypeIntrinsics.asMutableMap(map).remove(iHostMuteStatusChangeListener);
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public InterfaceC605650NiS getCalendarService() {
        return new InterfaceC605650NiS() { // from class: X.0wuZ
            @Override // X.InterfaceC605650NiS
            public final void LIZ(Activity activity, String ntitle, String ndescription, long j, long j2, String neventId, final C605900Nir callback) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(ntitle, "ntitle");
                Intrinsics.checkNotNullParameter(ndescription, "ndescription");
                Intrinsics.checkNotNullParameter(neventId, "neventId");
                Intrinsics.checkNotNullParameter(callback, "callback");
                TimonCalendarManager timonCalendarManager = TimonCalendarManager.INSTANCE;
                Context baseContext = activity.getBaseContext();
                Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
                timonCalendarManager.init(baseContext);
                timonCalendarManager.registerRequestPermissionInvoker(new ALambdaS150S1100000_25(activity, "bpea-ec_shop_new_product_calendar", 1));
                Context baseContext2 = activity.getBaseContext();
                Intrinsics.checkNotNullExpressionValue(baseContext2, "getBaseContext(...)");
                EventRecord eventRecord = new EventRecord();
                eventRecord.setStartTime(j);
                eventRecord.setEndTime(j2);
                eventRecord.setTitle(ntitle);
                eventRecord.setDescription(ndescription);
                eventRecord.setEventId(neventId);
                timonCalendarManager.insertOrUpdate(baseContext2, eventRecord, new ICalendarEventCallback() { // from class: X.0wua
                    @Override // com.bytedance.timon.calendar.ICalendarEventCallback
                    public final void onResult(boolean z, ResultCode errorCode, String msg) {
                        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        callback.onResult(z, errorCode.getValue(), msg);
                    }
                });
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IChooseMediaAbility getChooseMediaAbility() {
        return HostChooseMediaAbility.LIZ;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECAnnieXHostService getECAnnieXHostService() {
        return new IECAnnieXHostService() { // from class: X.0NHj
            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService
            public final String LJFF() {
                String sSRApiVersion = LynxEnv.inst().getSSRApiVersion();
                Intrinsics.checkNotNullExpressionValue(sSRApiVersion, "getSSRApiVersion(...)");
                return sSRApiVersion;
            }

            /* JADX WARN: Removed duplicated region for block: B:124:0x02a7  */
            /* JADX WARN: Removed duplicated region for block: B:127:0x02ad  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x015a  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x015f  */
            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZIZ() {
                /*
                    Method dump skipped, instructions count: 732
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C595560NHj.LIZIZ():boolean");
            }

            /* JADX WARN: Removed duplicated region for block: B:124:0x02a7  */
            /* JADX WARN: Removed duplicated region for block: B:127:0x02ac  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x015a  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x015f  */
            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZJ() {
                /*
                    Method dump skipped, instructions count: 727
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C595560NHj.LIZJ():boolean");
            }

            /* JADX WARN: Removed duplicated region for block: B:124:0x02a7  */
            /* JADX WARN: Removed duplicated region for block: B:127:0x02ad  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x015a  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x015f  */
            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJ() {
                /*
                    Method dump skipped, instructions count: 731
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C595560NHj.LJ():boolean");
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService
            public final String buildWebModelAsync(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                LruCache<String, C595590NHm> lruCache = C595630NHq.LIZ;
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C595630NHq.LIZIZ();
                Task.callInBackground(new ACallableS3S2000000_14(url, string, 1));
                return string;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService
            public final void createAnnieXWebComponentAsync(Context context, String uid) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uid, "uid");
                LruCache<String, C595590NHm> lruCache = C595630NHq.LIZ;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService
            public final void LIZLLL(String uid, AnnieXWebKit webkit) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(webkit, "webkit");
                LruCache<String, C595590NHm> lruCache = C595630NHq.LIZ;
                C595630NHq.LIZIZ.put(uid, new C595580NHl(webkit, System.currentTimeMillis()));
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService
            public final Map LJI(KitType kitType, Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(kitType, "kitType");
                GlobalPropsHelper.INSTANCE.getClass();
                return GlobalPropsHelper.LJIIJJI("webcast", kitType, uri, "");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService
            public final C595600NHn LJII(Context context, String url, Map map, ViewGroup viewGroup, Map map2) {
                LifecycleOwner lifecycleOwner;
                Lifecycle lifecycle;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(url, "url");
                Uri element = Uri.EMPTY;
                try {
                    element = Uri.parse(url);
                    AnnieBusinessUtil annieBusinessUtil = AnnieBusinessUtil.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(element, "element");
                    annieBusinessUtil.initBulletSDK(context, element, "card");
                    AnnieX.INSTANCE.ensureLynxInitialized(context);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.inf6.hy.ECInflowHybridUtil", "createAnnieLynxComponent", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                LynxViewBuilderParams.Companion companion = LynxViewBuilderParams.Companion;
                Intrinsics.checkNotNullExpressionValue(element, "element");
                AnnieXLynxModel annieXLynxModelBuild = new AnnieXLynxModelBuilder("ecom_video_content_list_lynx_card", MapsKt__MapsKt.emptyMap(), companion.parseUri(element), false).build(element, false, TemplateData.fromMap(map), map2, "annieXCard");
                AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, context, annieXLynxModelBuild);
                annieXLynxViewCreateLynxView.load(annieXLynxModelBuild, null, null);
                final C595600NHn c595600NHn = new C595600NHn(annieXLynxViewCreateLynxView, annieXLynxModelBuild);
                if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0NHk
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                onDestroy();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                        public final void onDestroy() {
                            c595600NHn.release();
                        }
                    });
                }
                AnnieXLynxView annieXLynxView = c595600NHn.LIZ;
                if (annieXLynxView != null && viewGroup != null) {
                    viewGroup.addView(annieXLynxView, -1, -1);
                }
                return c595600NHn;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00aa  */
            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent createAnnieXWebComponent(android.content.Context r18, java.lang.String r19, java.util.Map<java.lang.String, ? extends java.lang.Object> r20, android.view.ViewGroup r21, final com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback r22, java.lang.String r23, java.util.Map<java.lang.String, java.lang.String> r24) {
                /*
                    r17 = this;
                    r3 = r18
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    java.lang.String r0 = "url"
                    r1 = r19
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    java.lang.String r2 = X.C5632021j.LIZ(r1)
                    boolean r0 = X.C595630NHq.LIZIZ()
                    r5 = 0
                    if (r0 == 0) goto L9c
                    r4 = r23
                    if (r4 != 0) goto Lc5
                    r0 = r5
                L1e:
                    r11 = 1
                    r13 = 0
                    if (r0 == 0) goto Lb5
                    long r15 = r0.LIZIZ
                    com.bytedance.android.anniex.web.AnnieXWebKit r10 = r0.LIZ
                    if (r10 == 0) goto Lb7
                    r10.createWebView(r3)
                    r12 = 1
                L2d:
                    if (r4 == 0) goto L9d
                    android.util.LruCache<java.lang.String, X.0NHm> r1 = X.C595630NHq.LIZ
                    java.lang.Object r0 = r1.get(r4)
                    X.0NHm r0 = (X.C595590NHm) r0
                    if (r0 == 0) goto L9d
                    r1.remove(r4)
                    long r13 = r0.LIZIZ
                    com.bytedance.android.anniex.web.model.AnnieXWebModel r4 = r0.LIZ
                    if (r4 == 0) goto L9e
                    if (r20 == 0) goto L5a
                    java.util.Map r1 = X.C5632021j.LIZIZ(r20)
                    java.util.Map r0 = r4.getGlobalProps()
                    if (r0 == 0) goto L51
                    r0.putAll(r1)
                L51:
                    java.util.Map r0 = r4.getInjectData()
                    if (r0 == 0) goto L5a
                    r0.putAll(r1)
                L5a:
                    r1 = r24
                    if (r1 == 0) goto L65
                    java.util.Map r0 = r4.LIZ()
                    r0.putAll(r1)
                L65:
                    com.bytedance.ies.bullet.kit.web.SSWebView r1 = r10.getWebView()
                    r2 = r21
                    if (r2 == 0) goto L71
                    r0 = -1
                    r2.addView(r1, r0, r0)
                L71:
                    X.0NHp r1 = new X.0NHp
                    r0 = r22
                    r1.<init>()
                    com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r0 = new com.bytedance.ies.bullet.core.model.context.ContextProviderFactory
                    r0.<init>()
                    r10.loadUri(r3, r1, r4, r0)
                    X.0NHx r5 = new X.0NHx
                    r9 = r5
                    r9.<init>(r10, r11, r12, r13, r15)
                    boolean r0 = r3 instanceof androidx.lifecycle.LifecycleOwner
                    if (r0 == 0) goto L9c
                    androidx.lifecycle.LifecycleOwner r3 = (androidx.lifecycle.LifecycleOwner) r3
                    if (r3 == 0) goto L9c
                    androidx.lifecycle.Lifecycle r1 = r3.getLifecycle()
                    if (r1 == 0) goto L9c
                    X.0N9W r0 = new X.0N9W
                    r0.<init>()
                    r1.addObserver(r0)
                L9c:
                    return r5
                L9d:
                    r11 = 0
                L9e:
                    com.bytedance.android.anniex.web.api.AnnieXWebModelBuilder r4 = new com.bytedance.android.anniex.web.api.AnnieXWebModelBuilder
                    java.lang.String r6 = "webcast"
                    r8 = 5
                    r7 = r5
                    r9 = r5
                    r4.<init>(r5, r6, r7, r8, r9)
                    if (r20 == 0) goto Lae
                    java.util.Map r5 = X.C5632021j.LIZIZ(r20)
                Lae:
                    r0 = 112(0x70, float:1.57E-43)
                    com.bytedance.android.anniex.web.model.AnnieXWebModel r4 = com.bytedance.android.anniex.web.api.AnnieXWebModelBuilder.LIZIZ(r4, r2, r5, r0)
                    goto L65
                Lb5:
                    r15 = 0
                Lb7:
                    com.bytedance.android.anniex.web.api.AnnieXWebApi r1 = com.bytedance.android.anniex.web.api.AnnieXWebApi.INSTANCE
                    java.lang.String r0 = "webcast"
                    com.bytedance.android.anniex.web.AnnieXWebKit r10 = r1.createWebView(r3, r0)
                    boolean r12 = r10.createByPreCreate()
                    goto L2d
                Lc5:
                    android.util.LruCache<java.lang.String, X.0NHl> r1 = X.C595630NHq.LIZIZ
                    java.lang.Object r0 = r1.get(r4)
                    X.0NHl r0 = (X.C595580NHl) r0
                    if (r0 == 0) goto L1e
                    r1.remove(r4)
                    goto L1e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C595560NHj.createAnnieXWebComponent(android.content.Context, java.lang.String, java.util.Map, android.view.ViewGroup, com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback, java.lang.String, java.util.Map):com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r37v0, types: [android.content.Context, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v1, types: [com.bytedance.android.anniex.api.AnnieXLynxModelBuilder] */
            /* JADX WARN: Type inference failed for: r8v5, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r8v6 */
            /* JADX WARN: Type inference failed for: r8v8, types: [java.util.ArrayList] */
            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService
            public final C595690NHw LIZ(Context context, String url, Map map, ViewGroup viewGroup, Lifecycle lifecycle, String str, Map map2) throws NumberFormatException {
                Object objCreateFailure;
                List listEmptyList;
                LifecycleOwner lifecycleOwner;
                List<Object> listEcBehaviorAdd;
                Lifecycle lifecycle2 = lifecycle;
                String str2 = str;
                Map linkedHashMap = map2;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(url, "url");
                String strLIZ = C5632021j.LIZ(url);
                Uri element = Uri.EMPTY;
                try {
                    element = Uri.parse(strLIZ);
                    LruCache<String, C595590NHm> lruCache = C595630NHq.LIZ;
                    Intrinsics.checkNotNullExpressionValue(element, "element");
                    objCreateFailure = Boolean.valueOf(C595630NHq.LIZ(context, element));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hy.ann1.eca10", "cannxlycom2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = bool;
                }
                final C595690NHw c595690NHw = null;
                if (((Boolean) objCreateFailure).booleanValue()) {
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                    }
                    LynxViewBuilderParams.Companion companion = LynxViewBuilderParams.Companion;
                    Intrinsics.checkNotNullExpressionValue(element, "element");
                    LynxViewBuilderParams uri = companion.parseUri(element);
                    IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                    if (iEShoppingService != null && (listEcBehaviorAdd = iEShoppingService.ecBehaviorAdd(context, url)) != null) {
                        listEmptyList = new ArrayList();
                        for (Object obj : listEcBehaviorAdd) {
                            if (obj instanceof Behavior) {
                                listEmptyList.add(obj);
                            }
                        }
                    } else {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (str2 == null) {
                        str2 = "webcast";
                    }
                    AnnieXLynxModel annieXLynxModelBuild = new AnnieXLynxModelBuilder(str2, linkedHashMap, LynxViewBuilderParams.copy$default(uri, false, null, null, null, 0, 0, 0.0f, false, false, null, false, 0, 0, listEmptyList, null, null, null, false, false, false, false, null, false, 0.0f, 16769023, null), false).build(element, false, TemplateData.fromMap(map), linkedHashMap, "annieXCard");
                    c595690NHw = new C595690NHw(AnnieXApiKt.createLynxView(AnnieX.INSTANCE, context, annieXLynxModelBuild), annieXLynxModelBuild);
                    if (lifecycle2 != null || ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle2 = lifecycleOwner.getLifecycle()) != null)) {
                        lifecycle2.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0N9Z
                            @Override // androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                                if (event == Lifecycle.Event.ON_DESTROY) {
                                    onDestroy();
                                }
                            }

                            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                            public final void onDestroy() {
                                c595690NHw.release();
                            }
                        });
                    }
                    AnnieXLynxView annieXLynxView = c595690NHw.LIZ;
                    if (annieXLynxView != null && viewGroup != null) {
                        viewGroup.addView(annieXLynxView, -1, -1);
                    }
                }
                return c595690NHw;
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECBTMService getECBTMService() {
        return new IECBTMService() { // from class: X.0gwq
            @Override // com.bytedance.android.ec.host.api.btm.IECBTMService
            public final void manualPageShow(Object any) {
                Intrinsics.checkNotNullParameter(any, "any");
                BtmSDK.INSTANCE.onPageShow(any, (Boolean) null);
            }

            @Override // com.bytedance.android.ec.host.api.btm.IECBTMService
            public final void setBtmPageId(Object any, String id) {
                Intrinsics.checkNotNullParameter(any, "any");
                Intrinsics.checkNotNullParameter(id, "id");
                BtmSDK.INSTANCE.registerPageInstance(any, id, true);
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECForestHostService getECForestHostService() {
        return ECForestServiceImpl.LIZ;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostDeviceInfoService getECHostDeviceInfoService() {
        return ECHostDeviceInfoService.INSTANCE;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostSearchService getECHostSearchService() {
        return new IECHostSearchService() { // from class: X.0NEX
            @Override // com.bytedance.android.ec.host.api.search.IECHostSearchService
            public final boolean showWindWane(MALLSCENE scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return ECLiveWindWaneAB.LIZ(scene);
            }

            @Override // com.bytedance.android.ec.host.api.search.IECHostSearchService
            public final void onUpdatePageState(boolean z, String str, MALLSCENE scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (ECLiveWindWaneAB.LIZ(scene)) {
                    if (z) {
                        C0NVX.LIZ.getClass();
                        C0NVX.LIZLLL = scene;
                        if (str != null) {
                            C0NVX.LIZIZ = str;
                            return;
                        }
                        return;
                    }
                    C0NVX c0nvx = C0NVX.LIZ;
                    MALLSCENE mallscene = MALLSCENE.MALLSCENE_UNKNOWN;
                    c0nvx.getClass();
                    C0NVX.LIZLLL(mallscene);
                }
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECLynxHostService getECLynxHostService() {
        return new IECLynxHostService() { // from class: X.0O2F
            public static SoftReference<IPlayerManager> LIZIZ;

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLynxHostService
            public final IECGiftListView getECGiftListView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECGiftListView(context);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLynxHostService
            public final IECGiftVideoBoxView getECGiftVideoBoxView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECVideoBoxForGift(context);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLynxHostService
            public final IECLiveBoxView getECLiveBoxView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ECLiveBoxForLynx(context, null, 0);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLynxHostService
            public final View getViewForContainerID(String containerId) {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                return ContainerStandardApi.INSTANCE.viewForContainerID(containerId);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLynxHostService
            public final IECVideoBoxView getECVideoBoxView(Context context, boolean z) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (ABManager.getInstance().getIntValue(true, "ecom_video_sim_player_enable", 31744, 0) == 1) {
                    return new SimVideoBoxForLynx(context, null, 0);
                }
                return new ECVideoBoxForLynx(context, z);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLynxHostService
            public final void enterDetailByMediaWrapper(HashMap<String, Object> params, View view, Context context, ECMediaType mediaType, String liveData, String videoData, String aweme) throws JSONException {
                String strLIZ;
                String strLIZJ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(mediaType, "mediaType");
                Intrinsics.checkNotNullParameter(liveData, "liveData");
                Intrinsics.checkNotNullParameter(videoData, "videoData");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Object obj = params.get("schema");
                String strLIZIZ = null;
                IPlayerManager iPlayerManager = null;
                if ((obj instanceof String) && (strLIZ = (String) obj) != null) {
                    if (mediaType == ECMediaType.VIDEO) {
                        C592460N5l.LIZ.getClass();
                        if (C592460N5l.LIZ().LJII()) {
                            C13T1.LIZ.getClass();
                            strLIZ = C13T1.LIZ(strLIZ);
                        }
                        C13T1.LIZ.getClass();
                        Aweme awemeLIZJ = C13T1.LIZJ(videoData);
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                        if (awemeLIZJ != null && awemeLIZJ.getVideo() != null) {
                            C0O2J c0o2j = C0O2J.LIZ;
                            Integer numValueOf = Integer.valueOf(iArr[0]);
                            c0o2j.getClass();
                            C0O2J.LIZJ = numValueOf;
                            C0O2J.LIZLLL = Integer.valueOf(iArr[1]);
                            C0O2J.LJ = Integer.valueOf(view.getWidth());
                            C0O2J.LJFF = Integer.valueOf(view.getHeight());
                            C0O2J.LIZIZ = awemeLIZJ;
                            C0O2J.LJI = 400L;
                            SoftReference<IPlayerManager> softReference = LIZIZ;
                            if (softReference == null || softReference.get() == null) {
                                int i = C0YVD.LIZJ;
                                LIZIZ = new SoftReference<>(C0LOC.LIZ.LIZ());
                            }
                            SoftReference<IPlayerManager> softReference2 = LIZIZ;
                            if (softReference2 != null) {
                                iPlayerManager = softReference2.get();
                            }
                            C0Y1L.LIZIZ().LIZLLL(iPlayerManager);
                            C0Y1L.LIZIZ().LIZJ = -1L;
                            if (iPlayerManager != null) {
                                iPlayerManager.LLII(awemeLIZJ.getVideo(), false);
                            }
                            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
                            detailFeedRouterBuildRoute.animExtension(MallHomePageDetailFeedAnimExtension.class);
                            detailFeedRouterBuildRoute.withUrl(strLIZ);
                            detailFeedRouterBuildRoute.open();
                            return;
                        }
                        DetailFeedRouter detailFeedRouterBuildRoute2 = DetailFeedRouter.Companion.buildRoute(context);
                        detailFeedRouterBuildRoute2.withUrl(strLIZ);
                        detailFeedRouterBuildRoute2.open();
                        return;
                    }
                    if (mediaType == ECMediaType.LIVE) {
                        if (StringsKt__StringsJVMKt.startsWith$default(strLIZ, "sslocal://webcast_room", false, 2, null)) {
                            C13T1.LIZ.getClass();
                            C613690NvQ c613690NvQLJ = C13T1.LJ(liveData);
                            if (c613690NvQLJ != null) {
                                strLIZIZ = c613690NvQLJ.LIZIZ();
                            }
                            Long lLIZIZ = C550160Lb9.LIZIZ(strLIZIZ);
                            if (lLIZIZ != null) {
                                long jLongValue = lLIZIZ.longValue();
                                if (c613690NvQLJ == null || (strLIZJ = c613690NvQLJ.LIZJ()) == null) {
                                    strLIZJ = "";
                                }
                                ECLiveBoxForLynx.p.getClass();
                                C0O2K.LIZ(params, jLongValue, strLIZJ, context, view);
                                return;
                            }
                            return;
                        }
                        if (!StringsKt__StringsJVMKt.startsWith$default(strLIZ, "aweme://aweme/detaillist", false, 2, null)) {
                            return;
                        }
                        DetailFeedRouter detailFeedRouterBuildRoute3 = DetailFeedRouter.Companion.buildRoute(context);
                        detailFeedRouterBuildRoute3.withUrl(strLIZ);
                        detailFeedRouterBuildRoute3.open();
                        return;
                    }
                    SmartRouter.buildRoute(view.getContext(), strLIZ).open();
                }
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECUGHostService getECUGHostService() {
        return new IECUGHostService() { // from class: X.0WXQ
            @Override // com.bytedance.android.ec.host.api.ug.IECUGHostService
            public final void removeDeeplinkBackView(ViewGroup viewGroup, Activity activity, String str) {
                Unit unit;
                if (str != null && str.length() != 0) {
                    ConcurrentHashMap<String, View> concurrentHashMap = C0WXP.LIZJ;
                    if (concurrentHashMap.get(str) != null && ThreadUtils.isMainThread()) {
                        if (activity != null && activity.isFinishing()) {
                            return;
                        }
                        if (activity == null) {
                            try {
                                activity = ActivityStack.getTopActivity();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.dee6", "remdee1bacv", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                return;
                            }
                        }
                        if (viewGroup == null) {
                            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
                            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                        }
                        View view = concurrentHashMap.get(str);
                        if (view != null) {
                            if (viewGroup.indexOfChild(view) != -1) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                                concurrentHashMap.remove(str);
                            }
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    }
                }
            }

            @Override // com.bytedance.android.ec.host.api.ug.IECUGHostService
            public final void addDeeplinkBackView(ViewGroup viewGroup, Activity activity, String str) {
                if (str != null && str.length() != 0) {
                    ConcurrentHashMap<String, Intent> concurrentHashMap = C0WXP.LIZIZ;
                    if (concurrentHashMap.get(str) != null) {
                        ConcurrentHashMap<String, View> concurrentHashMap2 = C0WXP.LIZJ;
                        if (concurrentHashMap2.get(str) == null && ThreadUtils.isMainThread()) {
                            if (activity != null && activity.isFinishing()) {
                                return;
                            }
                            if (activity == null) {
                                try {
                                    activity = ActivityStack.getTopActivity();
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.dee6", "adee1bacv", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    return;
                                }
                            }
                            if (viewGroup == null) {
                                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
                                viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                            }
                            Intent intent = concurrentHashMap.get(str);
                            if (intent != null) {
                                Intrinsics.checkNotNull(activity);
                                C0WXI c0wxiLIZ = C0WXP.LIZ(intent, activity, DeepLinkBackUrlAllowListSetting.getDeepLinkBackUrlAllowListSetting());
                                if (c0wxiLIZ != null) {
                                    viewGroup.addView(c0wxiLIZ);
                                    concurrentHashMap2.put(str, c0wxiLIZ);
                                    c0wxiLIZ.setDrawFinishListener(new C0WXM(activity.getClass().getName()));
                                    C0WXP.LIZ = new C0WXN(activity.getClass().getName());
                                }
                            }
                            Result.m1866constructorimpl(concurrentHashMap.remove(str));
                        }
                    }
                }
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECContactService getIECContactService() {
        return new IECContactService() { // from class: X.0Kwk
            public static ECBaseBridgeMethod.IReturn LIZIZ;

            public static int LIZ(Cursor cursor, String str) {
                if (HeliosOptimize.shouldSkip(104503, cursor)) {
                    return cursor.getColumnIndex(str);
                }
                Object[] objArr = {str};
                if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                    return cursor.getColumnIndex(str);
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                extraInfo.setHashTokenValue(-962181898);
                extraInfo.psm = 0;
                com.bytedance.helios.statichook.api.Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                }
                int columnIndex = cursor.getColumnIndex(str);
                heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                return columnIndex;
            }

            public static void LIZIZ(int i, String str, String str2) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", str);
                jSONObject2.put("phone", str2);
                jSONObject.put("data", jSONObject2);
                jSONObject.put("code", i);
                jSONObject.put("permission", 1);
                ECBaseBridgeMethod.IReturn iReturn = LIZIZ;
                if (iReturn != null) {
                    iReturn.onRawSuccess(jSONObject);
                }
            }

            @Override // com.bytedance.android.ec.host.api.contact.IECContactService
            public final void requestPermission(Fragment fragment, boolean z, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                LIZIZ = iReturn;
                Intent intent = new Intent();
                intent.setAction("android.intent.action.PICK");
                intent.addCategory("android.intent.category.DEFAULT");
                intent.setType("vnd.android.cursor.dir/phone_v2");
                if (fragment.isAdded()) {
                    fragment.startActivityForResult(intent, 1);
                } else {
                    LIZIZ(0, "", "");
                }
            }

            @Override // com.bytedance.android.ec.host.api.contact.IECContactService
            public final boolean onActivityResult(int i, int i2, Intent intent, Context context) throws JSONException {
                Uri data;
                Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                Intrinsics.checkNotNullParameter(context, "context");
                if (i == 1 && i2 == -1 && intent != null && (data = intent.getData()) != null && (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), data, new String[]{"display_name", "data1"}, null, null, null)) != null) {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        try {
                            String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "display_name"));
                            String string2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "data1"));
                            Intrinsics.checkNotNull(string);
                            Intrinsics.checkNotNull(string2);
                            LIZIZ(1, string, string2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.con21.hos29", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                            LIZIZ(0, "", "");
                        }
                    }
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                }
                return true;
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostALogService getIECHostALogService() {
        return C858503Gy.LIZ;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostAppInfo getIECHostAppInfo() {
        return new IECHostAppInfo() { // from class: X.12Km
            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final String getECAppHostId() {
                return null;
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final boolean isDebug() {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final boolean isLocalTest() {
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final String getAppId() {
                return C594770NEi.LIZ();
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final String getAppVersionName() {
                return AppContextManager.INSTANCE.getVersionName();
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final Context getApplicationContext() {
                return AppContextManager.INSTANCE.getApplicationContext();
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final String getBussinessVersionName() {
                return AppContextManager.INSTANCE.getBussinessVersionName();
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final String getChannel() {
                return AppContextManager.INSTANCE.getChannel();
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final String getInstallId() {
                return TeaAgent.getInstallId();
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final String getServerDeviceId() {
                return TeaAgent.getServerDeviceId();
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final String getSessionID() {
                return C1280830jKI.LIZLLL();
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final String getSessionKey() {
                return TeaAgent.getSessionKey();
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final boolean isNightMode() {
                return TiktokSkinHelper.isNightMode();
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final boolean fontLargeScale() {
                ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                if (iLargeFontModeServiceLIZ != null && iLargeFontModeServiceLIZ.isLargeFontMode()) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final String getAppVersion() {
                return String.valueOf(AppContextManager.INSTANCE.getVersionCode());
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final Activity getCurrentActivity() {
                return AhaUtil.Companion.activity().LIZIZ();
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final String getUpdateVersionCode() {
                return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final Float getCurrentFontScale() {
                ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                if (iLargeFontModeServiceLIZ != null) {
                    return Float.valueOf(iLargeFontModeServiceLIZ.getCurrentFontScale());
                }
                return null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final String getAppName() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = "douyin";
                }
                return (String) callScope.getCallResult().value;
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final boolean checkPluginLoaded(String str) {
                IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                if (iPluginServiceCreateIPluginServicebyMonsterPlugin == null) {
                    return false;
                }
                return iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded(str);
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final boolean isHostMainPage(Activity activity) {
                return MainServiceImpl.createIMainServicebyMonsterPlugin(false).isMainPage(activity);
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final void notifyRnAndH5(JSONObject jSONObject) {
                MainServiceImpl.createIMainServicebyMonsterPlugin(false).notifyRnAndH5(jSONObject);
            }

            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            public final Activity getActivityByLevel(int i) {
                Activity[] activityArrLIZ = AhaUtil.Companion.activity().LIZ();
                if (activityArrLIZ != null) {
                    return (Activity) ArraysKt___ArraysKt.getOrNull(activityArrLIZ, (activityArrLIZ.length - i) - 1);
                }
                return null;
            }

            /* JADX WARN: Code restructure failed: missing block: B:34:0x0096, code lost:
            
                r7 = com.ss.android.ugc.aweme.utils.ActivityStack.getPreviousActivity(r7);
             */
            @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.app.Activity chooseContext(android.content.Context r11, boolean r12) {
                /*
                    r10 = this;
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.util.List<java.lang.String> r0 = X.C618600O7z.LIZ
                    android.app.Activity r7 = X.C0VVO.LIZ(r11)
                    r6 = 0
                    if (r7 != 0) goto L15
                    android.app.Activity r7 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
                    if (r7 != 0) goto L15
                L14:
                    return r6
                L15:
                    boolean r0 = r7.isFinishing()
                    r5 = 2
                    java.lang.String r4 = "getName(...)"
                    r3 = 0
                    if (r0 != 0) goto L52
                    if (r12 != 0) goto L52
                    java.util.List<java.lang.String> r1 = X.C618600O7z.LIZ
                    boolean r0 = r1 instanceof java.util.Collection
                    if (r0 == 0) goto L31
                    r0 = r1
                    java.util.Collection r0 = (java.util.Collection) r0
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L31
                L30:
                    return r7
                L31:
                    java.util.Iterator r2 = r1.iterator()
                L35:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L30
                    java.lang.Object r1 = r2.next()
                    java.lang.String r1 = (java.lang.String) r1
                    java.lang.Class r0 = r7.getClass()
                    java.lang.String r0 = r0.getName()
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
                    boolean r0 = kotlin.text.StringsKt.contains$default(r0, r1, r3, r5, r6)
                    if (r0 == 0) goto L35
                L52:
                    android.app.Activity[] r8 = com.ss.android.ugc.aweme.utils.ActivityStack.getActivityStack()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                    boolean r0 = kotlin.collections.ArraysKt.contains(r8, r7)
                    if (r0 == 0) goto L9b
                    android.app.Activity r7 = com.ss.android.ugc.aweme.utils.ActivityStack.getPreviousActivity(r7)
                L63:
                    if (r7 == 0) goto L30
                    java.util.List<java.lang.String> r1 = X.C618600O7z.LIZ
                    boolean r0 = r1 instanceof java.util.Collection
                    if (r0 == 0) goto L75
                    r0 = r1
                    java.util.Collection r0 = (java.util.Collection) r0
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L75
                    return r7
                L75:
                    java.util.Iterator r2 = r1.iterator()
                L79:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L30
                    java.lang.Object r1 = r2.next()
                    java.lang.String r1 = (java.lang.String) r1
                    java.lang.Class r0 = r7.getClass()
                    java.lang.String r0 = r0.getName()
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
                    boolean r0 = kotlin.text.StringsKt.contains$default(r0, r1, r3, r5, r6)
                    if (r0 == 0) goto L79
                    android.app.Activity r7 = com.ss.android.ugc.aweme.utils.ActivityStack.getPreviousActivity(r7)
                    goto L63
                L9b:
                    int r0 = r8.length
                    int r0 = r0 + (-1)
                    if (r0 < 0) goto L14
                La0:
                    int r9 = r0 + (-1)
                    r7 = r8[r0]
                    java.util.List<java.lang.String> r1 = X.C618600O7z.LIZ
                    boolean r0 = r1 instanceof java.util.Collection
                    if (r0 == 0) goto Lb4
                    r0 = r1
                    java.util.Collection r0 = (java.util.Collection) r0
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto Lb4
                    return r7
                Lb4:
                    java.util.Iterator r2 = r1.iterator()
                Lb8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L30
                    java.lang.Object r1 = r2.next()
                    java.lang.String r1 = (java.lang.String) r1
                    java.lang.Class r0 = r1.getClass()
                    java.lang.String r0 = r0.getName()
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
                    boolean r0 = kotlin.text.StringsKt.contains$default(r0, r1, r3, r5, r6)
                    if (r0 == 0) goto Lb8
                    if (r9 < 0) goto L14
                    r0 = r9
                    goto La0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19780112Km.chooseContext(android.content.Context, boolean):android.app.Activity");
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostFrescoService getIECHostFrescoService() {
        return C1894460zI1.LIZ;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostLogService getIECHostLogService() {
        return C19824612af.LIZ;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostMiniAppService getIECHostMiniAppService() {
        return new IECHostMiniAppService() { // from class: X.19MB
            @Override // com.bytedance.android.ec.host.api.mini.IECHostMiniAppService
            public final void preloadMiniApp(String str) {
                MiniAppServiceProxy.inst().getService().preloadMiniApp(str);
            }

            @Override // com.bytedance.android.ec.host.api.mini.IECHostMiniAppService
            public final boolean openMiniApp(Context context, String str) {
                return MiniAppServiceProxy.inst().getService().openMiniApp(context, str, new ExtraParams.Builder().build());
            }

            @Override // com.bytedance.android.ec.host.api.mini.IECHostMiniAppService
            public final void tryMoveMiniAppActivityToFront(Activity activity, String str) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                MiniAppServiceProxy.inst().getService().tryMoveMiniAppActivityToFront(str);
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostNetService getIECHostNetService() {
        return this.netService;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostRouterManager getIECHostRouterManager() {
        return new IECHostRouterManager() { // from class: X.0coq
            @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
            public final void onFinish(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                CommerceMainServiceUtil.LIZ().onFinish(activity);
            }

            @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
            public final void openMainPage(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                openSchema(activity, "aweme://main");
            }

            @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
            public final void openSchema(Context context, String str) {
                SmartRouter.buildRoute(context, str).open();
            }

            @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
            public final void openAllSchema(String str, Activity fromAct) {
                Intrinsics.checkNotNullParameter(fromAct, "fromAct");
                C1333960khz.LIZ.LIZJ(fromAct, str, null);
            }

            @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
            public final void openDouyinSchema(Context context, String str) {
                SmartRouter.buildRoute(context, new C1440650nU4(str).LJ()).open();
            }

            @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
            public final void openSchemaWithAnimation(Context context, String str, Bundle animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
                smartRouteBuildRoute.withBundleAnimation(animation);
                smartRouteBuildRoute.open();
            }

            @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
            public final void openSchemaWithListener(Context context, String str, final IDialogListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                if (str == null) {
                    return;
                }
                String queryParameter = Uri.parse(str).getQueryParameter("url");
                if (queryParameter != null) {
                    String path = Uri.parse(queryParameter).getPath();
                    if (path == null) {
                        return;
                    } else {
                        C07F3.LIZLLL().LJII(path, new InterfaceC1030760cox() { // from class: X.0Nzm
                            @Override // X.InterfaceC1030760cox
                            public final void onScroll(int i) {
                                listener.onScroll(i);
                            }

                            @Override // X.InterfaceC1030760cox
                            public final void onDismiss(Map<String, Object> data) {
                                Intrinsics.checkNotNullParameter(data, "data");
                                listener.onDismiss();
                            }

                            @Override // X.InterfaceC1030760cox
                            public final void onShow(String dialogKey) {
                                Intrinsics.checkNotNullParameter(dialogKey, "dialogKey");
                                listener.onShow();
                            }
                        });
                    }
                }
                openSchema(context, str);
            }

            @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
            public final void openSchemeWithAnimation(Context context, String str, int i, int i2) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
                smartRouteBuildRoute.withAnimation(i, i2);
                smartRouteBuildRoute.open();
            }

            @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
            public final void openWebUrl(String str, Activity fromAct, String str2, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(fromAct, "fromAct");
                C1333960khz.LJI(str, fromAct, str2, z, z2);
            }

            @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
            public final boolean openAdWebUrl(Context context, String str, String str2, boolean z, Map<String, String> map, boolean z2) {
                return CommerceMainServiceUtil.LIZ().openAdWebUrl(context, str, str2, z, map, z2);
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public C0O7N getIECHostUIService() {
        return new C0O7N() { // from class: X.1CzP
            @Override // X.C0O7N
            public final IECStatusView getStatusView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new C2258908mO(context);
            }

            @Override // X.C0O7N
            public final Typeface getDuxFont(Context context, String fontName) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(fontName, "fontName");
                return DuxFontHelper.INSTANCE.getFontSync(context, fontName, "dux_typeface");
            }

            @Override // X.C0O7N
            public final PopupWindow showDuxPopover(Activity activity, View anchorView, Bundle params) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                Intrinsics.checkNotNullParameter(params, "params");
                int i = params.getInt("text_color", 0);
                int i2 = params.getInt("bg_color", 0);
                float f = params.getFloat("text_size", 0.0f);
                float f2 = params.getFloat("padding", 12.0f);
                boolean z = params.getBoolean("need_arrow", true);
                String string = params.getString("bubble_text", "");
                int i3 = params.getInt("x_offset", 0);
                int i4 = params.getInt("y_offset", (int) UIUtils.dip2Px(activity, 4.0f));
                float f3 = params.getFloat("arrow_offset", 0.0f);
                int i5 = params.getInt("gravity", 80);
                boolean z2 = params.getBoolean("is_middle", true);
                long j = params.getLong("auto_dismiss_delay_millis", 5000L);
                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                builder.LJIJ = i;
                builder.setBgColor(i2);
                builder.setTextSize(f);
                builder.LJJ = f2;
                builder.setNeedArrow(z);
                Intrinsics.checkNotNull(string);
                builder.setBubbleText(string);
                builder.setXOffset(i3);
                builder.setYOffset(i4);
                builder.setArrowOffset(f3);
                builder.setAutoDismissDelayMillis(j);
                DuxPopover duxPopoverBuild = builder.build();
                duxPopoverBuild.show(anchorView, i5, z2);
                return duxPopoverBuild;
            }

            @Override // X.C0O7N
            public final void showToast(Context context, String content, boolean z, boolean z2) {
                int i;
                Intrinsics.checkNotNullParameter(content, "content");
                if (z2) {
                    i = 1;
                } else {
                    i = 2;
                }
                DmtToast.makeNeutralToast(context, content, z ? 1 : 0, i).show();
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHostUserService getIECHostUserService() {
        return C618510O7q.LIZ;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECLivePluginService getIECLivePluginService() {
        return new IECLivePluginService() { // from class: X.14NV
            @Override // com.bytedance.android.ec.host.api.plugin.IECLivePluginService
            public final boolean isLivePluginInstalled() {
                LiveOuterService.LLLLLLIL().LLIILZL();
                return C2329561G0p.LIZ.hasPluginInstalled();
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECSPService getIECSPService() {
        return C0NHX.LIZ;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IOrderShowOffService getIOrderShowOffService() {
        return ECOrderShowOffService.LIZ;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IHostLocationService getLocationService() {
        return HostLocationService.a;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECPadSplitService getPadSplitService() {
        return C2260981DUv.LIZ;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECHunterPopupService getHunterPopupService() {
        return new IECHunterPopupService() { // from class: X.1AxB
            @Override // com.bytedance.android.ec.host.api.hunter.IECHunterPopupService
            public final void showPopup(Context context, Uri uri, String str) {
                IHunterPopupService iHunterPopupServiceLIZIZ;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uri, "uri");
                C0CZZ c0czz = new C0CZZ(str, 2);
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHunterPopupService.class, false);
                if (serviceFromMap != null) {
                    iHunterPopupServiceLIZIZ = (IHunterPopupService) serviceFromMap;
                } else {
                    iHunterPopupServiceLIZIZ = HunterPopupService.LIZIZ();
                }
                if (iHunterPopupServiceLIZIZ != null) {
                    iHunterPopupServiceLIZIZ.LIZ(context, uri, c0czz);
                }
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECDownloadAppService getIECDownloadAppService() {
        return new C1IW4();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECIMService getIECIMService() {
        return new IECIMService() { // from class: X.1Cr6
            @Override // com.bytedance.android.ec.host.api.im.IECIMService
            public final void launchVideoPlayActivity(Context context, String videoUrl, int i, int i2, String imageUrl, String vid, int i3) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
                Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                Intrinsics.checkNotNullParameter(vid, "vid");
                ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().LJIILL(context, new C1752300vaj(i, i2, i3, videoUrl, imageUrl, vid));
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public InterfaceC594200NCd getIECPluginService() {
        this.iacConfig.getInternal();
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECSaveQrCodeService getIECSaveQrCodeService() {
        return new SaveQrCodeService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IECSharePanelToShareImageService getIECShareImageService() {
        return new SharePanelToShareImageService();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public ITTWebWarmUpService getITTWebWarmUpService() {
        return new ITTWebWarmUpService() { // from class: X.19oj
            @Override // com.bytedance.android.ec.host.api.ttwebview.ITTWebWarmUpService
            public final void warmUpRenderAndBrowserOnUI() {
                TTWebSdk.launchBrowserAndRenderProcessOnUI();
            }

            @Override // com.bytedance.android.ec.host.api.ttwebview.ITTWebWarmUpService
            public final void warmUpRenderAsync() {
                ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.19oi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TTWebSdk.launchRenderProcess();
                    }
                });
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public boolean getRecommendStatus() {
        return ComplianceServiceProvider.businessService().isPersonalRecommendOn();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public void initBullet() {
        MainServiceImpl.createIMainServicebyMonsterPlugin(false).initECBullet();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public boolean enableBoe() {
        return ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).enableBoe();
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public ILynxKitService geIlynxKitService() {
        if (ECLynxAnnieXService.LIZJ()) {
            return null;
        }
        return (ILynxKitService) ServiceManager.get().getService(ILynxKitService.class);
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public void registerServices() {
        ECSdk eCSdk = ECSdk.INSTANCE;
        EShoppingHostService eShoppingHostService = new EShoppingHostService();
        eCSdk.getClass();
        ECSdk.LJ(IEShoppingHostService.class, eShoppingHostService);
        ECSdk.LJ(IShoppingPerfOptService.class, new IShoppingPerfOptService() { // from class: X.0NHg
            public boolean LIZ;

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void requestBlockJitGc(boolean z) {
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final InterfaceC1884030z1C getEcHostDynamicOptConfig() {
                return ECHostDynamicOptConfig.LIZ;
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final boolean isECFontPreloadDelay() {
                return C190600hZ.LIZ;
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void closeAnimDelay() {
                RunnableC694802gh runnableC694802gh = C694902gi.LIZ;
                System.out.println((Object) "Django >> [ShoppingAnimDelayOptSwitch]: close.");
                C694902gi.LIZIZ.post(C694902gi.LIZ);
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void openAnimDelay() {
                RunnableC694802gh runnableC694802gh = C694902gi.LIZ;
                System.out.println((Object) "Django >> [ShoppingAnimDelayOptSwitch]: open.");
                CommitOptSceneAB.LIZJ = true;
                QmiHandler.removeCallbacks2(C694902gi.LIZIZ, C694902gi.LIZ);
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void forcePreloadTypeAdapter(Class<?> target) {
                Intrinsics.checkNotNullParameter(target, "target");
                forcePreloadTypeAdapter(target, GsonReflectExperiment.INSTANCE.getGson());
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void startBlockGc(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                Jato.startBlockGc(scene);
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void stopBlockGc(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                Jato.stopBlockGc(scene);
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void requestBlockJitCompile(boolean z) {
                if (!this.LIZ) {
                    JitBlock.initJitBlock(true);
                    this.LIZ = true;
                }
                if (z) {
                    JitBlock.lightJitBlockStart();
                } else {
                    JitBlock.lightJitBlockStop();
                }
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final boolean preloadClassListScatter(List<? extends ClassList> classLists) {
                Intrinsics.checkNotNullParameter(classLists, "classLists");
                if (((Boolean) PdpPerfClassPreloadScatterExp.LIZ.getValue()).booleanValue()) {
                    Iterator<T> it = classLists.iterator();
                    while (it.hasNext()) {
                        C0I2R.LIZIZ((ClassList) it.next());
                    }
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void requestBlockGc(Context context, long j) {
                Intrinsics.checkNotNullParameter(context, "context");
                Jato.requestBlockGc(j);
            }

            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            public final void forcePreloadTypeAdapter(final Class<?> target, final Gson gson) {
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(gson, "gson");
                GsonReflectExperiment.INSTANCE.forcePreloadAdapter(new Runnable() { // from class: X.0NHh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        gson.getAdapter(target);
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:140:0x03ae  */
            /* JADX WARN: Removed duplicated region for block: B:277:0x0736  */
            /* JADX WARN: Removed duplicated region for block: B:278:0x0738 A[PHI: r14
              0x0738: PHI (r14v6 java.lang.Object) = (r14v0 java.lang.Object), (r14v9 java.lang.Object) binds: [B:205:0x056e, B:197:0x04d9] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final <T> T getValue(java.lang.String r17, T r18, boolean r19) {
                /*
                    Method dump skipped, instructions count: 1862
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C595530NHg.getValue(java.lang.String, java.lang.Object, boolean):java.lang.Object");
            }
        });
        new ECPhotoSearchServiceProviderImpl();
        Object orNull = ServiceManagerExt.getOrNull((KClass<Object>) Reflection.getOrCreateKotlinClass(IECPhotoSearchService.class));
        if (orNull != null) {
            ECSdk.LJ(IECPhotoSearchService.class, orNull);
        }
        ECSdk.LJ(IFpsMonitorService.class, new IFpsMonitorService() { // from class: X.0tk3
            @Override // com.bytedance.android.ec.host.api.opt.IFpsMonitorService
            public final void start(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                FpsMonitorFactory.Companion.create(scene).start();
            }

            @Override // com.bytedance.android.ec.host.api.opt.IFpsMonitorService
            public final void stop(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                FpsMonitorFactory.Companion.create(scene).stop();
            }

            @Override // com.bytedance.android.ec.host.api.opt.IFpsMonitorService
            public final void setWindow(String scene, Window window) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(window, "window");
                FpsMonitorFactory.Companion.create(scene).LLI(window);
            }

            @Override // com.bytedance.android.ec.host.api.opt.IFpsMonitorService
            public final void startRecyclerView(String scene, RecyclerView recyclerView) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                FpsMonitorFactory.Companion.create(scene).startRecyclerView(recyclerView);
            }

            @Override // com.bytedance.android.ec.host.api.opt.IFpsMonitorService
            public final void LIZ(Object obj, String scene, String key) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(key, "key");
                FpsMonitorFactory.Companion.create(scene).LIZ(obj, key);
            }
        });
        this.iacConfig.getInternal();
        ECSdk.LJ(InterfaceC594300NCn.class, new InterfaceC594300NCn() { // from class: X.1DPw
        });
        SliceInitService sliceInitService = SliceInitService.INSTANCE;
        sliceInitService.initSlice();
        ECSdk.LJ(ISliceInitService.class, sliceInitService);
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public boolean getHandleBackToOtherAppIfNeed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return SearchBackServiceImpl.LIZJ().LIZ(activity);
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public void openSystemSettingPage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FactoryPermissionUtils.openSettingActivity(context);
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public void postCommentEvent(String str) {
        if (str != null && str.length() > 0) {
            EventBusWrapper.post(new C318790CUw(str));
        }
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IUploadMediaFileAbility getIECUploadMediaFileAbility(IECSendJsEventCallBack sendJsEventEmitter) {
        Intrinsics.checkNotNullParameter(sendJsEventEmitter, "sendJsEventEmitter");
        if (this.uploadMediaFileAbility == null) {
            this.uploadMediaFileAbility = new C526690KeO(sendJsEventEmitter);
        }
        IUploadMediaFileAbility iUploadMediaFileAbility = this.uploadMediaFileAbility;
        if (iUploadMediaFileAbility == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadMediaFileAbility");
            iUploadMediaFileAbility = null;
        }
        iUploadMediaFileAbility.updateSendJsEventEmitter(sendJsEventEmitter);
        IUploadMediaFileAbility iUploadMediaFileAbility2 = this.uploadMediaFileAbility;
        if (iUploadMediaFileAbility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadMediaFileAbility");
            return null;
        }
        return iUploadMediaFileAbility2;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IUploadMultiFileAbility getIECUploadMultiFileAbility(IECSendJsEventCallBack sendJsEventEmitter) {
        Intrinsics.checkNotNullParameter(sendJsEventEmitter, "sendJsEventEmitter");
        if (this.uploadMultiFileAbility == null) {
            this.uploadMultiFileAbility = new C536980Kuz(sendJsEventEmitter);
        }
        IUploadMultiFileAbility iUploadMultiFileAbility = this.uploadMultiFileAbility;
        if (iUploadMultiFileAbility == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadMultiFileAbility");
            iUploadMultiFileAbility = null;
        }
        iUploadMultiFileAbility.updateSendJsEventEmitter(sendJsEventEmitter);
        IUploadMultiFileAbility iUploadMultiFileAbility2 = this.uploadMultiFileAbility;
        if (iUploadMultiFileAbility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadMultiFileAbility");
            return null;
        }
        return iUploadMultiFileAbility2;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IUploadMultiFileWithProgressAbility getIECUploadMultiFileWithProgressAbility(IECSendJsEventCallBack sendJsEventEmitter) {
        Intrinsics.checkNotNullParameter(sendJsEventEmitter, "sendJsEventEmitter");
        if (this.uploadMultiFileWithProgressAbility == null) {
            this.uploadMultiFileWithProgressAbility = new HostUploadMultiFileWithProgressAbility(sendJsEventEmitter);
        }
        IUploadMultiFileWithProgressAbility iUploadMultiFileWithProgressAbility = this.uploadMultiFileWithProgressAbility;
        if (iUploadMultiFileWithProgressAbility == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadMultiFileWithProgressAbility");
            iUploadMultiFileWithProgressAbility = null;
        }
        iUploadMultiFileWithProgressAbility.updateSendJsEventEmitter(sendJsEventEmitter);
        IUploadMultiFileWithProgressAbility iUploadMultiFileWithProgressAbility2 = this.uploadMultiFileWithProgressAbility;
        if (iUploadMultiFileWithProgressAbility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadMultiFileWithProgressAbility");
            return null;
        }
        return iUploadMultiFileWithProgressAbility2;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public IUploadFileAbility getUploadFileAbility(IECSendJsEventCallBack sendJsEventEmitter) {
        Intrinsics.checkNotNullParameter(sendJsEventEmitter, "sendJsEventEmitter");
        if (this.uploadFileAbility == null) {
            this.uploadFileAbility = new HostUploadFileAbility(sendJsEventEmitter);
        }
        IUploadFileAbility iUploadFileAbility = this.uploadFileAbility;
        if (iUploadFileAbility == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadFileAbility");
            iUploadFileAbility = null;
        }
        iUploadFileAbility.updateSendJsEventEmitter(sendJsEventEmitter);
        IUploadFileAbility iUploadFileAbility2 = this.uploadFileAbility;
        if (iUploadFileAbility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadFileAbility");
            return null;
        }
        return iUploadFileAbility2;
    }

    @Override // com.bytedance.android.ec.host.api.service.IECHostService
    public Typeface getDouyinTextFont(Context context, String fontName) {
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        if (context == null) {
            return Typeface.DEFAULT;
        }
        Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(context, fontName, "dux_typeface");
        if (fontSync == null) {
            return Typeface.DEFAULT;
        }
        return fontSync;
    }
}
