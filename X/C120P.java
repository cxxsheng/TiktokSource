package X;

import com.ss.android.ugc.aweme.update.UpdateHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;

/* renamed from: X.120P, reason: invalid class name */
/* loaded from: classes35.dex */
public class C120P extends TransmitThread {
    public CallbackRunnable _d_p;
    public volatile boolean u = false;
    public volatile boolean v;
    public volatile boolean w;
    public final C1291820jc1 x;
    public final IBDNetworkTagContextProvider y;
    public final /* synthetic */ UpdateHelper z;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0199 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0109 A[PHI: r11
      0x0109: PHI (r11v7 int) = (r11v16 int), (r11v17 int) binds: [B:35:0x00f6, B:27:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012a A[Catch: Exception -> 0x0170, TryCatch #0 {Exception -> 0x0170, blocks: (B:39:0x0114, B:40:0x0124, B:42:0x012a, B:43:0x0134, B:45:0x013a, B:46:0x0144, B:48:0x0148, B:50:0x0154, B:51:0x0163, B:36:0x00f8), top: B:129:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013a A[Catch: Exception -> 0x0170, TryCatch #0 {Exception -> 0x0170, blocks: (B:39:0x0114, B:40:0x0124, B:42:0x012a, B:43:0x0134, B:45:0x013a, B:46:0x0144, B:48:0x0148, B:50:0x0154, B:51:0x0163, B:36:0x00f8), top: B:129:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0148 A[Catch: Exception -> 0x0170, TryCatch #0 {Exception -> 0x0170, blocks: (B:39:0x0114, B:40:0x0124, B:42:0x012a, B:43:0x0134, B:45:0x013a, B:46:0x0144, B:48:0x0148, B:50:0x0154, B:51:0x0163, B:36:0x00f8), top: B:129:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1006
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C120P.LIZLLL():void");
    }

    public C120P(UpdateHelper updateHelper, boolean z, IBDNetworkTagContextProvider iBDNetworkTagContextProvider) {
        this.z = updateHelper;
        this.x = new C1291820jc1(updateHelper, updateHelper.LIZLLL);
        this.v = z;
        this.y = iBDNetworkTagContextProvider;
    }
}
