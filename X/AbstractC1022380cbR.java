package X;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* renamed from: X.0cbR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1022380cbR extends AbstractC19821912aE implements InterfaceC1022400cbT, InterfaceC549150LYw, InterfaceC1022390cbS {
    public Function1<? super Boolean, Unit> asyncResultCallBack;
    public final AtomicBoolean isAsyncTaskRunning = new AtomicBoolean(false);
    public final AtomicBoolean asyncResult = new AtomicBoolean(false);
    public final Channel<Boolean> asyncChannel = ChannelKt.Channel$default(-1, null, null, 6, null);

    @Override // X.InterfaceC549150LYw
    public long getTimeout() {
        return 15000L;
    }

    @Override // X.InterfaceC549150LYw
    public Channel<Boolean> getAsyncChannel() {
        return this.asyncChannel;
    }

    @Override // X.InterfaceC549150LYw
    public AtomicBoolean getAsyncResult() {
        return this.asyncResult;
    }

    @Override // X.InterfaceC549150LYw
    public Function1<Boolean, Unit> getAsyncResultCallBack() {
        return this.asyncResultCallBack;
    }

    @Override // X.InterfaceC549150LYw
    public AtomicBoolean isAsyncTaskRunning() {
        return this.isAsyncTaskRunning;
    }

    public void setAsyncResultCallBack(Function1<? super Boolean, Unit> function1) {
        this.asyncResultCallBack = function1;
    }
}
