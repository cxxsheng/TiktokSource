package X;

import com.bytedance.ies.popviewmanager.BasePopViewTask;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;

/* renamed from: X.12aZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19824012aZ<PopView> extends BasePopViewTask<PopView> implements InterfaceC1022400cbT, InterfaceC549150LYw, InterfaceC1022390cbS {
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final Channel<Boolean> d = ChannelKt.Channel$default(-1, null, null, 6, null);

    @Override // X.InterfaceC549150LYw
    public final Function1<Boolean, Unit> getAsyncResultCallBack() {
        return null;
    }

    @Override // X.InterfaceC549150LYw
    public long getTimeout() {
        return 15000L;
    }

    @Override // X.InterfaceC549150LYw
    public final Channel<Boolean> getAsyncChannel() {
        return this.d;
    }

    @Override // X.InterfaceC549150LYw
    public final AtomicBoolean getAsyncResult() {
        return this.c;
    }

    @Override // X.InterfaceC549150LYw
    public final AtomicBoolean isAsyncTaskRunning() {
        return this.b;
    }

    public final void finalize() {
        ReceiveChannel.DefaultImpls.cancel$default(this.d, null, 1, null);
    }
}
