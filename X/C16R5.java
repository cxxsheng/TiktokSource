package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import java.util.Map;

/* renamed from: X.16R5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16R5 {
    public static final void LIZ(Map<String, Object> map) {
        if (map != null && HostServiceUtilsKt.LJIJJ().LIZ("trade_mobile_adapter_enable", 0) == 1 && !HostServiceUtilsKt.LJIJ().isFoldDevice() && !HostServiceUtilsKt.LJIJ().isPad()) {
            map.put("mobileAdapterScaleEnable", Boolean.TRUE);
            map.put("mobileAdapterScale", Float.valueOf(C1906080zal.LIZLLL(Double.valueOf(C1539820q41.LIZIZ())) / 375.0f));
        }
    }
}
