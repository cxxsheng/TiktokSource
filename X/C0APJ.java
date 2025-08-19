package X;

import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0APJ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0APJ {
    public static final ChargeDeal LIZ(int i, long j, boolean z) {
        ChargeDeal chargeDeal = new ChargeDeal();
        chargeDeal.setId(j);
        chargeDeal.setPrice(i);
        chargeDeal.setExchangePrice(i);
        chargeDeal.setDiamondCount(i / 10);
        chargeDeal.setDescribe(C1621630sBy.LJJIII(R.string.__res_0x7f11a079));
        chargeDeal.setCustomizedDiamond(z);
        return chargeDeal;
    }
}
