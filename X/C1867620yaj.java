package X;

import com.bytedance.im.core.model.IMError;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yaj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1867620yaj implements IMProxyError {
    public final IMError LIZ;

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError
    public final long getCheck() {
        return this.LIZ.getCheck();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError
    public final String getCheckMsg() {
        return this.LIZ.getCheckMsg();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError
    public final int getCode() {
        return this.LIZ.getCode();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError
    public final int getStatus() {
        return this.LIZ.getStatus();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError
    public final String getStatusMsg() {
        return this.LIZ.getStatusMsg();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError
    public final Throwable getThrowable() {
        return this.LIZ.getThrowable();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError
    public final String getLogId() {
        String logId = this.LIZ.getLogId();
        if (logId == null) {
            return "";
        }
        return logId;
    }

    public final String toString() {
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C1867620yaj(IMError imError) {
        Intrinsics.checkNotNullParameter(imError, "imError");
        this.LIZ = imError;
    }
}
