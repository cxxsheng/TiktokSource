package X;

import com.ss.android.ugc.aweme.im.sdk.chat.samplemob.IMSampleMobMockSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONObject;

/* renamed from: X.0vdb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754080vdb {
    public static Map<String, C1754090vdc> LIZ = MapsKt__MapsKt.emptyMap();

    @JvmStatic
    public static final void LIZIZ(String mobKey, JSONObject params) {
        boolean z;
        Intrinsics.checkNotNullParameter(mobKey, "mobKey");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!((Boolean) IMSampleMobMockSettings.LIZ.getValue()).booleanValue()) {
            if (mobKey.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                IMLog iMLog = IMLog.LIZ;
                return;
            }
            Map<String, C1754090vdc> map = LIZ;
            if (!map.containsKey(mobKey)) {
                IMLog iMLog2 = IMLog.LIZ;
                return;
            }
            C1754090vdc c1754090vdc = map.get(mobKey);
            if (c1754090vdc == null) {
                return;
            }
            if ((c1754090vdc.LIZIZ.length() > 0 && !C1285970jSa.LIZLLL(c1754090vdc.LIZIZ)) || c1754090vdc.LIZJ <= 0.0f || Random.Default.nextFloat() >= c1754090vdc.LIZJ) {
                return;
            }
        }
        C1866710yZG.LJI(mobKey, params);
    }

    @JvmStatic
    public static final void LIZ(String mobKey, float f, String slardarSampleKey) {
        Intrinsics.checkNotNullParameter(mobKey, "mobKey");
        Intrinsics.checkNotNullParameter(slardarSampleKey, "slardarSampleKey");
        if (mobKey.length() == 0) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LIZ);
        linkedHashMap.put(mobKey, new C1754090vdc(mobKey, slardarSampleKey, f));
        LIZ = linkedHashMap;
    }
}
