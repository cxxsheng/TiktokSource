package X;

import X.C0V1A;
import com.bytedance.sdk.account.api.call.BaseApiResponse;

/* renamed from: X.0V19, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V19<T extends C0V1A> extends BaseApiResponse {
    public final T LIZ;

    public C0V19(boolean z, int i, T t2) {
        super(z, i);
        this.LIZ = t2;
        this.error = t2.LIZ;
        this.errorMsg = t2.LIZIZ;
    }
}
