package X;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0JMK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JMK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BdpAppContext a;
    public final /* synthetic */ C0JMS b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Activity d;
    public final /* synthetic */ Runnable e;
    public final /* synthetic */ C0JMJ f;

    /* JADX WARN: Not initialized variable reg: 0, insn: 0x00c5: IGET (r0 I:X.0JMS) = (r0 I:X.0JMK) (LINE:393413) X.0JMK.b X.0JMS, block:B:26:0x00ba */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0JMK] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r0;
        try {
            C0JJ3 hostClientUserInfo = ((UserInfoManager) this.a.getService(UserInfoManager.class)).getHostClientUserInfo();
            if (!hostClientUserInfo.LJFF) {
                BdpLogger.i("ReenterHelper", "no login");
                this.b.LIZ(false);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C0JMQ c0jmqLJ = C491150J7u.LIZ.LIZIZ.LJ(this.c);
            C0JMJ c0jmj = this.f;
            BdpAppContext bdpAppContext = this.a;
            c0jmj.getClass();
            int iLIZ = C0JMJ.LIZ(bdpAppContext, jCurrentTimeMillis, c0jmqLJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showStatus:");
            sb.append(iLIZ);
            BdpLogger.i("ReenterHelper", StringBuilderCache.release(sb));
            if (c0jmqLJ == null) {
                c0jmqLJ = new C0JMQ();
            }
            C0JMJ c0jmj2 = this.f;
            String str = this.c;
            long j = c0jmqLJ.LIZJ;
            int i = c0jmqLJ.LIZLLL;
            short s = c0jmqLJ.LIZ;
            c0jmj2.getClass();
            C0JMJ.LIZJ(str, jCurrentTimeMillis, j, i, s, iLIZ);
            if (-1 == iLIZ) {
                this.b.LIZ(false);
                return;
            }
            C0JML c0jml = new C0JML(this, hostClientUserInfo);
            if (iLIZ == 1) {
                this.f.LIZIZ(this.a, this.d, 1, this.c, hostClientUserInfo.LJIIIIZZ, c0jml);
                this.b.LIZ(true);
            } else if (iLIZ == 2) {
                this.f.LIZIZ(this.a, this.d, 2, this.c, hostClientUserInfo.LJIIIIZZ, c0jml);
                this.b.LIZ(true);
            } else {
                this.b.LIZ(false);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mi.me.ree1.ReenterHelper$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            r0.b.LIZ(false);
        }
    }

    public C0JMK(C0JMJ c0jmj, BdpAppContext bdpAppContext, C0JMR c0jmr, String str, Activity activity, Runnable runnable) {
        this.f = c0jmj;
        this.a = bdpAppContext;
        this.b = c0jmr;
        this.c = str;
        this.d = activity;
        this.e = runnable;
    }
}
