package X;

import com.squareup.okhttp.internal.framed.ErrorCode;
import java.io.IOException;
import java.net.SocketTimeoutException;
import okio.AsyncTimeout;

/* renamed from: X.1A8C, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A8C extends AsyncTimeout {
    public final /* synthetic */ C1A8E LIZ;

    @Override // okio.AsyncTimeout
    public final void timedOut() {
        this.LIZ.LJ(ErrorCode.CANCEL);
    }

    public final void exitAndThrowIfTimedOut() throws IOException {
        if (!exit()) {
        } else {
            throw newTimeoutException(null);
        }
    }

    public C1A8C(C1A8E c1a8e) {
        this.LIZ = c1a8e;
    }

    @Override // okio.AsyncTimeout
    public final IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
