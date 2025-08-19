package X;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.serviceapi.hostimpl.facialverify.BdpFacialVerifyService;
import com.bytedance.bdp.serviceapi.hostimpl.facialverify.FaceLiveCallback;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cert.preload.CertPreloadServiceImpl;
import com.ss.android.ugc.aweme.cert_api.AwemeCertProxy;
import com.ss.android.ugc.aweme.cert_api.CertService;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0HTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445870HTq implements BdpFacialVerifyService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.facialverify.BdpFacialVerifyService
    public final void startFaceLive(final Activity context, final HashMap<String, String> dataMap, final FaceLiveCallback faceLiveCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BdpCustomFacialVerifyServiceImpl_startFaceLive_handler");
        transmitHandler.post(new Runnable() { // from class: X.1Bmf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String bytedCertVersionCode;
                String str = "";
                if (CertPreloadServiceImpl.LJFF().LIZ()) {
                    C445870HTq c445870HTq = this.a;
                    Activity activity = context;
                    HashMap<String, String> map = dataMap;
                    final FaceLiveCallback faceLiveCallback2 = faceLiveCallback;
                    c445870HTq.getClass();
                    if (TextUtils.isEmpty(map.get(Scene.SCENE_SERVICE))) {
                        map.put(Scene.SCENE_SERVICE, "microapp");
                    }
                    if (TextUtils.isEmpty(map.get("mode"))) {
                        map.put("mode", "0");
                    }
                    map.put("flow", "check_face_standalone");
                    map.put("use_new_api", "true");
                    String str2 = map.get("identity_code");
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = map.get("identity_name");
                    if (str3 != null) {
                        str = str3;
                    }
                    final CertService certServiceLJII = CertServiceImpl.LJII();
                    certServiceLJII.LJ(activity, str2, str, map, false, new IAwemeCert.FaceLiveProxyCallback() { // from class: X.1Bmi
                        @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.FaceLiveProxyCallback
                        public final void onDetectFaceLiveFinish(boolean z, int i, int i2, String str4, String str5, JSONObject jSONObject) {
                            FaceLiveCallback faceLiveCallback3 = faceLiveCallback2;
                            if (faceLiveCallback3 != null) {
                                faceLiveCallback3.onResult(i, str4, str5, certServiceLJII.getBytedCertVersionCode());
                            }
                        }
                    });
                    return;
                }
                final C445870HTq c445870HTq2 = this.a;
                Activity activity2 = context;
                HashMap<String, String> map2 = dataMap;
                final FaceLiveCallback faceLiveCallback3 = faceLiveCallback;
                c445870HTq2.getClass();
                AwemeCertProxy awemeCertProxy = AwemeCertProxy.INSTANCE;
                awemeCertProxy.tryLoadCertPlugin();
                IAwemeCert cert = awemeCertProxy.getCert();
                if (cert != null) {
                    if (TextUtils.isEmpty(map2.get(Scene.SCENE_SERVICE))) {
                        map2.put(Scene.SCENE_SERVICE, "microapp");
                    }
                    if (TextUtils.isEmpty(map2.get("mode"))) {
                        map2.put("mode", "0");
                    }
                    String str4 = map2.get("identity_code");
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = map2.get("identity_name");
                    if (str5 == null) {
                        str5 = "";
                    }
                    cert.startFaceLiveness(activity2, map2, str4, str5, new IAwemeCert.FaceLiveProxyCallback() { // from class: X.1Bmg
                        @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.FaceLiveProxyCallback
                        public final void onDetectFaceLiveFinish(boolean z, int i, int i2, String str6, String str7, JSONObject jSONObject) {
                            String bytedCertVersionCode2;
                            FaceLiveCallback faceLiveCallback4 = faceLiveCallback3;
                            if (faceLiveCallback4 != null) {
                                c445870HTq2.getClass();
                                AwemeCertProxy awemeCertProxy2 = AwemeCertProxy.INSTANCE;
                                awemeCertProxy2.tryLoadCertPlugin();
                                IAwemeCert cert2 = awemeCertProxy2.getCert();
                                if (cert2 == null || (bytedCertVersionCode2 = cert2.getBytedCertVersionCode()) == null) {
                                    bytedCertVersionCode2 = "";
                                }
                                faceLiveCallback4.onResult(i, str6, str7, bytedCertVersionCode2);
                            }
                        }
                    });
                    return;
                }
                if (faceLiveCallback3 == null) {
                    return;
                }
                awemeCertProxy.tryLoadCertPlugin();
                IAwemeCert cert2 = awemeCertProxy.getCert();
                if (cert2 == null || (bytedCertVersionCode = cert2.getBytedCertVersionCode()) == null) {
                    bytedCertVersionCode = "";
                }
                faceLiveCallback3.onResult(-10000, "plugin not installed", "", bytedCertVersionCode);
            }
        });
    }
}
