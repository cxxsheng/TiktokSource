package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.bytedance.ies.ugc.aweme.classroom.background.audio.BackgroundAudioService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AzN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201621AzN {
    public BinderC2201641AzP LIZ;
    public Runnable LIZIZ;
    public final ServiceConnectionC2201611AzM LIZJ;
    public final Context LIZLLL;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1AzM] */
    public C2201621AzN(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZLLL = context;
        this.LIZJ = new ServiceConnection() { // from class: X.1AzM
            public AsyncContext _async_context;

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                C2201621AzN c2201621AzN = this.a;
                c2201621AzN.LIZ = null;
                c2201621AzN.LIZIZ = null;
            }

            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                BinderC2201641AzP binderC2201641AzP;
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    C2201621AzN c2201621AzN = this.a;
                    if (iBinder instanceof BinderC2201641AzP) {
                        binderC2201641AzP = (BinderC2201641AzP) iBinder;
                    } else {
                        binderC2201641AzP = BackgroundAudioService.h;
                    }
                    c2201621AzN.LIZ = binderC2201641AzP;
                    Runnable runnable = c2201621AzN.LIZIZ;
                    if (runnable != null) {
                        runnable.run();
                    }
                    this.a.LIZIZ = null;
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
    }
}
