package com.bytedance.android.bst.impl.alogemit;

import X.C1F24;
import X.RunnableC1353230lD4;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.android.bst.impl.ext.ExtKt;
import com.bytedance.android.bst.impl.utils.UtilsKt;
import com.bytedance.android.bst.impl.utils.UtilsKt$nickUUidPairs$2$1;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS83S2100000_50;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class AppLogEmitter {
    public final void LIZIZ(C1F24 c1f24) {
        BtmSDK.INSTANCE.getThreadExecutor().submitIOTask(new RunnableC1353230lD4(new ALambdaS575S0200000_50(this, c1f24, 6)), true);
    }

    public static Map LIZJ(C1F24 c1f24) {
        String str;
        HashMap map = new HashMap();
        Pair[] pairArr = new Pair[8];
        boolean z = false;
        pairArr[0] = TuplesKt.to("bst_tag", SettingsManager.LIZLLL.LIZLLL());
        Object obj = UtilsKt.LIZ;
        pairArr[1] = TuplesKt.to("is_bst", 1);
        pairArr[2] = TuplesKt.to("bst_type", c1f24.LIZ);
        long j = c1f24.LIZIZ;
        synchronized (UtilsKt.LIZ) {
            UtilsKt$nickUUidPairs$2$1 utilsKt$nickUUidPairs$2$1 = (UtilsKt$nickUUidPairs$2$1) UtilsKt.LIZJ.getValue();
            Long lValueOf = Long.valueOf(j);
            Object objRelease = utilsKt$nickUUidPairs$2$1.get((Object) lValueOf);
            if (objRelease == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(UUID.randomUUID().toString());
                sb.append("_");
                sb.append(System.currentTimeMillis() % 100);
                objRelease = StringBuilderCache.release(sb);
                utilsKt$nickUUidPairs$2$1.put(lValueOf, objRelease);
            }
            str = (String) objRelease;
        }
        pairArr[3] = TuplesKt.to("bst_event_id", str);
        pairArr[4] = TuplesKt.to("bst_biz", c1f24.LIZJ.LIZIZ.getBiz());
        pairArr[5] = TuplesKt.to("bst_exposure", Float.valueOf(c1f24.LIZJ.LIZJ.LIZLLL()));
        pairArr[6] = TuplesKt.to("bst_platform", "native");
        pairArr[7] = TuplesKt.to("bst_model", c1f24.LIZJ.LIZJ.LJ());
        TransmitHandler transmitHandler = ExtKt.LIZ;
        for (int i = 0; i < 8; i++) {
            Pair pair = pairArr[i];
            Object first = pair.getFirst();
            Object second = pair.getSecond();
            if (second != null) {
                map.put(first, second);
            }
        }
        if (c1f24.LJI != null) {
            map.put("bst_api_version", "2.0");
        }
        ALogger aLogger = ALogger.INSTANCE;
        if (aLogger.getInitTag().length() > 0) {
            z = true;
        }
        if (z) {
            map.put("init_tag", aLogger.getInitTag());
        }
        return map;
    }

    public static void LIZ(String str, String str2, JSONObject jSONObject) {
        BtmSDK.INSTANCE.getThreadExecutor().submitIOTask(new RunnableC1353230lD4(new ALambdaS83S2100000_50(str2, jSONObject, str, 0)), true);
    }
}
