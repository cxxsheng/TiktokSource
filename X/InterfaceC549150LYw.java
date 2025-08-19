package X;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.Channel;

/* renamed from: X.0LYw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public interface InterfaceC549150LYw {
    Channel<Boolean> getAsyncChannel();

    AtomicBoolean getAsyncResult();

    Function1<Boolean, Unit> getAsyncResultCallBack();

    long getTimeout();

    AtomicBoolean isAsyncTaskRunning();

    void runAsyncTask(C112J c112j);
}
