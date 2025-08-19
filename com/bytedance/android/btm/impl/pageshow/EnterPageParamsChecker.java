package com.bytedance.android.btm.impl.pageshow;

import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* loaded from: classes47.dex */
public final class EnterPageParamsChecker {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(PageInfo pageInfo, int i, JSONArray jSONArray, int i2) {
        if (i != 0 && jSONArray != null && i2 > 0) {
            List<String> listLJJII = BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJII();
            String pageBtm = pageInfo.getPageBtm();
            if (pageBtm == null) {
                pageBtm = "";
            }
            if (listLJJII.contains(pageBtm)) {
                Lazy lazy = BtmMonitor.LIZ;
                BtmMonitor.LJ(2008, pageInfo, null, null, new ALambdaS890S0100000_6(jSONArray, 0), null, 188);
            }
            int i3 = 0;
            do {
                String unknownPage = jSONArray.optString(i3);
                Intrinsics.checkExpressionValueIsNotNull(unknownPage, "unknownPage");
                Iterator<String> it = BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIFFI().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (StringsKt__StringsKt.contains$default((CharSequence) unknownPage, (CharSequence) it.next(), false, 2, (Object) null)) {
                        Lazy lazy2 = BtmMonitor.LIZ;
                        BtmMonitor.LJ(2007, pageInfo, null, null, new ALambdaS70S1000000_19(unknownPage, 3), null, 188);
                        break;
                    }
                }
                i3++;
            } while (i3 < i2);
        }
    }
}
