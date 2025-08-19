package X;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.facialverify.BdpFacialVerifyService;
import com.byted.mgl.merge.service.api.facialverify.FaceLiveCallback;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cert_api.CertService;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0HTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445860HTp implements BdpFacialVerifyService {
    @Override // com.byted.mgl.merge.service.api.facialverify.BdpFacialVerifyService
    public final void startFaceLive(final Activity context, final HashMap<String, String> dataMap, final FaceLiveCallback faceLiveCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BdpCustomFacialVerifyServiceImpl_startFaceLive_handler");
        transmitHandler.post(new Runnable() { // from class: X.0mxe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C445860HTp c445860HTp = this.a;
                Activity activity = context;
                HashMap<String, String> map = dataMap;
                final FaceLiveCallback faceLiveCallback2 = faceLiveCallback;
                c445860HTp.getClass();
                if (TextUtils.isEmpty(map.get(Scene.SCENE_SERVICE))) {
                    map.put(Scene.SCENE_SERVICE, "microapp");
                }
                if (TextUtils.isEmpty(map.get("mode"))) {
                    map.put("mode", "0");
                }
                if (TextUtils.isEmpty(map.get("flow"))) {
                    map.put("flow", "check_face_standalone");
                }
                String str = map.get("identity_code");
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                String str3 = map.get("identity_name");
                if (str3 != null) {
                    str2 = str3;
                }
                final CertService certServiceLJII = CertServiceImpl.LJII();
                certServiceLJII.LJ(activity, str2, str, map, false, new IAwemeCert.FaceLiveProxyCallback() { // from class: X.0mxf
                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.FaceLiveProxyCallback
                    public final void onDetectFaceLiveFinish(boolean z, int i, int i2, String str4, String str5, JSONObject jSONObject) {
                        FaceLiveCallback faceLiveCallback3 = faceLiveCallback2;
                        if (faceLiveCallback3 != null) {
                            faceLiveCallback3.onResult(i, str4, str5, certServiceLJII.getBytedCertVersionCode());
                        }
                    }
                });
            }
        });
    }
}
