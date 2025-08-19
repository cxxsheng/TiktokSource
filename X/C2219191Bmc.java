package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.livehostapi.business.IHostOCRApiProxy;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cert.preload.CertPreloadServiceImpl;
import com.ss.android.ugc.aweme.cert_api.AwemeCertProxy;
import com.ss.android.ugc.aweme.cert_api.CertService;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.cert_api.preload.CertPreloadService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.livehostimpl.compliance.HandleChildCertificationResult;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.1Bmc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219191Bmc implements IHostOCRApiProxy {
    public boolean a = true;

    public static void LIZIZ() {
        AwemeCertProxy awemeCertProxy = AwemeCertProxy.INSTANCE;
        if (awemeCertProxy.getCert() == null) {
            awemeCertProxy.tryLoadCertPlugin();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy, X.InterfaceC1416170mqa
    public final boolean isSDKReady() {
        String str;
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin == null) {
            return false;
        }
        if (AppContextManager.INSTANCE.isDouyinLite()) {
            str = "m.l.cert_plugin";
        } else {
            str = "com.ss.android.ugc.aweme.cert_plugin";
        }
        if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled(str)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy
    public final void enableBoe(boolean z) {
        LIZIZ();
        IAwemeCert cert = AwemeCertProxy.INSTANCE.getCert();
        if (cert != null) {
            cert.enableBoe(z);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy
    public final void setTheme(HashMap<String, Object> map) {
        LIZIZ();
        IAwemeCert cert = AwemeCertProxy.INSTANCE.getCert();
        if (cert != null) {
            cert.setTheme(map);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy
    public final Intent getTakeOCRPhotoIntent(Activity activity, String str) {
        LIZIZ();
        IAwemeCert cert = AwemeCertProxy.INSTANCE.getCert();
        if (cert != null) {
            return cert.getTakeOCRPhotoIntent(activity, str);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy
    public final void keepUriPhoto(Context context, String str, Uri uri) {
        LIZIZ();
        IAwemeCert cert = AwemeCertProxy.INSTANCE.getCert();
        if (cert != null) {
            cert.keepUriPhoto(context, str, uri);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy
    public final void startBytedCert(final Activity activity, HashMap<String, String> map, final InterfaceC1416750mrW interfaceC1416750mrW) {
        CertService certServiceLJII = CertServiceImpl.LJII();
        Objects.requireNonNull(interfaceC1416750mrW);
        certServiceLJII.LJFF(activity, map, new IAwemeCert.H5CallbackProxy() { // from class: X.0mrZ
            @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.H5CallbackProxy
            public final void onH5Close(JSONObject jSONObject) {
                interfaceC1416750mrW.onH5Close(jSONObject);
            }
        }, new IAwemeCert.IWebEventCallbackProxy() { // from class: X.18B5
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IWebEventCallbackProxy
            public final void onWebEvent(String str, JSONObject jSONObject) {
                C2219191Bmc c2219191Bmc = this.LIZ;
                Activity activity2 = activity;
                c2219191Bmc.getClass();
                if (str == null || jSONObject == null) {
                    return;
                }
                switch (str.hashCode()) {
                    case -714710580:
                        if (str.equals("setNativeItem")) {
                            String strOptString = jSONObject.optString("key");
                            String strOptString2 = jSONObject.optString("value");
                            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                C807920Vfv.LIZ.LIZIZ(strOptString, strOptString2);
                                break;
                            }
                        }
                        break;
                    case -504772615:
                        if (str.equals("openPage")) {
                            SmartRouter.buildRoute(activity2, jSONObject.optString("url")).open();
                            break;
                        }
                        break;
                    case 1447057073:
                        if (str.equals("syncCertificationStatus")) {
                            if (jSONObject.optInt("result") == 1 && TextUtils.equals(jSONObject.optString("enter_from"), "guardian_verify_layer_exit")) {
                                EventBusWrapper.post(new C18BD());
                            }
                            if (jSONObject.optInt("result") == 1 && (TextUtils.equals(jSONObject.optString("enter_from"), "edit_birthday_guardian_verify") || TextUtils.equals(jSONObject.optString("enter_from"), "verify_layer"))) {
                                C819510Vyc c819510Vyc = new C819510Vyc();
                                c819510Vyc.LIZ = "child".equals(jSONObject.optString("age_type"));
                                EventBusWrapper.post(c819510Vyc);
                            }
                            if (jSONObject.optInt("result") == 1 && "child".equals(jSONObject.optString("age_type"))) {
                                HandleChildCertificationResult.LIZ(activity2);
                            }
                            AccountProxyService.userService().queryUser("LiveHostAction_handleAwemeMethod");
                            LiveHostOuterService.LJ().LJJJZ();
                            if (TextUtils.equals(jSONObject.optString("enter_from"), "open_authorize")) {
                                EventBusWrapper.post(new C18BE(jSONObject.optInt("type"), jSONObject.optInt("result")));
                                break;
                            } else if (jSONObject.optInt("type") == 1 && jSONObject.optInt("result") == 1) {
                                String strOptString3 = jSONObject.optString("enter_from");
                                LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
                                if (TextUtils.equals(strOptString3, "live_take") || TextUtils.equals(strOptString3, "e_commerce_live") || TextUtils.equals(strOptString3, "risk_live_take")) {
                                    C1420630mxm c1420630mxm = new C1420630mxm(0);
                                    if (TextUtils.equals(strOptString3, "e_commerce_live") || TextUtils.equals(strOptString3, "risk_live_take")) {
                                        c1420630mxm.LIZIZ = false;
                                    }
                                    EventBusWrapper.post(c1420630mxm);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy, X.InterfaceC1416170mqa
    public final void tryPreload(Context context, boolean z, final InterfaceC2219301Bmn interfaceC2219301Bmn) {
        if (isSDKReady()) {
            this.a = false;
            if (interfaceC2219301Bmn != null) {
                interfaceC2219301Bmn.w(isSDKReady());
                return;
            }
        }
        CertPreloadService certPreloadServiceLJFF = CertPreloadServiceImpl.LJFF();
        if (this.a && certPreloadServiceLJFF != null && certPreloadServiceLJFF.LIZ()) {
            certPreloadServiceLJFF.LIZLLL(context, z, new InterfaceC2219371Bmu() { // from class: X.1Bmh
                @Override // X.InterfaceC2219371Bmu
                public final void onFinish(boolean z2, boolean z3) {
                    C2219191Bmc c2219191Bmc = this.LIZIZ;
                    c2219191Bmc.a = false;
                    InterfaceC2219301Bmn interfaceC2219301Bmn2 = interfaceC2219301Bmn;
                    if (interfaceC2219301Bmn2 != null) {
                        interfaceC2219301Bmn2.w(c2219191Bmc.isSDKReady());
                    }
                }
            });
        } else if (interfaceC2219301Bmn != null) {
            interfaceC2219301Bmn.w(isSDKReady());
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy
    public final boolean startTakeOCRPhoto(Activity activity, String str, int i, final IHostOCRApiProxy.PermissionCallbackProxy permissionCallbackProxy) {
        LIZIZ();
        IAwemeCert cert = AwemeCertProxy.INSTANCE.getCert();
        if (cert != null) {
            Objects.requireNonNull(permissionCallbackProxy);
            cert.startTakeOCRPhoto(activity, str, i, new IAwemeCert.PermissionCallbackProxy() { // from class: X.1Bml
                @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.PermissionCallbackProxy
                public final void onRequest(boolean z) {
                    permissionCallbackProxy.onRequest(z);
                }
            });
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy
    public final JSONObject convertOCRData(Context context, int i, String str, int i2, int i3) {
        LIZIZ();
        IAwemeCert cert = AwemeCertProxy.INSTANCE.getCert();
        if (cert != null) {
            return cert.convertOCRData(context, i, str, i2, i3);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy
    public final void doOCRDetect(Context context, String str, int i, HashMap<String, String> map, final InterfaceC1416620mrJ interfaceC1416620mrJ) {
        LIZIZ();
        IAwemeCert cert = AwemeCertProxy.INSTANCE.getCert();
        if (cert != null) {
            Objects.requireNonNull(interfaceC1416620mrJ);
            cert.doOCRDetect(context, str, i, map, new IAwemeCert.OCRProxyCallback() { // from class: X.0mrX
                @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.OCRProxyCallback
                public final void onDetectOCRFinish(int i2, int i3, String str2, JSONObject jSONObject) {
                    interfaceC1416620mrJ.onDetectOCRFinish(i2, i3, str2, jSONObject);
                }
            });
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy
    public final void startFaceLiveness(Context context, HashMap<String, String> map, String str, String str2, InterfaceC1416040mqN interfaceC1416040mqN) {
        LIZIZ();
        IAwemeCert cert = AwemeCertProxy.INSTANCE.getCert();
        if (cert != null) {
            Objects.requireNonNull(interfaceC1416040mqN);
            cert.startFaceLiveness(context, map, str, str2, new C1420520mxb(interfaceC1416040mqN));
        } else {
            interfaceC1416040mqN.onDetectFaceLiveFinish(false, -9999, -9999, "IAwemeCert is null", "", null);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy
    public final void startFaceLiveness(Context context, Drawable drawable, Drawable drawable2, HashMap<String, String> map, final IHostOCRApiProxy.ICertDialogDependProxy iCertDialogDependProxy, InterfaceC1416040mqN interfaceC1416040mqN) {
        HashMap<String, String> map2 = map;
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        IAwemeCert.FaceLivenessParams faceLivenessParams = new IAwemeCert.FaceLivenessParams(map2, drawable, drawable2, new IAwemeCert.ICertDialogDependProxy() { // from class: X.1Bmj
            @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertDialogDependProxy
            public final boolean showDialog(IAwemeCert.FaceDetectDialogParams faceDetectDialogParams) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertDialogDependProxy
            public final IAwemeCert.ICertLoadingDialogProxy showloading(Context context2, String str) {
                IHostOCRApiProxy.ICertDialogDependProxy iCertDialogDependProxy2 = iCertDialogDependProxy;
                if (iCertDialogDependProxy2 == null) {
                    return null;
                }
                final IHostOCRApiProxy.ICertLoadingDialogProxy iCertLoadingDialogProxyShowloading = iCertDialogDependProxy2.showloading(context2, str);
                return new IAwemeCert.ICertLoadingDialogProxy() { // from class: X.1Bmm
                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertLoadingDialogProxy
                    public final void dismiss() {
                        IHostOCRApiProxy.ICertLoadingDialogProxy iCertLoadingDialogProxy = iCertLoadingDialogProxyShowloading;
                        if (iCertLoadingDialogProxy != null) {
                            iCertLoadingDialogProxy.dismiss();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertLoadingDialogProxy
                    public final void show() {
                        IHostOCRApiProxy.ICertLoadingDialogProxy iCertLoadingDialogProxy = iCertLoadingDialogProxyShowloading;
                        if (iCertLoadingDialogProxy != null) {
                            iCertLoadingDialogProxy.show();
                        }
                    }
                };
            }
        }, null, null, true);
        CertService certServiceLJII = CertServiceImpl.LJII();
        Objects.requireNonNull(interfaceC1416040mqN);
        certServiceLJII.LIZLLL(context, faceLivenessParams, new C1420520mxb(interfaceC1416040mqN), null);
    }
}
