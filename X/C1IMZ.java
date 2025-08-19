package X;

import com.bytedance.android.live.recharge.exchange.model.HSExchangeInfoData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IMZ, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IMZ {
    public static final int LIZ(HSExchangeInfoData hSExchangeInfoData) {
        C1IMY c1imyLIZ;
        C2386101IMb c2386101IMbLIZIZ;
        C2386091IMa c2386091IMaLIZ;
        int iIntValue;
        int iIntValue2;
        C1IMY c1imyLIZ2;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(hSExchangeInfoData, "<this>");
        C2386111IMc assetDeduction = hSExchangeInfoData.getAssetDeduction();
        int iIntValue3 = 0;
        if (assetDeduction == null || (c1imyLIZ = assetDeduction.LIZ()) == null || (c2386101IMbLIZIZ = c1imyLIZ.LIZIZ()) == null || (c2386091IMaLIZ = c2386101IMbLIZIZ.LIZ()) == null) {
            return 0;
        }
        Integer numLIZIZ = c2386091IMaLIZ.LIZIZ();
        if (numLIZIZ != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numLIZ2 = c2386091IMaLIZ.LIZ();
        if (numLIZ2 != null) {
            iIntValue2 = numLIZ2.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i = iIntValue * iIntValue2;
        if (i <= 0) {
            return 0;
        }
        C2386111IMc assetDeduction2 = hSExchangeInfoData.getAssetDeduction();
        if (assetDeduction2 != null && (c1imyLIZ2 = assetDeduction2.LIZ()) != null && (numLIZ = c1imyLIZ2.LIZ()) != null) {
            iIntValue3 = numLIZ.intValue();
        }
        return iIntValue3 / i;
    }
}
