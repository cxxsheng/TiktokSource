package X;

import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.coloros.OpPushAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Observable;
import java.util.Observer;

/* renamed from: X.0HVN, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HVN implements Observer {
    public final /* synthetic */ long[] a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ RequestResultCallback d;
    public final /* synthetic */ OpPushAdapter e;

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("app status changed,isInBackGround:");
        sb.append(zBooleanValue);
        C0HZA.LIZIZ("OpPush", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            this.a[0] = System.currentTimeMillis();
            C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HVM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.a[0] > 0) {
                        C0HZA.LIZIZ("OpPush", "find valid app status change");
                        this.a.e.appStatusHasChange = true;
                        C0HVN c0hvn = this.a;
                        OpPushAdapter opPushAdapter = c0hvn.e;
                        if (opPushAdapter.hasShowing) {
                            opPushAdapter.onGuideRequestResult(c0hvn.b, c0hvn.c, "op", true, "success", c0hvn.d);
                            return;
                        }
                        return;
                    }
                    C0HZA.LIZIZ("OpPush", "invalid app status change,sys dialog show failed");
                    C0HVN c0hvn2 = this.a;
                    c0hvn2.e.onGuideRequestResult(c0hvn2.b, c0hvn2.c, "op", false, "invalid app status change", c0hvn2.d);
                    this.a.e.hasShowing = false;
                }
            }, 1000L);
        } else {
            this.a[0] = 0;
        }
    }

    public C0HVN(OpPushAdapter opPushAdapter, long[] jArr, String str, int i, RequestResultCallback requestResultCallback) {
        this.e = opPushAdapter;
        this.a = jArr;
        this.b = str;
        this.c = i;
        this.d = requestResultCallback;
    }
}
