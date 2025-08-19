package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vxo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766610vxo {
    public static final Boolean LIZ;
    public static final Map<String, Integer> LIZIZ;
    public static final Boolean LIZJ;
    public static final Map<String, Integer> LIZLLL;

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    static {
        String h264HWDecodeThreshold;
        Map<String, Integer> mapEmptyMap;
        boolean z;
        boolean z2;
        Map<String, Integer> mapEmptyMap2;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        InterfaceC1778310wGg interfaceC1778310wGgLIZ;
        ByteBenchStrategyHWFastImportConfiguration byteBenchStrategyHWFastImportConfiguration;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C1787420wVN c1787420wVNLIZJ = C1787420wVN.LIZJ();
            String byteVC1HWDecodeThreshold = null;
            if (c1787420wVNLIZJ != null && (interfaceC1778310wGgLIZ = c1787420wVNLIZJ.LIZ()) != null && (byteBenchStrategyHWFastImportConfiguration = (ByteBenchStrategyHWFastImportConfiguration) interfaceC1778310wGgLIZ.LIZLLL(ByteBenchStrategyHWFastImportConfiguration.class)) != null) {
                h264HWDecodeThreshold = byteBenchStrategyHWFastImportConfiguration.getH264HWDecodeThreshold();
                byteVC1HWDecodeThreshold = byteBenchStrategyHWFastImportConfiguration.getByteVC1HWDecodeThreshold();
            } else {
                h264HWDecodeThreshold = null;
            }
            boolean z3 = true;
            if (h264HWDecodeThreshold != null && h264HWDecodeThreshold.length() != 0) {
                mapEmptyMap = LIZIZ(h264HWDecodeThreshold);
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            LIZIZ = mapEmptyMap;
            if (h264HWDecodeThreshold != null && h264HWDecodeThreshold.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z || (mapEmptyMap != null && (num3 = mapEmptyMap.get("lower_fps_min_side_threshold")) != null && !LIZ(num3) && (num4 = mapEmptyMap.get("higher_fps_min_side_threshold")) != null && !LIZ(num4))) {
                z2 = false;
            } else {
                z2 = true;
            }
            LIZ = Boolean.valueOf(z2);
            if (byteVC1HWDecodeThreshold != null && byteVC1HWDecodeThreshold.length() != 0) {
                mapEmptyMap2 = LIZIZ(byteVC1HWDecodeThreshold);
            } else {
                mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
            }
            LIZLLL = mapEmptyMap2;
            if (byteVC1HWDecodeThreshold == null || byteVC1HWDecodeThreshold.length() == 0 || (mapEmptyMap2 != null && (num = mapEmptyMap2.get("lower_fps_min_side_threshold")) != null && !LIZ(num) && (num2 = mapEmptyMap2.get("higher_fps_min_side_threshold")) != null && !LIZ(num2))) {
                z3 = false;
            }
            LIZJ = Boolean.valueOf(z3);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public static boolean LIZ(Integer num) {
        int iIntValue = num.intValue();
        if (1 <= iIntValue && iIntValue < 10000) {
            return true;
        }
        return false;
    }

    public static Map LIZIZ(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return MapsKt__MapsKt.mapOf(TuplesKt.to("lower_fps_min_side_threshold", Integer.valueOf(jSONObject.optInt("lower_fps_min_side_threshold", 0))), TuplesKt.to("higher_fps_threshold", Integer.valueOf(jSONObject.optInt("higher_fps_threshold", 0))), TuplesKt.to("higher_fps_min_side_threshold", Integer.valueOf(jSONObject.optInt("higher_fps_min_side_threshold", 0))));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.exp30", "pahwdecthr1", "org/json/JSONException", ProfileManager.VERSION);
            ToolsLogUtil.e(C1776250wDM.LIZIZ, new Throwable("json parse fail"));
            return MapsKt__MapsKt.emptyMap();
        }
    }
}
