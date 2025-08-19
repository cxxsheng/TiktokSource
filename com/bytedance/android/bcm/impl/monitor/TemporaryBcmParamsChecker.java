package com.bytedance.android.bcm.impl.monitor;

import X.C2302111Ex4;
import X.C2302721Ey3;
import X.C2302731Ey4;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.impl.BcmParamsCheckerOld;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class TemporaryBcmParamsChecker {
    public static final HashSet<String> LIZ = new HashSet<>();
    public static final HashSet<String> LIZIZ = new HashSet<>();
    public static boolean LIZJ;

    public static void LIZIZ(HashMap map, HashSet hashSet) {
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Iterator it = ((ArrayList) ((C2302731Ey4) entry.getValue()).LIZ).iterator();
            while (true) {
                if (it.hasNext()) {
                    C2302721Ey3 c2302721Ey3 = (C2302721Ey3) it.next();
                    if (Intrinsics.areEqual(c2302721Ey3.LIZJ(), "ecom_entrance") && Intrinsics.areEqual(c2302721Ey3.LIZIZ(), "bst_group_type")) {
                        hashSet.add(key);
                        break;
                    }
                }
            }
        }
    }

    public static void LIZ(final String str, final String str2, C2302111Ex4 c2302111Ex4) {
        Map<String, BcmParams> map;
        BcmParams bcmParams;
        if (LIZJ && !StringsKt__StringsJVMKt.endsWith$default(str2, ".c0.d0", false, 2, null) && (map = c2302111Ex4.LIZLLL) != null && (bcmParams = map.get("ecom_entrance")) != null && bcmParams.opt("bst_group_type") != null) {
            String strLJII = BtmFormatUtils.LJII(str2);
            if (strLJII != null) {
                if (LIZ.contains(BcmParamsCheckerOld.LJ(strLJII)) || LIZIZ.contains(strLJII)) {
                    return;
                }
            }
            BtmMonitor btmMonitor = BtmMonitor.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PageParams: ");
            sb.append(c2302111Ex4.LIZJ);
            sb.append("\nUnitParams：");
            sb.append(map);
            IMonitor.DefaultImpls.monitor$default(btmMonitor, 6005, StringBuilderCache.release(sb), null, null, false, new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.bcm.impl.monitor.TemporaryBcmParamsChecker$check$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                    JSONObject jSONObject2 = jSONObject;
                    jSONObject2.put("btm_page", str);
                    Regex regex = BtmFormatUtils.LIZ;
                    jSONObject2.put("btm", BtmFormatUtils.LJII(str2));
                    return Unit.INSTANCE;
                }
            }, 28, null);
        }
    }
}
