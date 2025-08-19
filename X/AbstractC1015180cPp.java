package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.poi.toolkit.btm.btm_checker.interfaces.CheckReason;
import com.bytedance.ies.ugc.aweme.poi.toolkit.btm.btm_checker.interfaces.CheckType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cPp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1015180cPp implements InterfaceC1002360c59 {
    public abstract CheckType LIZIZ();

    public abstract List<InterfaceC1015250cPw> LIZJ();

    public abstract List<InterfaceC1015260cPx> LIZLLL();

    @Override // X.InterfaceC1002360c59
    public final void LIZ(Context context, C1002320c55 trackModel) {
        String str;
        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
        Iterator<InterfaceC1015260cPx> it = LIZLLL().iterator();
        while (it.hasNext()) {
            if (it.next().LIZ(trackModel)) {
                return;
            }
        }
        Iterator<InterfaceC1015250cPw> it2 = LIZJ().iterator();
        Integer numValueOf = null;
        C1015190cPq c1015190cPqLIZ = null;
        while (true) {
            if (it2.hasNext()) {
                c1015190cPqLIZ = it2.next().LIZ(new C1015170cPo(trackModel, LIZIZ()));
                if (!c1015190cPqLIZ.LIZ) {
                    break;
                }
            } else if (c1015190cPqLIZ == null) {
                return;
            }
        }
        C1002320c55 c1002320c55 = c1015190cPqLIZ.LIZJ.LIZ;
        Object objLIZIZ = c1002320c55.LIZIZ.LIZIZ();
        int i = C1015230cPu.LIZ[c1015190cPqLIZ.LIZJ.LIZIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "poi_btm_valid_result";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "poi_btm_cover_result";
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("target_event", c1002320c55.LIZ);
        pairArr[1] = TuplesKt.to("check_result", String.valueOf(c1015190cPqLIZ.LIZ));
        CheckReason checkReason = c1015190cPqLIZ.LIZIZ;
        if (checkReason != null) {
            numValueOf = Integer.valueOf(checkReason.ordinal());
        }
        pairArr[2] = TuplesKt.to("check_msg", String.valueOf(numValueOf));
        pairArr[3] = TuplesKt.to("target_btm", C1015240cPv.LIZ(objLIZIZ, "btm"));
        pairArr[4] = TuplesKt.to("target_btm_pre", C1015240cPv.LIZ(objLIZIZ, "btm_pre"));
        pairArr[5] = TuplesKt.to("target_btm_ppre", C1015240cPv.LIZ(objLIZIZ, "btm_ppre"));
        pairArr[6] = TuplesKt.to("target_btm_show_id", C1015240cPv.LIZ(objLIZIZ, "btm_show_id"));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.bytedance.ies.ugc.aweme.poi.toolkit.btm.btm_checker.BtmCheckResultUpload", "com.bytedance.ies.ugc.aweme.poi.toolkit.btm.btm_checker.BtmCheckResultUpload", "track", "(Lcom/bytedance/ies/ugc/aweme/poi/toolkit/btm/btm_checker/interfaces/CheckResp;)V", "0");
    }
}
