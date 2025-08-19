package cn.ever.cloud.android.services.task.entity;

import cn.ever.cloud.android.services.task.entity.Command;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;

/* loaded from: classes6.dex */
public final class ScheduleSignal {
    public final Channel<Command> inner;

    public ScheduleSignal(Channel<Command> inner) {
        Intrinsics.checkNotNullParameter(inner, "inner");
        this.inner = inner;
    }

    public final Object notify(Continuation<? super Unit> continuation) {
        Object objSend = this.inner.send(new Command.ScheduleCommand(), continuation);
        if (objSend == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objSend;
        }
        return Unit.INSTANCE;
    }
}
