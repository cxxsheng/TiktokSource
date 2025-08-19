package X;

import android.os.Message;
import com.bytedance.ies.im.core.exp.TimeSyncExperiment;
import com.bytedance.im.core.model.RequestTimestampModel;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0vSB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747000vSB extends AbstractC1745350vPW implements IHandle {
    public static final C1747000vSB b = new C1747000vSB();
    public static volatile int c;
    public static volatile long d;
    public static volatile Long e;
    public static volatile Long f;

    public final long LIZ() {
        Long l = f;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // com.bytedance.im.core.utils.IHandle
    public final void handleMsg(Message message) {
        Integer numValueOf;
        RequestTimestampModel requestTimestampModel;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null && numValueOf.intValue() == 19970116) {
            Object obj = message.obj;
            if ((obj instanceof RequestTimestampModel) && (requestTimestampModel = (RequestTimestampModel) obj) != null) {
                long j = requestTimestampModel.clientEndTime;
                long j2 = requestTimestampModel.clientStartTime;
                long j3 = j - j2;
                long j4 = requestTimestampModel.serverExecutionEndTime;
                long j5 = requestTimestampModel.serverArrivedTime;
                long j6 = j4 - j5;
                long j7 = 2;
                long j8 = (j3 - j6) / j7;
                long j9 = j5 - (j2 + j8);
                if (((Boolean) TimeSyncExperiment.LIZ.getValue()).booleanValue()) {
                    long j10 = requestTimestampModel.serverExecutionEndTime - (requestTimestampModel.clientEndTime - j8);
                    C20437814rN.LIZLLL();
                    C20437914rO c20437914rO = C20437914rO.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sync Client timestamp ,lastDeltaUp:");
                    sb.append(j9);
                    sb.append(", lastDeltaDown:");
                    sb.append(j10);
                    c20437914rO.LIZJ("TimeSyncService", StringBuilderCache.release(sb));
                    j9 = (j9 + j10) / j7;
                }
                f = Long.valueOf(j9);
                c++;
                d += j9;
                e = Long.valueOf(d / c);
                C20437814rN.LIZLLL();
                C20437914rO c20437914rO2 = C20437914rO.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("threadName=");
                sb2.append(ThreadMethodProxy.currentThread().getName());
                sb2.append(" sync Client timestamp ");
                sb2.append(c);
                sb2.append(" cmd:");
                sb2.append(requestTimestampModel.cmd);
                sb2.append(",(");
                sb2.append(j3);
                sb2.append(',');
                sb2.append(j6);
                sb2.append("),singleDelta:");
                sb2.append(f);
                sb2.append(",avg:");
                sb2.append(e);
                c20437914rO2.LIZJ("TimeSyncService", StringBuilderCache.release(sb2));
            }
        }
    }
}
