package X;

import android.os.Handler;
import android.os.Message;
import com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.NoNetDetectHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0i7D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class HandlerC1234280i7D extends TransmitHandler {
    public final Handler r;

    public HandlerC1234280i7D(Handler handler) {
        this.r = handler;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            super.handleMessage(message);
            NoNetDetectHelper.LJII = null;
            this.r.handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }
}
