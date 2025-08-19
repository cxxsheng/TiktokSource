package X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0WOH, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WOH implements ServiceConnection {
    public AsyncContext _async_context;
    public final AtomicBoolean a = new AtomicBoolean(false);

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
