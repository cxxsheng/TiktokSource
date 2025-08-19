package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMPrintStackLogAB;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yUo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863950yUo {
    public static final Keva LIZ = Keva.getRepo("ab_repo_cold_boot");

    public static void LIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        int i = C08D7.LIZ;
        int intValue = ABManager.getInstance().getIntValue(true, "im_first_frame_opt", 31744, 63);
        IMLog.i("im_first_frame_opt", "updateKeva:" + intValue);
        keva.storeInt("im_first_frame_opt", intValue);
        IMOptSubThreadExperiment.INSTANCE.updateKeva(keva);
        Lazy lazy = IMPrintStackLogAB.LIZ;
        keva.storeInt("im_print_stack_log", ABManager.getInstance().getIntValue(true, "im_print_stack_log", 31744, 0));
    }
}
