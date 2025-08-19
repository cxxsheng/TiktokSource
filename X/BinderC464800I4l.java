package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.msp.kit.base.ICallback;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.0I4l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class BinderC464800I4l extends ICallback.Stub {
    public final CountDownLatch a = new CountDownLatch(1);
    public String b = "no data";

    @Override // com.heytap.msp.kit.base.ICallback
    public final void onSuccess(String str) {
        this.b = str;
        this.a.countDown();
    }

    @Override // com.heytap.msp.kit.base.ICallback
    public final void onFail(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code:");
        sb.append(i);
        sb.append(",fail:");
        sb.append(str);
        this.b = StringBuilderCache.release(sb);
        this.a.countDown();
    }
}
