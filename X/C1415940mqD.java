package X;

import Y.AConsumerS117S0100000_30;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.verify.api.IOcrVerifyApi;
import com.bytedance.android.live.core.verify.monitor.RealNameFullMonitor;
import com.bytedance.android.live.core.verify.utils.IdentityVerifyUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostOCRApiProxy;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS3S1311000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mqD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1415940mqD implements InterfaceC1416520mr9 {
    @Override // X.InterfaceC1416520mr9
    public final void LIZ(final C1415610mpg c1415610mpg) {
        if (!(c1415610mpg instanceof C1415970mqG)) {
            return;
        }
        C1415970mqG c1415970mqG = (C1415970mqG) c1415610mpg;
        InterfaceC1408120mdb interfaceC1408120mdb = c1415970mqG.LJIILLIIL;
        final IHostOCRApiProxy iHostOCRApiProxy = (IHostOCRApiProxy) ServiceManager.getService(IHostOCRApiProxy.class);
        final IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext == null) {
            interfaceC1408120mdb.onVerify(false, new HashMap());
            return;
        }
        if (iHostOCRApiProxy == null) {
            interfaceC1408120mdb.onVerify(false, new HashMap());
            return;
        }
        if (iHostOCRApiProxy.isSDKReady()) {
            LIZJ(c1415610mpg, iHostOCRApiProxy, iHostContext);
        } else if (IdentityVerifyUtil.LJIILIIL()) {
            iHostOCRApiProxy.tryPreload(c1415970mqG.LIZ, false, new InterfaceC2219301Bmn() { // from class: X.0mqE
                @Override // X.InterfaceC2219301Bmn
                public final void w(boolean z) {
                    this.LIZ.LIZJ(c1415610mpg, iHostOCRApiProxy, iHostContext);
                }
            });
        } else {
            LIZJ(c1415610mpg, iHostOCRApiProxy, iHostContext);
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [T, X.0mdb] */
    public final void LIZJ(final C1415610mpg c1415610mpg, IHostOCRApiProxy iHostOCRApiProxy, IHostContext iHostContext) {
        if (!(c1415610mpg instanceof C1415970mqG)) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1415970mqG c1415970mqG = (C1415970mqG) c1415610mpg;
        ?? r5 = c1415970mqG.LJIILLIIL;
        objectRef.element = r5;
        if (iHostOCRApiProxy != null && iHostContext != null) {
            HashMap<String, Object> map = new HashMap<>();
            if (C0DT6.LIZ()) {
                map.put("PROGRESS_BG_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF")));
                map.put("PROGRESS_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FE2C55")));
                map.put("TEXT_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")));
                map.put("SCREEN_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")));
            } else {
                map.put("PROGRESS_BG_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1E161823")));
                map.put("PROGRESS_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FE2C55")));
                map.put("TEXT_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF")));
                map.put("SCREEN_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")));
            }
            iHostOCRApiProxy.setTheme(map);
            HashMap<String, String> map2 = new HashMap<>();
            map2.put(Scene.SCENE_SERVICE, c1415970mqG.LIZIZ);
            map2.put("mode", c1415970mqG.LIZLLL);
            map2.put("ticket", c1415970mqG.LIZJ);
            Map<String, String> map3 = c1415970mqG.LJIIZILJ;
            if (map3 != null && !map3.isEmpty()) {
                map2.putAll(c1415970mqG.LJIIZILJ);
            }
            IdentityVerifyUtil.LJIIJ(2, c1415970mqG.LIZ(), c1415970mqG.LJIIJ, c1415970mqG.LJIILJJIL);
            if (c1415970mqG.LJIILIIL) {
                map2.put("liveness_type", "reflection");
            }
            iHostOCRApiProxy.startFaceLiveness(c1415970mqG.LIZ, map2, c1415970mqG.LJ, c1415970mqG.LJFF, new InterfaceC1416040mqN() { // from class: X.0mqC
                @Override // X.InterfaceC1416040mqN
                public final void onDetectFaceLiveFinish(boolean z, int i, int i2, String str, String str2, JSONObject jSONObject) throws JSONException {
                    int i3;
                    String str3 = str;
                    if (z) {
                        i3 = 0;
                    } else {
                        i3 = i;
                    }
                    String strLIZ = ((C1415970mqG) c1415610mpg).LIZ();
                    C1415970mqG c1415970mqG2 = (C1415970mqG) c1415610mpg;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("errorCode", i);
                    jSONObject2.put("serverCode", i2);
                    jSONObject2.put("errorMsg", str3);
                    JSONObject jSONObject3 = new JSONObject();
                    if (c1415970mqG2 != null) {
                        jSONObject3.put("enterFrom", c1415970mqG2.LIZ());
                        jSONObject3.put("isSkipRecordVerify", c1415970mqG2.LJIIIIZZ);
                        jSONObject3.put("certType", c1415970mqG2.LJIIJ);
                        jSONObject3.put("isChild", c1415970mqG2.LJI);
                        jSONObject3.put(Scene.SCENE_SERVICE, c1415970mqG2.LIZIZ);
                        jSONObject3.put("mode", c1415970mqG2.LIZLLL);
                    }
                    RealNameFullMonitor.LJ(i3, "ttlive_cert_ziyan_face", strLIZ, RealNameFullMonitor.LIZ(jSONObject3, jSONObject2));
                    if (jSONObject != null && !z && !TextUtils.isEmpty(str3)) {
                        jSONObject.put("errorMsg", str3);
                    }
                    String strLIZ2 = ((C1415970mqG) c1415610mpg).LIZ();
                    C1415970mqG c1415970mqG3 = (C1415970mqG) c1415610mpg;
                    IdentityVerifyUtil.LJIIIZ(strLIZ2, c1415970mqG3.LJIILJJIL, 2, c1415970mqG3.LJIIJ, z, i, str3);
                    C1415940mqD c1415940mqD = this;
                    Intrinsics.checkNotNull(str2);
                    InterfaceC1408120mdb element = objectRef.element;
                    Intrinsics.checkNotNullExpressionValue(element, "element");
                    InterfaceC1408120mdb interfaceC1408120mdb = element;
                    C1415970mqG c1415970mqG4 = (C1415970mqG) c1415610mpg;
                    boolean z2 = c1415970mqG4.LJI;
                    if (str3 == null) {
                        str3 = "";
                    }
                    c1415940mqD.getClass();
                    if (z2) {
                        ((IOcrVerifyApi) LiveClient.get().getService(IOcrVerifyApi.class)).queryPollingStatus("byte", str2, 1, c1415970mqG4.LIZ(), c1415970mqG4.LJIIIIZZ, c1415970mqG4.LJIIJ, c1415970mqG4.LJIIIZ, c1415970mqG4.LJIIJJI, c1415970mqG4.LJIIL, c1415970mqG4.LJIILL).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS3S1311000_30(c1415940mqD, i, str3, interfaceC1408120mdb, z2, c1415970mqG4, 0), 352), new AConsumerS117S0100000_30((Function1) new ALambdaS3S1311000_30(c1415940mqD, i, str3, interfaceC1408120mdb, z2, c1415970mqG4, 1), 352));
                    } else {
                        ((IOcrVerifyApi) LiveClient.get().getService(IOcrVerifyApi.class)).queryPollingStatus("byte", str2, c1415970mqG4.LIZ(), c1415970mqG4.LJIIIIZZ, c1415970mqG4.LJIIJ, c1415970mqG4.LJIIIZ, c1415970mqG4.LJIIJJI, c1415970mqG4.LJIIL, c1415970mqG4.LJIILL).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS3S1311000_30(c1415940mqD, i, str3, interfaceC1408120mdb, z2, c1415970mqG4, 2), 352), new AConsumerS117S0100000_30((Function1) new ALambdaS3S1311000_30(c1415940mqD, i, str3, interfaceC1408120mdb, z2, c1415970mqG4, 3), 352));
                    }
                }
            });
            return;
        }
        r5.onVerify(false, new HashMap());
    }

    public static void LIZLLL(int i, boolean z, int i2, C1415970mqG c1415970mqG, String str) throws JSONException {
        String value = RealNameFullMonitor.CertCategory.ZIYAN.getValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enterFrom", c1415970mqG.LIZ());
        jSONObject.put("isChild", z);
        jSONObject.put(Scene.SCENE_SERVICE, c1415970mqG.LIZIZ);
        jSONObject.put("mode", c1415970mqG.LIZLLL);
        jSONObject.put("errorCode", i2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("msg", str);
        RealNameFullMonitor.LJ(i, "ttlive_cert_server_query", value, RealNameFullMonitor.LIZ(jSONObject, jSONObject2));
    }

    public static HashMap LIZIZ(JsonObject jsonObject, int i, int i2, String str, boolean z, String str2) throws JSONException {
        HashMap map = new HashMap();
        map.put("isThrowable", Boolean.valueOf(z));
        map.put("msg", str2);
        map.put("live_status_code", Integer.valueOf(i));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", i2);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ver.str.ver.cer6", "cpen2par", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        map.put("sdk", jSONObject);
        if (jsonObject != null) {
            for (String str3 : jsonObject.keySet()) {
                map.put(str3, C616702Ly.LIZ(jsonObject.get(str3)));
            }
        }
        return map;
    }
}
