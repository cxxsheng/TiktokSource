package X;

import com.bytedance.highperformanceview.fps.unify.FpsConfig;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.experiment.FpsForcePowerModeExp;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.01C5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01C5 {
    public static Integer LIZ;
    public static String LIZIZ;
    public static FpsConfig LIZJ;

    public static void LIZ(int i) {
        if (((Boolean) FpsForcePowerModeExp.LIZ.getValue()).booleanValue()) {
            i = ((Number) FpsForcePowerModeExp.LIZIZ.getValue()).intValue();
        }
        Integer num = LIZ;
        if (num != null && num.intValue() == i) {
            return;
        }
        LIZ = Integer.valueOf(i);
        C01C8.LIZIZ(C01C2.LIZ, i);
        C01C8.LIZIZ(new C01C7() { // from class: X.01C0
            @Override // X.C01C7
            public final String getGroup() {
                return "fps_scroll_switch";
            }

            @Override // X.C01C7
            public final List<Integer> value() {
                ArrayList arrayList = null;
                String[] strArr = (String[]) ABManager.getInstance().getValueSafely(true, "fps_scroll_switch", 31744, null);
                if (strArr != null) {
                    arrayList = new ArrayList(strArr.length);
                    for (String str : strArr) {
                        arrayList.add(Integer.valueOf(Integer.parseInt(str)));
                    }
                }
                return arrayList;
            }
        }, i);
        LIZJ = C01C8.LIZIZ(C01C3.LIZ, i);
        C01C8.LIZIZ(C336001Bz.LIZ, i);
        C01C8.LIZIZ(C01C1.LIZ, i);
        boolean z = C2370111HjS.LIZ;
    }
}
