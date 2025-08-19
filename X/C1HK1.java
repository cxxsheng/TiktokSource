package X;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.UserInfoFlavor;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpBindPhoneNumberCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpGetMaskedPhoneAuthTokenCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpGetMaskedPhoneCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLogoutCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.TelecomCarrierService;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.view.BdpTransferActivity;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.UserService_extension;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1HK1, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HK1 implements BdpAccountService {
    public final BdpBpeaDeviceInfoService a = (BdpBpeaDeviceInfoService) BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
    public final String b = "https://aweme.snssdk.com";
    public final List<BdpLogoutCallback> c;
    public boolean d;
    public final C2306881FBj e;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService
    public final String getCurrentCarrier() {
        return ((TelecomCarrierService) AccountProxyService.get().carrierService()).LIZIZ();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService
    public final String getLoginCookie() {
        return this.a.getCookie(CookieManager.getInstance(), this.b, "bpea-awemeBDP_accountServiceImpl_getLoginCookie");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService
    public final String getXTTToken() {
        String strLJFF = TTTokenManager.LJFF();
        BdpLogger.d("miniapp-x-tt-token", strLJFF);
        return strLJFF;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1FBj] */
    public C1HK1() {
        new BdpUserInfo();
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "BdpAccountServiceImpl_<init>_mHandler");
        this.c = new CopyOnWriteArrayList();
        this.d = false;
        this.e = new IAccountService.ILoginOrLogoutListener() { // from class: X.1FBj
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "BdpAccountServiceImpl";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z) {
                    if (i == 3 || i == 2) {
                        Iterator it = ((CopyOnWriteArrayList) this.a.c).iterator();
                        while (it.hasNext()) {
                            ((BdpLogoutCallback) it.next()).logout();
                        }
                    }
                }
            }
        };
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService
    public final String getDomainCookie(String str) {
        return this.a.getCookie(CookieManager.getInstance(), str, "bpea-awemeBDP_accountServiceImpl_getDomainCookie");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService
    public final void registerLogoutListener(BdpLogoutCallback bdpLogoutCallback) {
        if (!this.d) {
            AccountService.LIZLLL().addLoginOrLogoutListener(this.e);
            this.d = true;
        }
        ((CopyOnWriteArrayList) this.c).add(bdpLogoutCallback);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService
    public final void unRegisterLogoutListener(BdpLogoutCallback bdpLogoutCallback) {
        ((CopyOnWriteArrayList) this.c).remove(bdpLogoutCallback);
        if (this.d && ((CopyOnWriteArrayList) this.c).size() == 0) {
            AccountService.LIZLLL().removeLoginOrLogoutListener(this.e);
            this.d = false;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService
    public final BdpUserInfo getUserInfo(String str) {
        BdpUserInfo bdpUserInfo;
        try {
            bdpUserInfo = UserInfoFlavor.fromBundle(((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).getUserInfo(str));
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.ac.BdpAccountServiceImpl", "gusi", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("BdpAccountServiceImpl", e);
            bdpUserInfo = null;
        }
        if (DebugUtil.DEBUG) {
            BdpLogger.d("BdpAccountServiceImpl", "userInfo: ", bdpUserInfo, "stack: ", Log.getStackTraceString(new Throwable()));
        }
        if (bdpUserInfo == null) {
            bdpUserInfo = new BdpUserInfo();
        }
        if (bdpUserInfo.isLogin && TextUtils.isEmpty(bdpUserInfo.sessionId)) {
            BdpLogger.e("BdpAccountServiceImpl", "login but sessionId is empty, host login cookie:", getLoginCookie());
        }
        return bdpUserInfo;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService
    public final String getUserUniqueId(String str) {
        User curUser;
        String uniqueId;
        String shortId;
        try {
            curUser = UserService_extension.getCurUser(AccountService.LIZLLL().userService(), new OfgAppIdToken(ClientKey.MicroApp, str));
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.ac.BdpAccountServiceImpl", "gusuni3id", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getUserUniqueId:UserService#getCurUser occurred ofg exception! err= ");
            sb.append(e);
            BdpLogger.i("BdpAccountServiceImpl", StringBuilderCache.release(sb));
            curUser = null;
        }
        if (curUser != null) {
            uniqueId = curUser.getUniqueId();
            shortId = curUser.getShortId();
        } else {
            uniqueId = "";
            shortId = "";
        }
        if (!TextUtils.isEmpty(uniqueId)) {
            return uniqueId;
        }
        return shortId;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService
    public final boolean bindPhoneNumber(Activity activity, final BdpBindPhoneNumberCallback bdpBindPhoneNumberCallback) {
        if (activity == null) {
            bdpBindPhoneNumberCallback.onFail();
        }
        BdpTransferActivity.W3(activity, new Intent(), 0, new BdpActivityResultRequest.Callback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.view.b
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i, int i2, Intent intent) {
                BdpBindPhoneNumberCallback bdpBindPhoneNumberCallback2 = bdpBindPhoneNumberCallback;
                if (bdpBindPhoneNumberCallback2 != null) {
                    if (i2 == 0) {
                        bdpBindPhoneNumberCallback2.onSuccess();
                    } else {
                        bdpBindPhoneNumberCallback2.onFail();
                    }
                }
            }
        });
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService
    public final void getMaskedPhone(String str, final BdpGetMaskedPhoneCallback bdpGetMaskedPhoneCallback) {
        try {
            UserService_extension.getMaskedPhoneInfo(AccountProxyService.get().carrierService(), new InterfaceC2358681HEp() { // from class: X.1HK3
                @Override // X.InterfaceC2358681HEp
                public final void onResult(String str2, String str3, String str4) {
                    BdpGetMaskedPhoneCallback bdpGetMaskedPhoneCallback2 = bdpGetMaskedPhoneCallback;
                    if (bdpGetMaskedPhoneCallback2 != null) {
                        if (TextUtils.equals("0", str3)) {
                            bdpGetMaskedPhoneCallback2.onSuccess(str2);
                        } else {
                            bdpGetMaskedPhoneCallback2.onFail(str4);
                        }
                    }
                }
            }, new OfgAppIdToken(ClientKey.MicroApp, str));
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.ac.BdpAccountServiceImpl", "getMaskedPhone", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            BdpLogger.e("BdpAccountServiceImpl", e);
            bdpGetMaskedPhoneCallback.onFail("permission denied");
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService
    public final void getMaskedPhoneAuthToken(String str, final BdpGetMaskedPhoneAuthTokenCallback bdpGetMaskedPhoneAuthTokenCallback) {
        try {
            UserService_extension.getAuthToken(AccountProxyService.get().carrierService(), new InterfaceC2358611HEi() { // from class: X.1HK5
                @Override // X.InterfaceC2358611HEi
                public final void onResult(String str2, String str3, String str4, String str5, String str6) {
                    BdpGetMaskedPhoneAuthTokenCallback bdpGetMaskedPhoneAuthTokenCallback2 = bdpGetMaskedPhoneAuthTokenCallback;
                    if (bdpGetMaskedPhoneAuthTokenCallback2 != null) {
                        if (TextUtils.equals("0", str5)) {
                            bdpGetMaskedPhoneAuthTokenCallback2.onSuccess(str2, str3);
                        } else {
                            bdpGetMaskedPhoneAuthTokenCallback2.onFail(str6);
                        }
                    }
                }
            }, new OfgAppIdToken(ClientKey.MicroApp, str));
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.ac.BdpAccountServiceImpl", "getMaskedPhoneAuthToken", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            BdpLogger.e("BdpAccountServiceImpl", e);
            bdpGetMaskedPhoneAuthTokenCallback.onFail("permission denied");
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService
    public final void updateDomainCookie(String str, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.a.setCookie(CookieManager.getInstance(), str, it.next(), "bpea-awemeBDP_accountServiceImpl_updateDomainCookie");
        }
        CookieManager.getInstance().flush();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService
    public final boolean login(Activity activity, HashMap<String, Object> map, final BdpLoginCallback bdpLoginCallback, final String str) {
        if (bdpLoginCallback == null) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("appId", str);
        BdpTransferActivity.W3(activity, intent, 3, new BdpActivityResultRequest.Callback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.view.h
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i, int i2, Intent intent2) {
                BdpLoginCallback bdpLoginCallback2 = bdpLoginCallback;
                String str2 = str;
                if (i2 == 0) {
                    if (intent2 != null && GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent2, "data") != null) {
                        bdpLoginCallback2.onSuccess(UserInfoFlavor.fromBundle(GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent2, "data")));
                        return;
                    } else {
                        BdpLogger.e("BdpTransferActivity", "login success, but data is null");
                        bdpLoginCallback2.onSuccess(((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo(str2));
                        return;
                    }
                }
                if (i2 == 1) {
                    bdpLoginCallback2.onCancel("", "");
                } else {
                    if (i != 2) {
                        return;
                    }
                    bdpLoginCallback2.onFail("", intent2.getStringExtra(BgAudioManagerClient.API_CALLBACK_ERRMSG));
                }
            }
        });
        return true;
    }
}
