package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hms.support.api.entity.safetydetect.MaliciousAppsData;
import com.huawei.hms.support.api.entity.safetydetect.MaliciousAppsListResp;
import com.huawei.hms.support.api.entity.safetydetect.SysIntegrityRequest;
import com.huawei.hms.support.api.entity.safetydetect.SysIntegrityResp;
import com.huawei.hms.support.api.entity.safetydetect.WifiDetectResponse;
import com.huawei.hms.support.api.safetydetect.SafetyDetect;
import com.ss.android.ugc.aweme.ml.impl.manufacturer.HwSafetyDetectServiceImpl;
import com.ss.android.ugc.aweme.ml.impl.manufacturer.MiSafetyDetectServiceImpl;
import com.ss.android.ugc.aweme.ml.impl.manufacturer.VivoAntiFraudDetectServiceImpl;
import com.ss.android.ugc.aweme.ml.impl.manufacturer.VivoDeviceCreditServiceImpl;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12tt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19943812tt extends C19948612uf {
    public static final C19943812tt b = new C19943812tt();

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C13F8.b.LIZJ(config);
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        C13F8.b.LIZLLL(config, inputData);
    }

    @Override // X.C19948612uf
    public final Object LJFF(String featureName, JSONObject jSONObject) throws JSONException {
        String strOptString;
        String strOptString2;
        List<String> listSplit$default;
        boolean z;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        String strOptString3 = null;
        jSONObject = null;
        jSONObject = null;
        JSONObject jSONObject2 = null;
        if (Intrinsics.areEqual(featureName, "batch_feature")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDictFeature in featureName:");
            sb.append(featureName);
            sb.append(" types:");
            if (jSONObject != null) {
                strOptString = jSONObject.optString("type");
            } else {
                strOptString = null;
            }
            sb.append(strOptString);
            StringBuilderCache.release(sb);
            if (jSONObject != null && (strOptString2 = jSONObject.optString("type")) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strOptString2, new String[]{"|"}, false, 0, 6, (Object) null)) != null) {
                jSONObject2 = new JSONObject();
                for (String str : listSplit$default) {
                    if (str.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        JSONObject jSONObject3 = new JSONObject();
                        String strOptString4 = jSONObject.optString(str);
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        for (String str2 : StringsKt__StringsKt.split$default((CharSequence) strOptString4, new String[]{"|"}, false, 0, 6, (Object) null)) {
                            Object objLJIIJ = b.LJIIJ(str2, str, jSONObject);
                            if (objLJIIJ != null) {
                                try {
                                    jSONObject3.putOpt(str2, objLJIIJ);
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.fea.pro16.man2.man9", "gbatfea1", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            }
                        }
                        if (jSONObject3.length() > 0) {
                            try {
                                jSONObject2.putOpt(str, jSONObject3);
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ml.fea.pro16.man2.man9", "gbatfea1", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }
                    }
                }
            }
            return jSONObject2;
        }
        if (jSONObject != null) {
            strOptString3 = jSONObject.optString("type");
        }
        return LJIIJ(featureName, strOptString3, jSONObject);
    }

    public final Object LJIIJ(String str, String str2, JSONObject jSONObject) {
        Object objLJFF;
        Object objLJFF2;
        Object objLJFF3;
        Object objLJFF4;
        int i;
        if (str2 == null) {
            return null;
        }
        switch (str2.hashCode()) {
            case -1759679104:
                if (!str2.equals("hw_safety_detect") || (objLJFF = new C19948612uf() { // from class: X.0I6u
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    @Override // X.C19948612uf
                    public final Object LJFF(String featureName, JSONObject jSONObject2) {
                        String str3;
                        SecureRandom secureRandom;
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        switch (featureName.hashCode()) {
                            case -1335224239:
                                if (featureName.equals("detail")) {
                                    return HwSafetyDetectServiceImpl.LJFF.getValue().LIZJ;
                                }
                                return null;
                            case -708659601:
                                if (featureName.equals("trigger_batch_detect")) {
                                    final HwSafetyDetectServiceImpl value = HwSafetyDetectServiceImpl.LJFF.getValue();
                                    value.getClass();
                                    boolean z = false;
                                    if (C00FT.LIZ && (str3 = Build.MANUFACTURER) != null) {
                                        Locale locale = Locale.getDefault();
                                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                                        String upperCase = str3.toUpperCase(locale);
                                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                        if (StringsKt__StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "HUAWEI", false, 2, (Object) null)) {
                                            try {
                                                byte[] bArr = new byte[24];
                                                try {
                                                    if (Build.VERSION.SDK_INT >= 26) {
                                                        secureRandom = SecureRandom.getInstanceStrong();
                                                        Intrinsics.checkNotNull(secureRandom);
                                                    } else {
                                                        secureRandom = SecureRandom.getInstance("SHA1PRNG");
                                                        Intrinsics.checkNotNull(secureRandom);
                                                    }
                                                    secureRandom.nextBytes(bArr);
                                                } catch (NoSuchAlgorithmException e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.man2.HwSafetyDetectServiceImpl", "invokeSysIntegrity", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
                                                }
                                                SysIntegrityRequest sysIntegrityRequest = new SysIntegrityRequest();
                                                sysIntegrityRequest.setAppId("10652857");
                                                sysIntegrityRequest.setNonce(bArr);
                                                sysIntegrityRequest.setAlg("PS256");
                                                SafetyDetect.getClient(value.LIZ).sysIntegrity(sysIntegrityRequest).addOnSuccessListener(new OnSuccessListener() { // from class: X.0I6v
                                                    @Override // com.huawei.hmf.tasks.OnSuccessListener
                                                    public final void onSuccess(Object obj) {
                                                        String result = ((SysIntegrityResp) obj).getResult();
                                                        Intrinsics.checkNotNull(result);
                                                        String str4 = ((String[]) StringsKt__StringsKt.split$default((CharSequence) result, new String[]{"."}, false, 0, 6, (Object) null).toArray(new String[0]))[1];
                                                        Charset UTF_8 = StandardCharsets.UTF_8;
                                                        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                                                        byte[] bytes = str4.getBytes(UTF_8);
                                                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                                        byte[] bArrDecode = Base64.decode(bytes, 8);
                                                        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                                                        Charset UTF_82 = StandardCharsets.UTF_8;
                                                        Intrinsics.checkNotNullExpressionValue(UTF_82, "UTF_8");
                                                        try {
                                                            JSONObject jSONObject3 = new JSONObject(new String(bArrDecode, UTF_82));
                                                            boolean zOptBoolean = jSONObject3.optBoolean("basicIntegrity", true);
                                                            value.LIZIZ = Boolean.valueOf(zOptBoolean);
                                                            if (!zOptBoolean) {
                                                                JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("detail");
                                                                ArrayList arrayList = new ArrayList();
                                                                if (jSONArrayOptJSONArray != null) {
                                                                    int length = jSONArrayOptJSONArray.length();
                                                                    for (int i2 = 0; i2 < length; i2++) {
                                                                        String strOptString = jSONArrayOptJSONArray.optString(i2);
                                                                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                                                        arrayList.add(strOptString);
                                                                    }
                                                                }
                                                                value.LIZJ = arrayList;
                                                            }
                                                        } catch (JSONException e2) {
                                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ml.im.man2.HwSafetyDetectServiceImpl$invokeSysIntegrity$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                                                        }
                                                    }
                                                });
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.man2.HwSafetyDetectServiceImpl", "invokeSysIntegrity", "java/lang/Throwable", ProfileManager.VERSION);
                                            }
                                            try {
                                                SafetyDetect.getClient(value.LIZ).getWifiDetectStatus().addOnSuccessListener(new OnSuccessListener() { // from class: X.0I6x
                                                    @Override // com.huawei.hmf.tasks.OnSuccessListener
                                                    public final void onSuccess(Object obj) {
                                                        value.LIZLLL = Integer.valueOf(((WifiDetectResponse) obj).getWifiDetectStatus());
                                                    }
                                                });
                                            } catch (Throwable th2) {
                                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ml.im.man2.HwSafetyDetectServiceImpl", "invokeWifiDetect", "java/lang/Throwable", ProfileManager.VERSION);
                                            }
                                            try {
                                                SafetyDetect.getClient(value.LIZ).getMaliciousAppsList().addOnSuccessListener(new OnSuccessListener() { // from class: X.0I6w
                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList] */
                                                    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List<java.lang.String>] */
                                                    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
                                                    @Override // com.huawei.hmf.tasks.OnSuccessListener
                                                    public final void onSuccess(Object obj) {
                                                        ?? arrayList;
                                                        MaliciousAppsListResp maliciousAppsListResp = (MaliciousAppsListResp) obj;
                                                        ArrayList<MaliciousAppsData> maliciousAppsList = maliciousAppsListResp.getMaliciousAppsList();
                                                        Intrinsics.checkNotNullExpressionValue(maliciousAppsList, "getMaliciousAppsList(...)");
                                                        if (maliciousAppsListResp.getRtnCode() == 0) {
                                                            HwSafetyDetectServiceImpl hwSafetyDetectServiceImpl = value;
                                                            if (maliciousAppsList.isEmpty()) {
                                                                arrayList = CollectionsKt__CollectionsKt.emptyList();
                                                            } else {
                                                                arrayList = new ArrayList();
                                                                Iterator<MaliciousAppsData> it = maliciousAppsList.iterator();
                                                                while (it.hasNext()) {
                                                                    String apkPackageName = it.next().getApkPackageName();
                                                                    if (apkPackageName != null) {
                                                                        arrayList.add(apkPackageName);
                                                                    }
                                                                }
                                                            }
                                                            hwSafetyDetectServiceImpl.LJ = arrayList;
                                                        }
                                                    }
                                                });
                                            } catch (Throwable th3) {
                                                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ml.im.man2.HwSafetyDetectServiceImpl", "invokeMaliciousApps", "java/lang/Throwable", ProfileManager.VERSION);
                                            }
                                            z = true;
                                        }
                                    }
                                    return Boolean.valueOf(z);
                                }
                                return null;
                            case 713194520:
                                if (featureName.equals("malicious_app")) {
                                    return HwSafetyDetectServiceImpl.LJFF.getValue().LJ;
                                }
                                return null;
                            case 1760051981:
                                if (featureName.equals("wifi_detect")) {
                                    return HwSafetyDetectServiceImpl.LJFF.getValue().LIZLLL;
                                }
                                return null;
                            case 1865440347:
                                if (featureName.equals("sys_integrity")) {
                                    return HwSafetyDetectServiceImpl.LJFF.getValue().LIZIZ;
                                }
                                return null;
                            default:
                                return null;
                        }
                    }
                }.LJFF(str, jSONObject)) == null) {
                    return null;
                }
                return objLJFF;
            case 128286142:
                if (!str2.equals("honor_risk_detect") || (objLJFF2 = C13F8.b.LJFF(str, jSONObject)) == null) {
                    return null;
                }
                return objLJFF2;
            case 351728461:
                if (!str2.equals("mi_safety_detect") || (objLJFF3 = new C19948612uf() { // from class: X.19vx
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    @Override // X.C19948612uf
                    public final Object LJFF(String featureName, JSONObject jSONObject2) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        switch (featureName.hashCode()) {
                            case -1090382671:
                                if (featureName.equals("risk_app")) {
                                    return MiSafetyDetectServiceImpl.LJIIJJI.getValue().LJII;
                                }
                                return null;
                            case -967179781:
                                if (featureName.equals("device_status")) {
                                    return MiSafetyDetectServiceImpl.LJIIJJI.getValue().LJIIIIZZ;
                                }
                                return null;
                            case -387185485:
                                if (featureName.equals("bind_service")) {
                                    MiSafetyDetectServiceImpl value = MiSafetyDetectServiceImpl.LJIIJJI.getValue();
                                    value.getClass();
                                    String str3 = Build.MANUFACTURER;
                                    boolean z = false;
                                    if (str3 != null) {
                                        Locale locale = Locale.getDefault();
                                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                                        String upperCase = str3.toUpperCase(locale);
                                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                        if (StringsKt__StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "XIAOMI", false, 2, (Object) null) && ((Boolean) value.LJFF.getValue()).booleanValue()) {
                                            if (value.LIZLLL) {
                                                z = true;
                                            } else {
                                                long jOptLong = 0;
                                                if (jSONObject2 != null) {
                                                    jOptLong = jSONObject2.optLong("times_long", 0L);
                                                }
                                                value.LJIIIZ = jOptLong;
                                                try {
                                                    Intent intent = new Intent("com.xiaomi.security.xsof.SAFETY_DETECT_SERVICE");
                                                    intent.setPackage("com.miui.securitycenter");
                                                    value.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(value.LIZ, intent, value.LJIIJ, 1);
                                                } catch (Throwable th) {
                                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.man2.MiSafetyDetectServiceImpl", "bindMiSafetyService", "java/lang/Throwable", ProfileManager.VERSION);
                                                    value.LIZLLL = false;
                                                    value.LJ = null;
                                                }
                                                z = value.LIZLLL;
                                            }
                                        }
                                    }
                                    return Boolean.valueOf(z);
                                }
                                return null;
                            case -246582016:
                                if (featureName.equals("simulated_touch")) {
                                    return MiSafetyDetectServiceImpl.LJIIJJI.getValue().LJI;
                                }
                                return null;
                            default:
                                return null;
                        }
                    }
                }.LJFF(str, jSONObject)) == null) {
                    return null;
                }
                return objLJFF3;
            case 495831641:
                if (!str2.equals("vivo_device_detect") || (objLJFF4 = new C19948612uf() { // from class: X.1DiZ
                    @Override // X.C19948612uf
                    public final Object LJFF(String featureName, JSONObject jSONObject2) {
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        boolean zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService = false;
                        switch (featureName.hashCode()) {
                            case -2050092554:
                                if (!featureName.equals("bind_device_credit_service")) {
                                    return null;
                                }
                                VivoDeviceCreditServiceImpl value = VivoDeviceCreditServiceImpl.LJI.getValue();
                                if (value.LIZ && VivoDeviceCreditServiceImpl.LIZ()) {
                                    try {
                                        Intent intent = new Intent();
                                        intent.setAction("com.vivo.intent.action.VMS_DEVICE_CREDIT_SERVICE");
                                        intent.setPackage("com.vivo.vms");
                                        zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(value.LIZIZ, intent, value.LJFF, 1);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.man2.viv2", "biser", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                    value.LIZLLL = zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService;
                                }
                                return Boolean.valueOf(zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService);
                            case -518380634:
                                if (!featureName.equals("check_risk")) {
                                    return null;
                                }
                                return VivoAntiFraudDetectServiceImpl.LJI.getValue().LJ;
                            case 728386562:
                                if (!featureName.equals("get_credit")) {
                                    return null;
                                }
                                return Integer.valueOf(VivoDeviceCreditServiceImpl.LJI.getValue().LJ);
                            case 1153576191:
                                if (!featureName.equals("bind_anti_fraud_service")) {
                                    return null;
                                }
                                VivoAntiFraudDetectServiceImpl value2 = VivoAntiFraudDetectServiceImpl.LJI.getValue();
                                if (value2.LIZ && VivoAntiFraudDetectServiceImpl.LIZ()) {
                                    try {
                                        Intent intent2 = new Intent();
                                        intent2.setAction("com.vivo.intent.action.SECURE_FRAUD_DETECT");
                                        intent2.setPackage("com.iqoo.secure");
                                        zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(value2.LIZIZ, intent2, value2.LJFF, 1);
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ml.im.man2.viv", "biser", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                    value2.LIZLLL = zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService;
                                }
                                return Boolean.valueOf(zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService);
                            default:
                                return null;
                        }
                    }
                }.LJFF(str, jSONObject)) == null) {
                    return null;
                }
                return objLJFF4;
            case 530796361:
                if (!str2.equals("caijin_call_detect")) {
                    return null;
                }
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if (C442720HHn.LIZ) {
                    if (applicationContext != null && str != null) {
                        try {
                            Intent intent = new Intent();
                            intent.setComponent(ComponentName.unflattenFromString(str));
                            try {
                                if (C442720HHn.LIZ(intent, applicationContext.getPackageName()) != null) {
                                    i = 1;
                                } else {
                                    i = -1;
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.man2.CaijinCallDetectServiceImpl", "getServiceRunningStateCode", "java/lang/Throwable", ProfileManager.VERSION);
                                i = 2;
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ml.im.man2.CaijinCallDetectServiceImpl", "getServiceRunningStateCode", "java/lang/Throwable", ProfileManager.VERSION);
                            i = -2;
                        }
                    } else {
                        i = -4;
                    }
                } else {
                    i = -5;
                }
                return Integer.valueOf(i);
            default:
                return null;
        }
    }
}
