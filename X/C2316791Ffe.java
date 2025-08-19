package X;

import bytekn.foundation.task.TaskStrategyType;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ffe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2316791Ffe {
    public final C2316531FfE LIZ;

    public C2316791Ffe(C708990Rkk taskManagerConfig, InterfaceExecutorC20350214dF executor) {
        Intrinsics.checkNotNullParameter(taskManagerConfig, "taskManagerConfig");
        Intrinsics.checkNotNullParameter(executor, "executor");
        C2316781Ffd c2316781Ffd = new C2316781Ffd();
        c2316781Ffd.LIZJ(TaskStrategyType.DOWNLOAD, taskManagerConfig.LIZ);
        c2316781Ffd.LIZJ(TaskStrategyType.PRELOAD, taskManagerConfig.LIZIZ);
        c2316781Ffd.LIZJ(TaskStrategyType.IO, UserPublishActiveness.INVALID_VALUE);
        float f = taskManagerConfig.LIZJ;
        if (f >= 0.0f) {
            c2316781Ffd.LIZJ = f;
        }
        this.LIZ = new C2316531FfE(executor, c2316781Ffd);
    }

    public final void LIZ(TaskStrategyType type, InterfaceC2316841Ffj task, C2316831Ffi c2316831Ffi) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(task, "task");
        task.LIZ(type);
        this.LIZ.LIZIZ(task, c2316831Ffi);
    }
}
