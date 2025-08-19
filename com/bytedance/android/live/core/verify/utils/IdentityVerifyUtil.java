package com.bytedance.android.live.core.verify.utils;

import O.O;
import X.AbstractC212611182c;
import X.C0E5W;
import X.C0QEX;
import X.C1416030mqM;
import X.C1416110mqU;
import X.C1416130mqW;
import X.C1637570sbg;
import X.C1GJ7;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1407830md8;
import X.InterfaceC1408120mdb;
import X.InterfaceC1416170mqa;
import X.InterfaceC1416180mqb;
import X.InterfaceC1416960mrr;
import X.InterfaceC2219301Bmn;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.abtest.LiveClientABKeys;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.verify.api.ZhimaVerifyApi;
import com.bytedance.android.live.core.verify.monitor.RealNameFullMonitor;
import com.bytedance.android.live.core.verify.responbean.CertificationQuery;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import com.bytedance.android.live.core.verify.utils.IdentityVerifyUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostAliYunVerifyProxy;
import com.bytedance.android.livehostapi.business.IHostOCRApiProxy;
import com.bytedance.android.livehostapi.business.IHostOCRPreloadApiProxy;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class IdentityVerifyUtil {
    public static String LJI(int i) {
        return i == 0 ? "zhifubao" : i == 3 ? "aliyun" : i == 2 ? "self" : "";
    }

    public static String LIZJ() {
        String str = (String) C0QEX.LIZ(LiveClientABKeys.LIZ);
        InterfaceC1416170mqa interfaceC1416170mqaLJ = LJ();
        if (interfaceC1416170mqaLJ != null && interfaceC1416170mqaLJ.isSDKReady()) {
            return str;
        }
        return "zhima_app";
    }

    public static int LJFF() {
        String strLIZJ = LIZJ();
        strLIZJ.getClass();
        if (!strLIZJ.equals("self")) {
            if (!strLIZJ.equals("ali_cloud")) {
                return 0;
            }
            return 3;
        }
        return 2;
    }

    public static boolean LJIIIIZZ() {
        IHostAliYunVerifyProxy iHostAliYunVerifyProxy = (IHostAliYunVerifyProxy) ServiceManager.getService(IHostAliYunVerifyProxy.class);
        if (iHostAliYunVerifyProxy != null && iHostAliYunVerifyProxy.isSDKReady()) {
            return false;
        }
        return true;
    }

    public static boolean LJIILIIL() {
        IHostOCRPreloadApiProxy iHostOCRPreloadApiProxy = (IHostOCRPreloadApiProxy) ServiceManager.getService(IHostOCRPreloadApiProxy.class);
        if (iHostOCRPreloadApiProxy != null && iHostOCRPreloadApiProxy.supportTryPreload()) {
            return true;
        }
        return false;
    }

    public static InterfaceC1416170mqa LJ() {
        String str = (String) C0QEX.LIZ(LiveClientABKeys.LIZ);
        if (TextUtils.equals(str, "self")) {
            return (InterfaceC1416170mqa) ServiceManager.getService(IHostOCRApiProxy.class);
        }
        if (TextUtils.equals(str, "ali_cloud")) {
            return (InterfaceC1416170mqa) ServiceManager.getService(IHostAliYunVerifyProxy.class);
        }
        if (TextUtils.equals(str, "zhima")) {
            HashMap map = new HashMap();
            map.put("face_identify", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_zhima_sdk_wrong", map, new Object[0]);
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJII(android.app.Activity r13) {
        /*
            r5 = 1
            if (r13 != 0) goto L4
            return r5
        L4:
            android.content.pm.PackageManager r10 = r13.getPackageManager()
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r3.<init>(r0)
            java.lang.String r0 = "alipays://"
            android.net.Uri r0 = android.net.Uri.parse(r0)
            r3.setData(r0)
            r4 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r10)
            r1 = 0
            r2 = 64
            if (r0 != 0) goto L6c
            r0 = 2
            java.lang.Object[] r11 = new java.lang.Object[r0]
            r11[r1] = r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r11[r5] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r10, r11)
            if (r0 != 0) goto L6c
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r13.<init>(r1, r0)
            r0 = -882889491(0xffffffffcb602ced, float:-1.4691565E7)
            r13.setHashTokenValue(r0)
            r13.psm = r1
            r7 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r8 = "android/content/pm/PackageManager"
            java.lang.String r9 = "queryIntentActivities"
            java.lang.String r12 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L62:
            if (r0 == 0) goto L6b
            int r0 = r0.size()
            if (r0 == 0) goto L6b
            r5 = 0
        L6b:
            return r5
        L6c:
            java.util.List r0 = r10.queryIntentActivities(r3, r2)
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.verify.utils.IdentityVerifyUtil.LJII(android.app.Activity):boolean");
    }

    public static Map LIZIZ(int i, Context context) {
        String str;
        String metaInfos;
        HashMap map = new HashMap();
        map.put("certify_type", "0");
        int iAppId = ((IHostContext) ServiceManager.getService(IHostContext.class)).appId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(iAppId);
        sb.append("://");
        map.put("return_url", StringBuilderCache.release(sb));
        if (i != 2) {
            if (i != 3) {
                str = "alipay";
            } else {
                str = "alicloud";
            }
        } else {
            str = "byte";
        }
        map.put("verify_channel", str);
        if (context == null || i != 3 || LJIIIIZZ() || (metaInfos = ((IHostAliYunVerifyProxy) ServiceManager.getService(IHostAliYunVerifyProxy.class)).getMetaInfos(context)) == null) {
            metaInfos = "";
        }
        map.put("meta_info", metaInfos);
        if (i == 0 || i == 1) {
            map.put("zhima_type", String.valueOf(i));
        }
        return map;
    }

    public static void LIZLLL(Context context, boolean z, final InterfaceC1416180mqb interfaceC1416180mqb) {
        final String str = (String) C0QEX.LIZ(LiveClientABKeys.LIZ);
        InterfaceC1416170mqa interfaceC1416170mqaLJ = LJ();
        if (interfaceC1416170mqaLJ == null) {
            interfaceC1416180mqb.onFinish("zhima_app");
        } else if (interfaceC1416170mqaLJ.isSDKReady()) {
            interfaceC1416180mqb.onFinish(str);
        } else {
            interfaceC1416170mqaLJ.tryPreload(context, z, new InterfaceC2219301Bmn() { // from class: X.0mqY
                @Override // X.InterfaceC2219301Bmn
                public final void w(boolean z2) {
                    if (z2) {
                        interfaceC1416180mqb.onFinish(str);
                    } else {
                        interfaceC1416180mqb.onFinish("zhima_app");
                    }
                }
            });
        }
    }

    public static void LJIIJ(int i, String str, String str2, Bundle bundle) {
        HashMap map = new HashMap();
        if (bundle != null) {
            for (String str3 : bundle.keySet()) {
                map.put(str3, bundle.getString(str3, ""));
            }
        }
        map.put("enter_from", str);
        if (TextUtils.isEmpty((CharSequence) map.get("verify_type"))) {
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LIZLLL("VerifyUtils", "logForVerifiedSdkStart verify_type is null ");
            map.put("verify_type", "realname");
        }
        map.put("verified_confirm_page_source", LJI(i));
        map.put("cert_type", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_verified_sdk_start", map, new Object[0]);
    }

    public static void LJIIJJI(String str, Bundle bundle, String str2, int i, int i2) {
        HashMap map = new HashMap();
        String str3 = "";
        if (bundle != null) {
            for (String str4 : bundle.keySet()) {
                map.put(str4, bundle.getString(str4, ""));
            }
        }
        map.put("result", str2);
        map.put("enter_from", str);
        if (TextUtils.isEmpty((CharSequence) map.get("verify_type"))) {
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LIZLLL("VerifyUtils", "logQueryResult verify_type is null ");
            map.put("verify_type", "realname");
        }
        if (i == 0) {
            str3 = "app";
        }
        map.put("zhifubao_type", str3);
        map.put("verified_confirm_page_source", LJI(i));
        map.put("cert_type", String.valueOf(i2));
        if ("recharge".equals(str)) {
            C2359291HGy.LIZLLL().sendLog("livesdk_user_identification_result", map, C274780Aj3.class, Room.class);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_zhima_page_confirm", map, C274780Aj3.class, Room.class);
    }

    public static void LJIIIZ(String str, Bundle bundle, int i, String str2, boolean z, int i2, String str3) {
        String str4;
        HashMap map = new HashMap();
        if (bundle != null) {
            for (String str5 : bundle.keySet()) {
                map.put(str5, bundle.getString(str5, ""));
            }
        }
        map.put("enter_from", str);
        if (TextUtils.isEmpty((CharSequence) map.get("verify_type"))) {
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LIZLLL("VerifyUtils", "logForVerifiedSdkStart verify_type is null ");
            map.put("verify_type", "realname");
        }
        if (!TextUtils.isEmpty(str3)) {
            map.put("fail_reason", str3);
        }
        if (z) {
            str4 = "success";
        } else {
            str4 = "fail";
        }
        map.put("result", str4);
        map.put("error_code", String.valueOf(i2));
        map.put("verified_confirm_page_source", LJI(i));
        map.put("cert_type", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_verified_sdk_result", map, new Object[0]);
    }

    public static void LJIILJJIL(Activity activity, Bundle bundle, CertificationSubmit certificationSubmit, InterfaceC1407830md8 interfaceC1407830md8, InterfaceC1408120mdb interfaceC1408120mdb, String str, String str2, boolean z) {
        if (LJIILIIL()) {
            final C1416130mqW c1416130mqW = new C1416130mqW(activity, bundle, certificationSubmit, interfaceC1407830md8, interfaceC1408120mdb, str, str2, z);
            LIZLLL(activity, false, new InterfaceC1416180mqb() { // from class: X.0mqV
                @Override // X.InterfaceC1416180mqb
                public final void onFinish(String str3) {
                    int i;
                    String strLIZJ = IdentityVerifyUtil.LIZJ();
                    strLIZJ.getClass();
                    if (!strLIZJ.equals("self")) {
                        if (!strLIZJ.equals("ali_cloud")) {
                            i = 0;
                        } else {
                            i = 3;
                        }
                    } else {
                        i = 2;
                    }
                    C1416130mqW c1416130mqW2 = (C1416130mqW) c1416130mqW;
                    IdentityVerifyUtil.LJIILL(c1416130mqW2.LIZ, c1416130mqW2.LIZIZ, c1416130mqW2.LIZJ, c1416130mqW2.LIZLLL, i, c1416130mqW2.LJ, true, c1416130mqW2.LJFF, c1416130mqW2.LJI, false, c1416130mqW2.LJII);
                }
            });
        } else {
            LJIILL(activity, certificationSubmit, str, bundle, LJFF(), str2, true, interfaceC1408120mdb, interfaceC1407830md8, false, z);
        }
    }

    public static void LJIIL(Activity activity, CertificationSubmit certificationSubmit, String str, Bundle bundle, boolean z, int i, InterfaceC1408120mdb interfaceC1408120mdb, boolean z2) throws JSONException {
        if (certificationSubmit != null && activity != null) {
            if (i == 0 && LJII(activity)) {
                HashMap map = new HashMap();
                map.put("status", -1);
                map.put("msg", "未安装支付宝");
                RealNameFullMonitor.LIZIZ(str, false, z, -1, "未安装支付宝", 0, certificationSubmit);
                LIZ(activity, certificationSubmit, str, bundle, z, i, map, interfaceC1408120mdb, z2);
                return;
            }
            int i2 = certificationSubmit.certType;
            HashMap map2 = new HashMap();
            String strC = "";
            if (bundle != null) {
                for (String str2 : bundle.keySet()) {
                    map2.put(str2, bundle.getString(str2, ""));
                }
            }
            map2.put("enter_from", str);
            if (TextUtils.isEmpty((CharSequence) map2.get("verify_type"))) {
                LiveTraceLogger.inst();
                AbstractC212611182c.LIZLLL("VerifyUtils", "logForStartVerify verify_type is null ");
                map2.put("verify_type", "realname");
            }
            if (i != 0) {
                if (i == 3) {
                    map2.put("verified_confirm_page_source", "aliyun");
                }
            } else {
                map2.put("zhifubao_type", "app");
            }
            map2.put("cert_type", String.valueOf(i2));
            C2359291HGy.LIZLLL().sendLog("livesdk_zhima_page_start_verified", map2, C274780Aj3.class, Room.class);
            if (i == 3) {
                if (!TextUtils.isEmpty(certificationSubmit.certToken) && !LJIIIIZZ()) {
                    LJIIJ(3, str, String.valueOf(certificationSubmit.certType), bundle);
                    ((IHostAliYunVerifyProxy) ServiceManager.getService(IHostAliYunVerifyProxy.class)).verify(activity, certificationSubmit.certToken, false, new C1416030mqM(activity, bundle, certificationSubmit, interfaceC1408120mdb, str, z2));
                    return;
                }
                return;
            }
            LJIIJ(0, str, String.valueOf(certificationSubmit.certType), bundle);
            C1416110mqU c1416110mqU = new C1416110mqU(activity, certificationSubmit, str, bundle, z, interfaceC1408120mdb, z2);
            Intent intent = new Intent("android.intent.action.VIEW");
            try {
                strC = O.C("alipays://platformapi/startapp?appId=20000067&url=", URLEncoder.encode(certificationSubmit.getUrl(), "UTF-8"));
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ver.ut.que17", "jutali1payapp", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            }
            intent.setData(Uri.parse(strC));
            Activity activity2 = c1416110mqU.a;
            if (activity2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, intent);
            }
            c1416110mqU.f = true;
            InterfaceC1416960mrr interfaceC1416960mrr = c1416110mqU.g;
            if (interfaceC1416960mrr != null) {
                interfaceC1416960mrr.putString("is_verify_processed", GsonProtectorUtils.toJson(C0E5W.LIZJ, c1416110mqU.d));
            }
        }
    }

    public static void LIZ(final Activity activity, final CertificationSubmit certificationSubmit, final String str, final Bundle bundle, final boolean z, final int i, final Map<String, Object> map, final InterfaceC1408120mdb interfaceC1408120mdb, final boolean z2) {
        String str2;
        Observable<C941030aUE<JsonObject>> observableQueryCertificationCommonResultForString;
        final boolean z3;
        final LiveLoadingDialog liveLoadingDialog;
        if (certificationSubmit != null && activity != null) {
            HashMap map2 = new HashMap();
            map2.put("zhima_token", certificationSubmit.zhimaToken);
            if ("recharge".equals(str)) {
                map2.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
            }
            map2.put("enter_from", str);
            map2.put("cert_token", certificationSubmit.certToken);
            if (i != 2) {
                if (i != 3) {
                    str2 = "alipay";
                } else {
                    str2 = "alicloud";
                }
            } else {
                str2 = "byte";
            }
            map2.put("verify_channel", str2);
            map2.put("cert_type", String.valueOf(certificationSubmit.certType));
            map2.put("children_cert_token", certificationSubmit.childrenCertToken);
            map2.put("youth_cert_scene", String.valueOf(certificationSubmit.youthCertScene));
            Map<String, String> map3 = certificationSubmit.apiRequestParams;
            if (map3 != null) {
                map2.putAll(map3);
            }
            if (!"recharge".equals(str) && !"first_withdraw".equals(str)) {
                map2.put("skip_record_verify", String.valueOf(z2));
                map2.put("transaction_id", certificationSubmit.transactionId);
                observableQueryCertificationCommonResultForString = ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).queryCertificationResultForString(map2);
                z3 = true;
            } else {
                observableQueryCertificationCommonResultForString = ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).queryCertificationCommonResultForString(map2);
                z3 = false;
            }
            final InterfaceC1416960mrr interfaceC1416960mrrLIZ = C1GJ7.LIZ("webcast_jsb_local_data");
            if (activity.isFinishing()) {
                liveLoadingDialog = null;
            } else {
                liveLoadingDialog = new LiveLoadingDialog(activity);
                liveLoadingDialog.setCancelable(false);
                liveLoadingDialog.setCanceledOnTouchOutside(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(liveLoadingDialog);
            }
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableQueryCertificationCommonResultForString.compose(new C945080aal());
            Consumer consumer = new Consumer() { // from class: X.0mq5
                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws JSONException {
                    int statusCode;
                    Map map4 = map;
                    Map<String, Object> map5 = map;
                    InterfaceC1416960mrr interfaceC1416960mrr = interfaceC1416960mrrLIZ;
                    Dialog dialog = liveLoadingDialog;
                    String str3 = str;
                    InterfaceC1408120mdb interfaceC1408120mdb2 = interfaceC1408120mdb;
                    Bundle bundle2 = bundle;
                    int i2 = i;
                    CertificationSubmit certificationSubmit2 = certificationSubmit;
                    boolean z4 = z3;
                    boolean z5 = z2;
                    Activity activity2 = activity;
                    boolean z6 = z;
                    C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                    T t2 = c1430760nE7.data;
                    if (t2 != 0) {
                        for (String str4 : ((JsonObject) t2).keySet()) {
                            map4.put(str4, C616702Ly.LIZ(((JsonObject) c1430760nE7.data).get(str4)));
                        }
                    }
                    CertificationQuery certificationQuery = (CertificationQuery) GsonProtectorUtils.fromJson(GsonHelper.get(), (JsonElement) c1430760nE7.data, CertificationQuery.class);
                    map5.put("live_status_code", Integer.valueOf(c1430760nE7.statusCode));
                    interfaceC1416960mrr.putString("is_verify_processed", "");
                    if (dialog != null && dialog.isShowing()) {
                        dialog.dismiss();
                    }
                    if (certificationQuery != null && certificationQuery.getPassed()) {
                        if (TextUtils.equals(str3, "recharge") || TextUtils.equals(str3, "first_withdraw")) {
                            ToastUtil.centerToast(R.string.__res_0x7f11b1ec);
                        }
                        if (interfaceC1408120mdb2 != null) {
                            interfaceC1408120mdb2.onVerify(true, map5);
                        }
                        IdentityVerifyUtil.LJIIJJI(str3, bundle2, "success", i2, certificationSubmit2.certType);
                        RealNameFullMonitor.LIZJ(z4, 0, i2, z5, activity2, certificationQuery, "");
                        if (i2 == 0) {
                            RealNameFullMonitor.LIZIZ(str3, true, z6, certificationQuery.getStatusCode(), "success", i2, certificationSubmit2);
                            return;
                        }
                        return;
                    }
                    IdentityVerifyUtil.LJIIJJI(str3, bundle2, "zhima_fail", i2, certificationSubmit2.certType);
                    if (interfaceC1408120mdb2 != null) {
                        interfaceC1408120mdb2.onVerify(false, map5);
                    }
                    if (TextUtils.equals(str3, "recharge") || TextUtils.equals(str3, "first_withdraw")) {
                        ToastUtil.centerToast(R.string.__res_0x7f11b1eb);
                    }
                    int statusCode2 = -1;
                    if (i2 == 0) {
                        if (certificationQuery != null) {
                            statusCode = certificationQuery.getStatusCode();
                        } else {
                            statusCode = -1;
                        }
                        RealNameFullMonitor.LIZIZ(str3, false, z6, statusCode, "fail", i2, certificationSubmit2);
                    }
                    if (certificationQuery != null) {
                        statusCode2 = certificationQuery.getStatusCode();
                    }
                    RealNameFullMonitor.LIZJ(z4, statusCode2, i2, z5, activity2, certificationQuery, "");
                }
            };
            final boolean z4 = z3;
            final LiveLoadingDialog liveLoadingDialog2 = liveLoadingDialog;
            observableCompose.subscribe(consumer, new Consumer() { // from class: X.0mq6
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws JSONException {
                    InterfaceC1416960mrr interfaceC1416960mrr = interfaceC1416960mrrLIZ;
                    String str3 = str;
                    Bundle bundle2 = bundle;
                    int i2 = i;
                    CertificationSubmit certificationSubmit2 = certificationSubmit;
                    boolean z5 = z;
                    boolean z6 = z4;
                    boolean z7 = z2;
                    Activity activity2 = activity;
                    Dialog dialog = liveLoadingDialog2;
                    InterfaceC1408120mdb interfaceC1408120mdb2 = interfaceC1408120mdb;
                    Map<String, Object> map4 = map;
                    Throwable th = (Throwable) obj;
                    String message = "";
                    interfaceC1416960mrr.putString("is_verify_processed", "");
                    IdentityVerifyUtil.LJIIJJI(str3, bundle2, "zhima_fail", i2, certificationSubmit2.certType);
                    if (th != null && th.getCause() != null && th.getMessage() != null) {
                        message = th.getCause().getMessage();
                    }
                    if (i2 == 0) {
                        RealNameFullMonitor.LIZIZ(str3, false, z5, -1, message, i2, certificationSubmit2);
                    }
                    RealNameFullMonitor.LIZJ(z6, 2, i2, z7, activity2, null, message);
                    if (dialog != null && dialog.isShowing()) {
                        dialog.dismiss();
                    }
                    if ((TextUtils.equals(str3, "youth_check") || TextUtils.equals(str3, "e_commerce_select")) && (th instanceof ApiServerException)) {
                        ((ApiServerException) th).setBlockNotice(true);
                    }
                    ExceptionUtils.handleException(activity2, th);
                    if (interfaceC1408120mdb2 != null) {
                        interfaceC1408120mdb2.onVerify(false, map4);
                    }
                }
            });
        }
    }

    public static void LJIILL(final Activity activity, final CertificationSubmit certificationSubmit, final String str, final Bundle bundle, final int i, final String str2, final boolean z, final InterfaceC1408120mdb interfaceC1408120mdb, final InterfaceC1407830md8 interfaceC1407830md8, final boolean z2, final boolean z3) {
        InterfaceC1416170mqa interfaceC1416170mqaLJ = LJ();
        if (interfaceC1416170mqaLJ != null) {
            interfaceC1416170mqaLJ.tryPreload(activity, false, new InterfaceC2219301Bmn() { // from class: X.0mqX
                @Override // X.InterfaceC2219301Bmn
                public final void w(boolean z4) throws JSONException {
                    IdentityVerifyUtil.LJIILLIIL(activity, certificationSubmit, str, bundle, i, str2, z, interfaceC1408120mdb, interfaceC1407830md8, z2, z3);
                }
            });
        } else {
            LJIILLIIL(activity, certificationSubmit, str, bundle, i, str2, z, interfaceC1408120mdb, interfaceC1407830md8, z2, z3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILLIIL(final android.app.Activity r13, com.bytedance.android.live.core.verify.responbean.CertificationSubmit r14, final java.lang.String r15, final android.os.Bundle r16, int r17, java.lang.String r18, boolean r19, final X.InterfaceC1408120mdb r20, X.InterfaceC1407830md8 r21, final boolean r22, boolean r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.verify.utils.IdentityVerifyUtil.LJIILLIIL(android.app.Activity, com.bytedance.android.live.core.verify.responbean.CertificationSubmit, java.lang.String, android.os.Bundle, int, java.lang.String, boolean, X.0mdb, X.0md8, boolean, boolean):void");
    }
}
