package X;

import com.bytedance.android.ec.core.anchorv3.PdpMessageOptImageHelper;
import com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345080DXz {
    public static void LIZ(Object controller, Executor executor) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        try {
            if (controller instanceof SlcPipelineDraweeController) {
                SlcPipelineDraweeController slcPipelineDraweeController = (SlcPipelineDraweeController) controller;
                if (executor == null) {
                    executor = PdpMessageOptImageHelper.LJFF;
                }
                slcPipelineDraweeController.setUiThreadImmediateExecutor(executor);
                return;
            }
            Field value = PdpMessageOptImageHelper.LJ.getValue();
            if (value != null) {
                if (executor == null) {
                    executor = PdpMessageOptImageHelper.LJFF;
                }
                value.set(controller, executor);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.anc.pdp37", "chafre4exe2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
