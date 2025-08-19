package X;

import Y.AContinuationS688S0100000_44;
import bolts.Task;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.ImTaskQueueManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.QueueType;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18pd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class RunnableC21446218pd implements Runnable, InterfaceC21446318pe {
    public CallbackRunnable _d_p;
    public final String a;
    public final StoryVideoContent b;
    public final boolean c;
    public final CopyOnWriteArrayList<InterfaceC21446318pe> d;

    @Override // X.InterfaceC21446318pe
    public final void LJIJ() {
        Iterator<InterfaceC21446318pe> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LJIJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006b A[PHI: r3 r4 r5
      0x006b: PHI (r3v4 java.lang.Integer) = (r3v2 java.lang.Integer), (r3v5 java.lang.Integer) binds: [B:75:0x0145, B:27:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r4v6 java.lang.Integer) = (r4v4 java.lang.Integer), (r4v7 java.lang.Integer) binds: [B:75:0x0145, B:27:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r5v8 java.lang.Integer) = (r5v6 java.lang.Integer), (r5v9 java.lang.Integer) binds: [B:75:0x0145, B:27:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011a A[PHI: r4 r5
      0x011a: PHI (r4v1 java.lang.Integer) = (r4v0 java.lang.Integer), (r4v2 java.lang.Integer) binds: [B:63:0x0116, B:78:0x014a] A[DONT_GENERATE, DONT_INLINE]
      0x011a: PHI (r5v3 java.lang.Integer) = (r5v1 java.lang.Integer), (r5v4 java.lang.Integer) binds: [B:63:0x0116, B:78:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012e A[PHI: r3 r4 r5
      0x012e: PHI (r3v1 java.lang.Integer) = (r3v0 java.lang.Integer), (r3v2 java.lang.Integer) binds: [B:68:0x012a, B:75:0x0145] A[DONT_GENERATE, DONT_INLINE]
      0x012e: PHI (r4v3 java.lang.Integer) = (r4v1 java.lang.Integer), (r4v4 java.lang.Integer) binds: [B:68:0x012a, B:75:0x0145] A[DONT_GENERATE, DONT_INLINE]
      0x012e: PHI (r5v5 java.lang.Integer) = (r5v3 java.lang.Integer), (r5v6 java.lang.Integer) binds: [B:68:0x012a, B:75:0x0145] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0144 A[PHI: r4 r5
      0x0144: PHI (r4v4 java.lang.Integer) = (r4v1 java.lang.Integer), (r4v1 java.lang.Integer), (r4v7 java.lang.Integer), (r4v7 java.lang.Integer) binds: [B:65:0x0122, B:67:0x0128, B:24:0x005f, B:26:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r5v6 java.lang.Integer) = (r5v3 java.lang.Integer), (r5v3 java.lang.Integer), (r5v9 java.lang.Integer), (r5v9 java.lang.Integer) binds: [B:65:0x0122, B:67:0x0128, B:24:0x005f, B:26:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0149 A[PHI: r5
      0x0149: PHI (r5v4 java.lang.Integer) = (r5v1 java.lang.Integer), (r5v1 java.lang.Integer), (r5v10 java.lang.Integer), (r5v10 java.lang.Integer) binds: [B:60:0x010e, B:62:0x0114, B:19:0x004b, B:21:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0166  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC21446218pd.run():void");
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
        Iterator<InterfaceC21446318pe> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(d);
        }
    }

    @Override // X.InterfaceC21446318pe
    public final void LJI(C1744930vOq c1744930vOq) {
        Iterator<InterfaceC21446318pe> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LJI(c1744930vOq);
        }
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        Task.delay(0L).continueWith(new AContinuationS688S0100000_44(this, 3), ImThreadManager.LIZ());
        Iterator<InterfaceC21446318pe> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(c558620Lon);
        }
        this.d.clear();
    }

    @Override // X.InterfaceC21446318pe
    public final void LJIIL(UrlModel urlModel, String str) {
        Iterator<InterfaceC21446318pe> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LJIIL(urlModel, str);
        }
    }

    public RunnableC21446218pd(String key, String rawVideoPath, StoryVideoContent content, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rawVideoPath, "rawVideoPath");
        Intrinsics.checkNotNullParameter(content, "content");
        this.a = rawVideoPath;
        this.b = content;
        this.c = z;
        this.d = new CopyOnWriteArrayList<>();
    }

    @Override // X.InterfaceC579730Mhk
    public final void LJIIJ(EncryptUrlModel encryptUrlModel, EncryptedVideoContent encryptedVideoContent, String str, boolean z) {
        ConcurrentHashMap<QueueType, CopyOnWriteArrayList<Runnable>> concurrentHashMap = ImTaskQueueManager.LIZ;
        ImTaskQueueManager.LIZIZ(QueueType.QUEUE_ALL_SCENE, this);
        Iterator<InterfaceC21446318pe> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LJIIJ(encryptUrlModel, encryptedVideoContent, str, z);
        }
        this.d.clear();
        Task.delay(800L).continueWith(new AContinuationS688S0100000_44(this, 3), ImThreadManager.LIZ());
    }
}
