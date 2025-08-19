package X;

import android.os.Bundle;
import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.third.PushManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0HAW, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HAW {
    public final int LIZ;
    public String LIZIZ;
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final /* synthetic */ C0HAV LIZLLL;

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[retryFailed]pushType:");
        sb.append(this.LIZ);
        sb.append(" retryReason:");
        sb.append(str);
        C0HZA.LJI("TokenRetryTask", StringBuilderCache.release(sb));
        C0HZ3.LJIJJLI.LJIILIIL().onTokenRetryResult(this.LIZ, false, str);
        this.LIZJ.set(false);
        this.LIZIZ = null;
    }

    public final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[startRetry]pushType:");
        sb.append(this.LIZ);
        sb.append(" retryReason:");
        sb.append(str);
        sb.append(" mRetrying:");
        sb.append(this.LIZJ);
        sb.append(" mRetryingReason:");
        sb.append(this.LIZIZ);
        C0HZA.LJI("TokenRetryTask", StringBuilderCache.release(sb));
        if (this.LIZJ.compareAndSet(false, true)) {
            this.LIZIZ = str;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[retryForEnterBackground]retry token register because ");
            sb2.append(str);
            C0HZA.LJI("TokenRetryTask", StringBuilderCache.release(sb2));
            PushManager.inst().registerPush(C0HAY.LIZ, this.LIZ);
            C0HZ3.LJIJJLI.LJIILIIL().onTokenRetry(this.LIZ, str);
            long j = this.LIZLLL.a.LIZIZ * 1000;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[retryForEnterBackground]send token register timeout message after ");
            sb3.append(j);
            C0HZA.LJI("TokenRetryTask", StringBuilderCache.release(sb3));
            WeakHandler weakHandler = C440770HAa.LIZJ().a;
            Message messageObtainMessage = weakHandler.obtainMessage(20250116, Integer.valueOf(this.LIZ));
            Bundle bundle = new Bundle();
            bundle.putString("retry_reason", str);
            messageObtainMessage.setData(bundle);
            weakHandler.sendMessageDelayed(messageObtainMessage, j);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[retryForEnterBackground]do nothing because mRetryingReason:");
        sb4.append(this.LIZIZ);
        C0HZA.LJI("TokenRetryTask", StringBuilderCache.release(sb4));
    }

    public C0HAW(C0HAV c0hav, int i) {
        this.LIZLLL = c0hav;
        this.LIZ = i;
    }
}
