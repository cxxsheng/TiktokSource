package X;

import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0xGs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1816870xGs implements Runnable {
    public CallbackRunnable _d_p;
    public volatile long a;
    public volatile boolean b = true;
    public final /* synthetic */ C1816960xH1 c;

    @Override // java.lang.Runnable
    public final void run() {
        long jLongValue;
        Long serverRoomVersion;
        C1816960xH1 c1816960xH1 = this.c;
        synchronized (this) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XrSyncRunnable, checkVersion = ");
            sb.append(this.b);
            sb.append(", receive_version = ");
            sb.append(this.a);
            sb.append(", supposeServerVersion = ");
            sb.append(this.a);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "RoomInfoSyncManagerTag", StringBuilderCache.release(sb), 1);
            ServerRoom serverRoom = c1816960xH1.LIZ.LIZJ;
            if (serverRoom != null && (serverRoomVersion = serverRoom.getServerRoomVersion()) != null) {
                jLongValue = serverRoomVersion.longValue();
            } else {
                jLongValue = 0;
            }
            if (jLongValue < this.a || !this.b) {
                c1816960xH1.LJFF("compensate", null);
                C1816960xH1.LIZLLL(c1816960xH1, null, 2);
                this.b = true;
            }
        }
    }

    public RunnableC1816870xGs(C1816960xH1 c1816960xH1) {
        this.c = c1816960xH1;
    }

    public final synchronized void LIZ(long j) {
        synchronized (this) {
            if (j > this.a) {
                this.a = j;
            }
        }
    }
}
