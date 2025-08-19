package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.v4.process.ProtocolProcessorV4;
import com.bytedance.sync.v4.protocal.BsyncProtocol;
import com.bytedance.sync.v4.protocal.BsyncTopic;
import com.bytedance.sync.v4.protocal.Flag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.14Z5, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14Z5 implements C14ZD {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final LinkedBlockingQueue<C14Z7> b = new LinkedBlockingQueue<>();
    public final C14ZA c;
    public final C14Z9 d;
    public final Context e;

    @Override // X.C14ZD
    public final boolean LIZLLL() {
        synchronized (C14Z5.class) {
            Iterator it = new ArrayList(this.b).iterator();
            while (it.hasNext()) {
                BsyncProtocol bsyncProtocol = ((C14Z7) it.next()).LIZ;
                if (bsyncProtocol != null) {
                    Iterator<BsyncTopic> it2 = bsyncProtocol.topics.iterator();
                    while (it2.hasNext()) {
                        if (it2.next().flag == Flag.Data) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    }

    public static String LJJIIZI(BsyncProtocol bsyncProtocol) {
        if (bsyncProtocol == null) {
            return null;
        }
        try {
            return bsyncProtocol.toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.ne.MsgSenderV4", "toLog", "java/lang/Throwable", ProfileManager.VERSION);
            return " there is an oom exception";
        }
    }

    @Override // X.C14ZD
    public final void LJIILJJIL(C14Z7 c14z7) {
        this.b.offer(c14z7);
        synchronized (this) {
            if (this.a.compareAndSet(false, true)) {
                try {
                    C14Z2.LIZ.LIZIZ(new Object[0]).submit(new C14Z3(this));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sy.v4.ne.NetThreadPool", "submit", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.14Z6] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.14Z4] */
    public C14Z5(Context context, ProtocolProcessorV4 protocolProcessorV4) {
        this.e = context;
        this.d = new C14Z9(context, new C14ZD() { // from class: X.14Z6
            @Override // X.C14ZD
            public final boolean LIZLLL() {
                return false;
            }

            @Override // X.C14ZD
            public final void LJIILJJIL(C14Z7 c14z7) {
                C14ZA c14za = this.a.c;
                if (c14za != null) {
                    c14za.LJIILJJIL(c14z7);
                }
            }
        });
        this.c = new C14ZA(context, protocolProcessorV4, new C14ZD() { // from class: X.14Z4
            @Override // X.C14ZD
            public final boolean LIZLLL() {
                this.a.d.getClass();
                return false;
            }

            @Override // X.C14ZD
            public final void LJIILJJIL(C14Z7 c14z7) {
                this.a.d.LJIILJJIL(c14z7);
            }
        });
    }
}
