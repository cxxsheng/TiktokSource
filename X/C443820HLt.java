package X;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushBody;
import com.bytedance.push.notification.PushMsgHandler;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0HLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443820HLt implements InterfaceC443840HLv, Handler.Callback {
    public WeakHandler b;
    public Context c;
    public boolean d;
    public LocalSettings e;
    public final C443830HLu a = new C443830HLu();
    public final AtomicBoolean f = new AtomicBoolean(false);

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final synchronized void LJ() {
        if (this.c == null) {
            this.c = C0HAY.LIZ;
            C440770HAa c440770HAaLIZJ = C440770HAa.LIZJ();
            c440770HAaLIZJ.LIZ(this);
            this.b = c440770HAaLIZJ.a;
            this.e = (LocalSettings) C0HTK.LIZ(this.c, LocalSettings.class);
            this.d = ((PushOnlineSettings) C0HTK.LIZ(this.c, PushOnlineSettings.class)).LJJJJJ();
        }
    }

    public final void LIZLLL() {
        LJ();
        List<C443810HLs> listLIZJ = C443750HLm.LIZLLL(this.c).LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onPushStart] allMessageNotShown size is ");
        ArrayList arrayList = (ArrayList) listLIZJ;
        sb.append(arrayList.size());
        C0HZA.LIZIZ("MessageSpreadOutServiceImpl", StringBuilderCache.release(sb));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C443810HLs c443810HLs = (C443810HLs) it.next();
            if (!LJFF(c443810HLs)) {
                ((PushMsgHandler) C0HZ3.LJIJJLI.LJIIJJI()).LIZIZ(c443810HLs);
            }
        }
    }

    public final synchronized void LJI() {
        C443810HLs c443810HLsPeek = this.a.LIZ.peek();
        if (c443810HLsPeek != null) {
            if (this.f.compareAndSet(false, true)) {
                long jLIZIZ = LIZIZ(c443810HLsPeek);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[startInMessageLopper] show message after ");
                sb.append(jLIZIZ);
                sb.append(" mill");
                C0HZA.LIZIZ("MessageSpreadOutServiceImpl", StringBuilderCache.release(sb));
                this.b.sendMessageDelayed(this.b.obtainMessage(2081615, c443810HLsPeek), jLIZIZ);
            } else {
                C0HZA.LIZIZ("MessageSpreadOutServiceImpl", "[startInMessageLopper] earliestMessage is not null but mHandler has MSG_WHAT_CHECK_CLIENT_STATUS");
            }
        } else {
            C0HZA.LIZIZ("MessageSpreadOutServiceImpl", "[startInMessageLopper] earliestMessage is null");
        }
    }

    public static long LIZJ(C443810HLs c443810HLs) {
        if (c443810HLs.LJJ().F < 0) {
            return 0L;
        }
        long jCurrentTimeMillis = (C0HBG.LIZ().f + (c443810HLs.LJJ().F * 1000)) - System.currentTimeMillis();
        if (jCurrentTimeMillis <= 0) {
            return 0L;
        }
        return jCurrentTimeMillis;
    }

    public final long LIZIZ(C443810HLs c443810HLs) {
        long j = 0;
        if (c443810HLs.LJJ().E >= 0) {
            long jLJIILL = (this.e.LJIILL() + (c443810HLs.LJJ().E * 1000)) - System.currentTimeMillis();
            if (jLJIILL > 0) {
                j = jLJIILL;
            }
        }
        long jLIZJ = LIZJ(c443810HLs);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getMessageShowTimeInterval] messageShowTimeIntervalFromLastMsgShow:");
        sb.append(j);
        sb.append(" messageShowTimeIntervalFromLastForeground:");
        sb.append(jLIZJ);
        C0HZA.LIZIZ("MessageSpreadOutServiceImpl", StringBuilderCache.release(sb));
        return Math.max(j, jLIZJ);
    }

    public final boolean LJFF(C443810HLs c443810HLs) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[spreadOut] minDisplayInterval：");
        sb.append(c443810HLs.LJJ().E);
        C0HZA.LIZIZ("MessageSpreadOutServiceImpl", StringBuilderCache.release(sb));
        if (c443810HLs.LJJ().E <= 0 && c443810HLs.LJJ().F <= 0) {
            return false;
        }
        LJ();
        if (!this.d) {
            C0HZA.LIZIZ("MessageSpreadOutServiceImpl", "[spreadOut] not spread out message because settings of mAllowSpreadOutMessage is false");
            return false;
        }
        C443830HLu c443830HLu = this.a;
        synchronized (c443830HLu) {
            c443830HLu.LIZ.add(c443810HLs);
        }
        LJI();
        return true;
    }

    public final boolean LIZ(Message message) {
        boolean z;
        if (message.what != 2081615) {
            return false;
        }
        this.f.compareAndSet(true, false);
        C443810HLs c443810HLs = (C443810HLs) message.obj;
        if (c443810HLs != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[handleMessage of MSG_WHAT_CHECK_CLIENT_STATUS] show message ");
            sb.append(c443810HLs.c);
            C0HZA.LIZIZ("MessageSpreadOutServiceImpl", StringBuilderCache.release(sb));
            if (LIZJ(c443810HLs) <= 0) {
                PushBody pushBodyLJJ = c443810HLs.LJJ();
                if (pushBodyLJJ.B < System.currentTimeMillis()) {
                    C0HZA.LIZIZ("MessageSpreadOutServiceImpl", "[showMessageNow] message expired , not show !");
                    z = true;
                } else {
                    this.e.LLLLIILL(System.currentTimeMillis());
                    z = false;
                }
                C443830HLu c443830HLu = this.a;
                synchronized (c443830HLu) {
                    c443830HLu.LIZ.remove(c443810HLs);
                }
                ((PushMsgHandler) C0HZ3.LJIJJLI.LJIIJJI()).LJIIIZ(c443810HLs.a, pushBodyLJJ, c443810HLs.e, true, z, null, c443810HLs.c);
            }
            LJI();
            return true;
        }
        C0HZA.LJ("MessageSpreadOutServiceImpl", "[handleMessage of MSG_WHAT_CHECK_CLIENT_STATUS] message is null");
        return true;
    }
}
