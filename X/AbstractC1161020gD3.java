package X;

import Y.ACallableS58S0300000_25;
import bolts.Task;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.base.init.TaskStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gD3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1161020gD3 {
    public abstract Function1<InterfaceC1161120gDD, Unit> LIZ();

    public abstract String LIZLLL();

    public TaskStyle LIZIZ() {
        return TaskStyle.Async;
    }

    public Boolean LIZJ() {
        return Boolean.FALSE;
    }

    public final void LJ(BulletContext context, HandlerC1161040gD5 handlerC1161040gD5) {
        Intrinsics.checkNotNullParameter(context, "context");
        TaskStyle taskStyleLIZIZ = LIZIZ();
        if (taskStyleLIZIZ != null) {
            int i = C1161060gD7.LIZ[taskStyleLIZIZ.ordinal()];
            if (i != 1 && i != 2) {
                return;
            }
            Task.callInBackground(new ACallableS58S0300000_25(this, context, handlerC1161040gD5, 5));
        }
    }
}
