package X;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.log.BdpAppLogServiceImpl;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HCK, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HCK implements Runnable {
    public static final C1HCK a = new C1HCK();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C1HCQ c1hcqPoll;
        String str;
        BlockALog.LJIIIZ.set(true);
        while (true) {
            try {
                if (BlockALog.LJIIJJI > SystemClock.elapsedRealtime() || (c1hcqPoll = BlockALog.LJI.poll()) == null) {
                    break;
                }
                String strLIZJ = c1hcqPoll.LIZJ.LIZJ;
                if (strLIZJ == null) {
                    strLIZJ = BdpAppLogServiceImpl.LIZJ(c1hcqPoll.LIZIZ);
                }
                String strLIZIZ = c1hcqPoll.LIZJ.LIZLLL;
                if (strLIZIZ != null) {
                    str = "msg.asyncLog.msg";
                } else {
                    strLIZIZ = BdpAppLogServiceImpl.LIZIZ(c1hcqPoll.LIZLLL);
                    str = "createLog(msg.message)";
                }
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, str);
                BdpLogService bdpLogServiceLIZ = BlockALog.LIZ();
                int i = c1hcqPoll.LIZ;
                C1HCJ c1hcj = c1hcqPoll.LIZJ;
                bdpLogServiceLIZ.writeAsyncLog(i, strLIZJ, strLIZIZ, c1hcj.LIZ, c1hcj.LIZIZ);
            } finally {
                try {
                } finally {
                }
            }
        }
    }
}
