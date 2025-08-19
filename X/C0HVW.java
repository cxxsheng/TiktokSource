package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.PushClient;
import com.vivo.push.restructure.request.IPushRequestCallback;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.0HVW, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HVW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Boolean[] c;
    public final /* synthetic */ CountDownLatch d;
    public final /* synthetic */ String[] e;

    @Override // java.lang.Runnable
    public final void run() {
        PushClient.getInstance(this.a).addProfileId(this.b, new IPushRequestCallback<Integer>() { // from class: X.0HVV
            @Override // com.vivo.push.restructure.request.IPushRequestCallback
            public final void onSuccess(Integer num) {
                C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[setProfileId]success set profile id:");
                sb.append(num);
                String strRelease = StringBuilderCache.release(sb);
                c447270HZa.getClass();
                C0HZA.LIZIZ("VivoPush", strRelease);
                C0HVW c0hvw = this.LIZ;
                c0hvw.c[0] = Boolean.TRUE;
                c0hvw.d.countDown();
            }

            @Override // com.vivo.push.restructure.request.IPushRequestCallback
            public final void onError(int i) {
                this.LIZ.c[0] = Boolean.FALSE;
                C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[setProfileId]failed set profile id:");
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                c447270HZa.getClass();
                C0HZA.LJ("VivoPush", strRelease);
                String[] strArr = this.LIZ.e;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("vv error:");
                sb2.append(i);
                strArr[0] = StringBuilderCache.release(sb2);
                this.LIZ.d.countDown();
            }
        });
    }

    public C0HVW(Context context, String str, Boolean[] boolArr, CountDownLatch countDownLatch, String[] strArr) {
        this.a = context;
        this.b = str;
        this.c = boolArr;
        this.d = countDownLatch;
        this.e = strArr;
    }
}
