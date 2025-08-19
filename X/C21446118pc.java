package X;

import Y.AContinuationS688S0100000_44;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.ImTaskQueueManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.QueueType;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.18pc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21446118pc implements InterfaceC579730Mhk, InterfaceC1745180vPF {
    public final /* synthetic */ RunnableC21445918pa a;

    @Override // X.InterfaceC1745180vPF
    public final void LIZ() {
        this.a.LIZJ();
    }

    public C21446118pc(RunnableC21445918pa runnableC21445918pa) {
        this.a = runnableC21445918pa;
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        this.a.LIZIZ(c558620Lon);
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
        RunnableC21445918pa runnableC21445918pa = this.a;
        synchronized (runnableC21445918pa) {
            Iterator it = ((ArrayList) runnableC21445918pa.f).iterator();
            while (it.hasNext()) {
                ((InterfaceC21446318pe) it.next()).LIZIZ(d);
            }
        }
    }

    @Override // X.InterfaceC579730Mhk
    public final void LJIIJ(EncryptUrlModel encryptUrlModel, EncryptedVideoContent encryptedVideoContent, String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRealUpload uploadVideoPath ");
        sb.append(str);
        IMLog.i("VideoUploadProcess-im-media", StringBuilderCache.release(sb));
        RunnableC21445918pa runnableC21445918pa = this.a;
        synchronized (runnableC21445918pa) {
            runnableC21445918pa.k = str;
            runnableC21445918pa.l = encryptedVideoContent;
            runnableC21445918pa.f4477m = encryptUrlModel;
            runnableC21445918pa.n = Boolean.valueOf(z);
            ConcurrentHashMap<QueueType, CopyOnWriteArrayList<Runnable>> concurrentHashMap = ImTaskQueueManager.LIZ;
            ImTaskQueueManager.LIZIZ(QueueType.QUEUE_ALL_SCENE, runnableC21445918pa);
            Iterator it = ((ArrayList) runnableC21445918pa.f).iterator();
            while (it.hasNext()) {
                ((InterfaceC21446318pe) it.next()).LJIIJ(encryptUrlModel, encryptedVideoContent, str, z);
            }
            ((ArrayList) runnableC21445918pa.f).clear();
            runnableC21445918pa.g = 0;
            Task.delay(800L).continueWith(new AContinuationS688S0100000_44(runnableC21445918pa, 4), ImThreadManager.LIZ());
        }
    }
}
