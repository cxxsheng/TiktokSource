package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yOY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860070yOY {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(WorkBenchModel model, Context context, Integer num) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        if (UnitExtensionKt.LIZ(model.getIfNewWorkBench()) && !TextUtils.isEmpty(model.getNewWorkBenchSchema())) {
            try {
                C1726060uuP.LIZJ(model.getNewWorkBenchSchema(), "work_bench", "smart_router");
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.wor2.wor17", "juint7worben1", "java/lang/Exception", ProfileManager.VERSION);
                C1436705d4.LIZ(context, num);
                return;
            }
        }
        C1436705d4.LIZ(context, num);
    }
}
