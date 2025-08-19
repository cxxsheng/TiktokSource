package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0mpW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1415510mpW implements InterfaceC1415530mpY {
    @Override // X.InterfaceC1415530mpY
    public final void LIZ(Context context, final C1415560mpb c1415560mpb) {
        if (context == null) {
            return;
        }
        ALogger.i("RechargeCertStrategyV3", "start to verify with certification version 3.0");
        IHostVerify iHostVerify = (IHostVerify) ServiceManager.LJIIJ(IHostVerify.class);
        HashMap<String, String> map = c1415560mpb.LIZJ;
        JSONObject jSONObject = new JSONObject();
        boolean z = c1415560mpb.LIZLLL;
        InterfaceC1416530mrA interfaceC1416530mrA = c1415560mpb.LIZIZ;
        if (interfaceC1416530mrA == null) {
            interfaceC1416530mrA = new InterfaceC1416530mrA() { // from class: X.0mpV
                @Override // X.InterfaceC1416530mrA
                public final void LIZ(C1417240msJ c1417240msJ) {
                    Integer numValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Minor Verified result， isFaceOnly: ");
                    sb.append(c1415560mpb.LIZLLL);
                    sb.append(", errorCode = ");
                    sb.append(Integer.valueOf(c1417240msJ.LIZIZ));
                    sb.append(", status = ");
                    C1417220msH c1417220msH = c1417240msJ.LIZ;
                    if (c1417220msH != null) {
                        numValueOf = Integer.valueOf(c1417220msH.LIZ);
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    ALogger.i("RechargeCertStrategyV3", StringBuilderCache.release(sb));
                    if (c1415560mpb.LIZLLL) {
                        if (c1417240msJ.LIZIZ == 0) {
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f1192dd));
                            return;
                        } else {
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11967a));
                            return;
                        }
                    }
                    C1417220msH c1417220msH2 = c1417240msJ.LIZ;
                    if (c1417220msH2 == null || c1417220msH2.LIZ != 1) {
                        return;
                    }
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f1192dd));
                }
            };
        }
        iHostVerify.doFaceLive(context, null, map, jSONObject, z, interfaceC1416530mrA);
    }
}
