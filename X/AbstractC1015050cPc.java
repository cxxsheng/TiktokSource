package X;

import android.content.Context;
import com.bytedance.locallife.biz.btm.btm_checker.interfaces.CheckReason;
import com.bytedance.locallife.biz.btm.btm_checker.interfaces.CheckType;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1015050cPc implements InterfaceC1015310cQ2 {
    public abstract CheckType LIZIZ();

    public abstract List<InterfaceC1015030cPa> LIZJ();

    public abstract List<InterfaceC1015040cPb> LIZLLL();

    @Override // X.InterfaceC1015310cQ2
    public final void LIZ(Context context, C1014730cP6 trackModel) {
        String str;
        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
        Iterator<InterfaceC1015040cPb> it = LIZLLL().iterator();
        while (it.hasNext()) {
            if (it.next().LIZ(trackModel)) {
                return;
            }
        }
        Iterator<InterfaceC1015030cPa> it2 = LIZJ().iterator();
        Integer numValueOf = null;
        C1015070cPe c1015070cPeLIZ = null;
        while (true) {
            if (it2.hasNext()) {
                c1015070cPeLIZ = it2.next().LIZ(new C1015060cPd(trackModel, LIZIZ()));
                if (!c1015070cPeLIZ.LIZ) {
                    break;
                }
            } else if (c1015070cPeLIZ == null) {
                return;
            }
        }
        C1014730cP6 c1014730cP6 = c1015070cPeLIZ.LIZJ.LIZ;
        Object objLIZIZ = c1014730cP6.LIZIZ.LIZIZ();
        int i = C1015080cPf.LIZ[c1015070cPeLIZ.LIZJ.LIZIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "poi_btm_valid_result";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "poi_btm_cover_result";
        }
        InterfaceC1014890cPM interfaceC1014890cPMLJJJLZIJ = HostServiceUtilsKt.LJJJLZIJ();
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("target_event", c1014730cP6.LIZ);
        pairArr[1] = TuplesKt.to("check_result", String.valueOf(c1015070cPeLIZ.LIZ));
        CheckReason checkReason = c1015070cPeLIZ.LIZIZ;
        if (checkReason != null) {
            numValueOf = Integer.valueOf(checkReason.ordinal());
        }
        pairArr[2] = TuplesKt.to("check_msg", String.valueOf(numValueOf));
        pairArr[3] = TuplesKt.to("target_btm", C1015090cPg.LIZ(objLIZIZ, "btm"));
        pairArr[4] = TuplesKt.to("target_btm_pre", C1015090cPg.LIZ(objLIZIZ, "btm_pre"));
        pairArr[5] = TuplesKt.to("target_btm_ppre", C1015090cPg.LIZ(objLIZIZ, "btm_ppre"));
        pairArr[6] = TuplesKt.to("target_btm_show_id", C1015090cPg.LIZ(objLIZIZ, "btm_show_id"));
        interfaceC1014890cPMLJJJLZIJ.sendEvent(str, MapsKt__MapsKt.mapOf(pairArr));
    }
}
