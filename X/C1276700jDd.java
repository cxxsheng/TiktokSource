package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.sysoptimizer.allocatorx.HeapGCOptimizerV2;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import java.util.ArrayList;

/* renamed from: X.0jDd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276700jDd extends AbstractC1268480j0N implements InterfaceC19956812vz {
    public final Context a;

    public C1276700jDd(Context context) {
        this.a = context;
    }

    @Override // X.InterfaceC19956812vz
    public final void LJIIZILJ(SmartOutputData smartOutputData) {
        C1276730jDg c1276730jDg = (C1276730jDg) ABManager.getInstance().getValueSafely(true, "douyin_heap_gc_predict_ctl_ab", 31744, C1276730jDg.class, null);
        if (c1276730jDg != null && c1276730jDg.LIZ) {
            if (smartOutputData != null && smartOutputData.success()) {
                String label = smartOutputData.getLabel();
                float fFloatValue = smartOutputData.LIZ().floatValue();
                if (label.equals(ProfileManager.VERSION)) {
                    if (fFloatValue >= c1276730jDg.LIZIZ) {
                        LJJJIL().LJ("on_gc_predict_block", null);
                        return;
                    }
                    return;
                } else {
                    if (!label.equals("0") || fFloatValue < c1276730jDg.LIZJ) {
                        return;
                    }
                    LJJJIL().LJ("on_gc_predict_no_block", null);
                    return;
                }
            }
            return;
        }
        C1276720jDf c1276720jDf = (C1276720jDf) ABManager.getInstance().getValueSafely(true, "douyin_heap_dynamic_opt_absettings", 31744, C1276720jDf.class, null);
        if (c1276720jDf != null && c1276720jDf.LIZ && this.a != null) {
            ArrayList arrayList = new ArrayList();
            C1276740jDh c1276740jDh = (C1276740jDh) ABManager.getInstance().getValueSafely(true, "douyin_heap_dynamic_opt_ctl_more", 31744, C1276740jDh.class, null);
            if (c1276740jDh != null) {
                float f = c1276740jDh.LIZIZ;
                if (f < 1.0f) {
                    HeapGCOptimizerV2.setMaxHeapUsageAddGCDiff(this.a, f);
                }
            }
            int intValue = ABManager.getInstance().getIntValue(true, "douyin_heap_optimizer_v2_gc_cpu_control", 31744, 0);
            if (smartOutputData != null && smartOutputData.success()) {
                String label2 = smartOutputData.getLabel();
                float fFloatValue2 = smartOutputData.LIZ().floatValue();
                if (label2.equals(ProfileManager.VERSION)) {
                    if (fFloatValue2 >= c1276720jDf.LIZIZ) {
                        arrayList.add(new C1272550j6w(this.a, c1276720jDf.LJ, 0, c1276720jDf.LJFF));
                        if (c1276740jDh != null && c1276740jDh.LIZJ) {
                            arrayList.add(new C1277430jEo());
                            arrayList.add(new C1893790zGw());
                        }
                        if ((intValue & 1) != 0) {
                            arrayList.add(new C1272300j6X(this.a, -18));
                        }
                    }
                } else if (label2.equals("0") && fFloatValue2 >= c1276720jDf.LIZJ) {
                    arrayList.add(new C1272550j6w(this.a, c1276720jDf.LJ, (int) (c1276720jDf.LIZLLL * fFloatValue2), c1276720jDf.LJFF));
                    if ((intValue & 1) != 0) {
                        arrayList.add(new C1272300j6X(this.a, 18));
                    }
                }
                LJJJI(arrayList);
            }
        }
    }
}
