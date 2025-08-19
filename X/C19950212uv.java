package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.infra.FeatureCombineTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12uv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19950212uv {
    public static final /* synthetic */ int LIZ = 0;

    public static SmartServiceConfig LIZ(SmartServiceConfig originConfig) {
        InputFeaturesConfig features;
        FeatureCombineTypeConfig fTypeCombine;
        Intrinsics.checkNotNullParameter(originConfig, "originConfig");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(originConfig);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeCombine = features.getFTypeCombine()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("combine#");
            sb.append(originConfig.a);
            String strRelease = StringBuilderCache.release(sb);
            SmartSceneConfig smartSceneConfig = new SmartSceneConfig();
            smartSceneConfig.setScene(strRelease);
            smartSceneConfig.setFeatures(fTypeCombine.getCombines());
            return smartSceneConfig.toSmartServiceConfig(strRelease);
        }
        return null;
    }

    public static Aweme LIZIZ(SmartInputData inputData) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        Aweme awemeLIZ = C199875132g.LIZ(inputData);
        if (awemeLIZ != null) {
            return awemeLIZ;
        }
        Object objLIZ = inputData.LIZ("awemeId");
        if (objLIZ == null && (objLIZ = inputData.LIZ("aweme_id")) == null) {
            objLIZ = inputData.LIZ("cur_aweme_id");
        }
        if ((objLIZ instanceof String) && !TextUtils.isEmpty((CharSequence) objLIZ)) {
            return C19948912ui.LIZ((String) objLIZ);
        }
        Aweme awemeLJ = C19948912ui.LJ();
        if (awemeLJ != null) {
            inputData.importantMap().put("use_current_aweme_as_default", 1);
            return awemeLJ;
        }
        return null;
    }

    public static String LIZJ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strOptString = params.optString("awemeId");
        if (!TextUtils.isEmpty(strOptString)) {
            return strOptString;
        }
        String strOptString2 = params.optString("aweme_id");
        if (!TextUtils.isEmpty(strOptString2)) {
            return strOptString2;
        }
        String strOptString3 = params.optString("aid");
        if (!TextUtils.isEmpty(strOptString3)) {
            return strOptString3;
        }
        String strOptString4 = params.optString("cur_aweme_id");
        if (!TextUtils.isEmpty(strOptString4)) {
            return strOptString4;
        }
        String strOptString5 = params.optString("item_id");
        if (!TextUtils.isEmpty(strOptString5)) {
            return strOptString5;
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static SmartInputData LIZLLL(JSONObject params) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        boolean zOptBoolean = params.optBoolean("useCurrentAsDefault");
        Aweme awemeLIZ = C19948912ui.LIZ(LIZJ(params));
        if (awemeLIZ == null && zOptBoolean) {
            awemeLIZ = C19948912ui.LJ();
            if (awemeLIZ == null) {
                AbstractC19939512tC abstractC19939512tC = AbstractC19939512tC.LJIILJJIL;
                if (abstractC19939512tC != null) {
                    awemeLIZ = abstractC19939512tC.LJIIJJI();
                } else {
                    awemeLIZ = null;
                }
            }
            z = true;
        } else {
            z = false;
        }
        SmartInputData smartInputDataLJFF = C199875132g.LJFF(awemeLIZ, null);
        Map<String, Object> mapImportantMap = smartInputDataLJFF.importantMap();
        Iterator<String> itKeys = params.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next != null) {
                switch (next.hashCode()) {
                    case -1928572192:
                        if (!next.equals("serviceName")) {
                            break;
                        } else {
                            break;
                        }
                    case -919839788:
                        if (!next.equals("runKey")) {
                            break;
                        } else {
                            smartInputDataLJFF.LIZ = params.optString("runKey");
                            break;
                        }
                    case -858005966:
                        if (!next.equals("enterType")) {
                            break;
                        } else {
                            smartInputDataLJFF.LIZIZ = params.optString("enterType");
                            break;
                        }
                    case -290659267:
                        if (!next.equals("features")) {
                            break;
                        } else {
                            break;
                        }
                    case 451480066:
                        if (!next.equals("forTrack")) {
                            break;
                        } else {
                            smartInputDataLJFF.LIZJ = params.optBoolean("forTrack");
                            break;
                        }
                }
            }
            Object objOpt = params.opt(next);
            if (objOpt != null) {
                mapImportantMap.put(next, objOpt);
            }
        }
        if (zOptBoolean) {
            mapImportantMap.put("hasUseCurrentAsDefault", Boolean.valueOf(z));
        }
        return smartInputDataLJFF;
    }

    public static SmartServiceConfig LJ(String serviceName, JSONObject params) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("features");
            if (jSONObjectOptJSONObject == null) {
                return null;
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            InputFeaturesConfig inputFeaturesConfig = (InputFeaturesConfig) C13C9.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, InputFeaturesConfig.class);
            SmartSceneConfig smartSceneConfig = new SmartSceneConfig();
            smartSceneConfig.setScene(serviceName);
            smartSceneConfig.setFeatures(inputFeaturesConfig);
            return smartSceneConfig.toSmartServiceConfig(serviceName);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mls3", "jtsmasercon", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
