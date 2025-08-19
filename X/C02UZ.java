package X;

import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02UZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02UZ implements InterfaceC361720Dzz {
    public final /* synthetic */ Map<String, Object> LIZ;

    public C02UZ(Map<String, ? extends Object> map) {
        this.LIZ = map;
    }

    @Override // X.InterfaceC361720Dzz
    public final void onResult(boolean z, int i, String errorMsg) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Lazy lazy = ECMallLogUtil.LIZ;
        C584260Mp3 c584260Mp3 = C584260Mp3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallPitayaSignalCenter, doOrderListPreload finished, isSuccess = ");
        sb.append(z);
        sb.append(", errorCode = ");
        sb.append(i);
        sb.append(", errorMsg = ");
        sb.append(errorMsg);
        ECMallLogUtil.LIZLLL(c584260Mp3, StringBuilderCache.release(sb));
        ECMallPitayaSignalCenter eCMallPitayaSignalCenter = ECMallPitayaSignalCenter.LIZ;
        if (z) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(i);
        }
        Map<String, Object> map = this.LIZ;
        if (z) {
            errorMsg = null;
        }
        ECMallPitayaSignalCenter.LIZLLL(z, numValueOf, null, map, errorMsg);
    }
}
