package com.bytedance.android.ecom.bcm.track.impl;

import X.C2302851EyG;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.page.lifecycle.AbsBtmPageCallback;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS41S2100000_23;
import org.json.JSONArray;

/* loaded from: classes47.dex */
public final class BstGroupTypeChecker extends AbsBtmPageCallback {
    public static final BstGroupTypeChecker LIZ = new BstGroupTypeChecker();

    /* JADX WARN: Removed duplicated region for block: B:61:0x012a  */
    @Override // com.bytedance.android.btm.api.page.lifecycle.AbsBtmPageCallback, com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageCreated(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.bcm.track.impl.BstGroupTypeChecker.onPageCreated(java.lang.Object):void");
    }

    public static void LIZ(int i, String str, String str2, List list) {
        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, i, "bst_group_type ERROR!", null, null, false, new ALambdaS41S2100000_23(str, list, str2, 0), 28, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
        }
        linkedHashMap.put("bcm_key", "bst_group_type");
        linkedHashMap.put("arctic_bcm_params", jSONArray);
        linkedHashMap.put("origin_bcm_params", str2);
        C2302851EyG.LIZ(i, str, linkedHashMap);
    }
}
