package X;

import android.content.Context;
import android.media.ImageReader;
import android.os.Handler;
import android.os.RemoteException;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttm.player.AJProducerManager;
import com.ss.ttm.player.TTPlayer;
import com.ss.ttm.player.TTPlayerClient;
import java.util.Iterator;

/* renamed from: X.0wOR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783120wOR extends AbstractC1783130wOS implements InterfaceC1783170wOW {
    public static String LJFF = null;
    public static String LJI = null;
    public static boolean LJII = false;
    public TTPlayer LIZIZ;
    public TTPlayerClient LIZJ;
    public final Context LIZLLL;
    public AsyncContext _async_context;
    public final long LIZ = System.currentTimeMillis();
    public C469290ILs LJ = null;

    @Override // X.AbstractC1783130wOS
    public final void LIZLLL(long j) {
        this.LIZIZ.LJJIL(j);
    }

    public C1783120wOR(Context context) {
        this.LIZLLL = context;
    }

    @Override // X.AbstractC1783130wOS
    public final int LIZIZ(int i, int i2) {
        return this.LIZIZ.LJ(i, i2);
    }

    @Override // X.AbstractC1783130wOS
    public final void LJFF(Surface surface, int i) {
        this.LIZIZ.LJJJJ(i, surface);
    }

    @Override // X.AbstractC1783130wOS
    public final int LIZJ(int i, int i2) {
        try {
            return this.LIZIZ.LJJIIZ(i, i2);
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.TTPlayerRef", "setIntOption", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1;
        }
    }

    @Override // X.AbstractC1783130wOS
    public final void LJ(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler) {
        long j = this.LIZIZ.LIZ;
        synchronized (AJProducerManager.class) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setOnImageAvailableListener,playerId:");
            sb.append(j);
            sb.append(",listener:");
            sb.append(onImageAvailableListener);
            sb.append(",handler:");
            sb.append(handler);
            StringBuilderCache.release(sb);
            if (j == 0) {
                return;
            }
            if (onImageAvailableListener != null) {
                AJProducerManager.LIZ.put(Long.valueOf(j), new C1783110wOQ(onImageAvailableListener, handler));
            } else {
                AJProducerManager.LIZ.remove(Long.valueOf(j));
            }
            Iterator<C1783100wOP> it = AJProducerManager.LIZJ.iterator();
            while (it.hasNext()) {
                C1783100wOP next = it.next();
                if (next.LIZJ == j) {
                    next.LIZ(onImageAvailableListener, handler);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028 A[Catch: all -> 0x0247, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000d, B:9:0x0011, B:11:0x0017, B:12:0x0028, B:14:0x002c, B:16:0x0030, B:17:0x01e8, B:22:0x0203, B:26:0x0226, B:27:0x023e, B:25:0x0217, B:28:0x023f, B:29:0x0246, B:18:0x01f2, B:23:0x0213), top: B:39:0x0003, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[Catch: all -> 0x0247, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000d, B:9:0x0011, B:11:0x0017, B:12:0x0028, B:14:0x002c, B:16:0x0030, B:17:0x01e8, B:22:0x0203, B:26:0x0226, B:27:0x023e, B:25:0x0217, B:28:0x023f, B:29:0x0246, B:18:0x01f2, B:23:0x0213), top: B:39:0x0003, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x023f A[Catch: all -> 0x0247, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000d, B:9:0x0011, B:11:0x0017, B:12:0x0028, B:14:0x002c, B:16:0x0030, B:17:0x01e8, B:22:0x0203, B:26:0x0226, B:27:0x023e, B:25:0x0217, B:28:0x023f, B:29:0x0246, B:18:0x01f2, B:23:0x0213), top: B:39:0x0003, inners: #0, #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized X.C1783120wOR LJI(com.ss.ttm.player.TTPlayerClient r8, android.content.Context r9, X.C469290ILs r10) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1783120wOR.LJI(com.ss.ttm.player.TTPlayerClient, android.content.Context, X.0ILs):X.0wOR");
    }
}
