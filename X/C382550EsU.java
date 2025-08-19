package X;

import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.socialrelation.model.SRException;

/* renamed from: X.0EsU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382550EsU {
    public static SRException LIZ(Throwable th) {
        if (th == null) {
            return new SRException(0, 0, "error no msg");
        }
        if (th instanceof SRException) {
            return (SRException) th;
        }
        if (th instanceof ApiException) {
            ApiException apiException = (ApiException) th;
            return new SRException(1001, apiException.getErrorCode(), apiException.getMessage());
        }
        if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            return new SRException(1002, cronetIOException.getStatusCode(), cronetIOException.getMessage());
        }
        return new SRException(0, 0, th.getMessage());
    }
}
