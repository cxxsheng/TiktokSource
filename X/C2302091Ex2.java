package X;

import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS99S1000000_50;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1Ex2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302091Ex2 implements InterfaceC2302101Ex3 {
    @Override // X.InterfaceC2302101Ex3
    public final void LIZ(String str, String str2, C2302111Ex4 c2302111Ex4) {
        BcmParams bcmParams;
        Map<String, BcmParams> map = c2302111Ex4.LIZLLL;
        if (map != null && (bcmParams = map.get("ecom_entrance")) != null && bcmParams.opt("bst_group_type") != null && StringsKt__StringsJVMKt.endsWith$default(str2, ".c0.d0", false, 2, null)) {
            BtmMonitor btmMonitor = BtmMonitor.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("页面参数: ");
            sb.append(c2302111Ex4.LIZJ);
            sb.append("\n点位参数：");
            sb.append(map);
            IMonitor.DefaultImpls.monitor$default(btmMonitor, 6003, StringBuilderCache.release(sb), null, null, false, new ALambdaS99S1000000_50(str, 1), 28, null);
        }
    }
}
