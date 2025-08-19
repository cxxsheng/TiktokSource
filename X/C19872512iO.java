package X;

import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.12iO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19872512iO {
    public boolean LIZ(int i, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exception=");
        sb.append(th.getMessage());
        sb.append(" retryCount=");
        sb.append(i);
        ALogger.w("ObservableRetryFunction", StringBuilderCache.release(sb));
        if (!(th instanceof NetworkErrorException)) {
            return false;
        }
        NetworkErrorException networkErrorException = (NetworkErrorException) th;
        if (networkErrorException.getStatusCode() < 500 || networkErrorException.getStatusCode() > 599) {
            return false;
        }
        return true;
    }
}
