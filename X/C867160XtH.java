package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.DualColumnCoverStyleUi;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.DualColumnCoverStyleExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XtH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867160XtH {
    public static int[] LIZIZ(boolean z) {
        if (C866890Xsq.LIZ && z) {
            return new int[]{LIZ("general", true), R.layout.__res_0x7f0d31d6, R.layout.__res_0x7f0d30b4, R.layout.__res_0x7f0d30af, R.layout.__res_0x7f0d30b0, R.layout.__res_0x7f0d30b2, R.layout.__res_0x7f0d30b3, R.layout.__res_0x7f0d30b7, R.layout.__res_0x7f0d30b1, R.layout.__res_0x7f0d30ad};
        }
        int[] iArr = new int[6];
        iArr[0] = LIZ("general", false);
        boolean zLJ = DualColumnCoverStyleUi.LJ();
        int i = R.layout.__res_0x7f0d30bb;
        if (!zLJ && DualColumnCoverStyleExperiment.LIZ()) {
            i = R.layout.__res_0x7f0d30bc;
        }
        iArr[1] = i;
        iArr[2] = R.layout.__res_0x7f0d30a9;
        iArr[3] = R.layout.__res_0x7f0d30aa;
        iArr[4] = R.layout.__res_0x7f0d30ba;
        iArr[5] = R.layout.__res_0x7f0d31d6;
        return iArr;
    }

    public static int LIZ(String str, boolean z) {
        if ((!C866890Xsq.LIZ || !z) && !Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
            return R.layout.__res_0x7f0d30ac;
        }
        return R.layout.__res_0x7f0d30ae;
    }
}
