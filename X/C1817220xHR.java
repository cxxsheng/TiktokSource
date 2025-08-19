package X;

import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xHR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817220xHR {
    public final String LIZ;
    public final RoomRole LIZIZ;
    public TransmitHandler LIZJ;
    public PthreadHandlerThreadV2 LIZLLL;
    public final ConcurrentHashMap<String, AbstractC1817700xID> LJ;

    public final AbstractC1817700xID LIZ() {
        int i = C1813670xBi.LIZ[this.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return this.LJ.get("accept");
            }
            return this.LJ.get("click_accept");
        }
        return this.LJ.get("counterpart_accept");
    }

    public final void LIZJ(Runnable runnable) {
        TransmitHandler transmitHandler = this.LIZJ;
        if (transmitHandler == null) {
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "CallingPatronSaint_xrmonitor", "runOnProcessHandler handler == null", 1);
        } else {
            transmitHandler.post(runnable);
        }
    }

    public C1817220xHR(String roomId, RoomRole role) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(role, "role");
        this.LIZ = roomId;
        this.LIZIZ = role;
        this.LJ = new ConcurrentHashMap<>();
    }

    public final void LIZIZ(Integer num, String str) {
        AbstractC1817700xID abstractC1817700xID;
        AbstractC1817700xID abstractC1817700xID2 = this.LJ.get(str);
        if (abstractC1817700xID2 != null && !C1817360xHf.LIZ(Integer.valueOf(abstractC1817700xID2.LIZJ())) && abstractC1817700xID2.LIZJ() != 9999 && !abstractC1817700xID2.LJ && (abstractC1817700xID = this.LJ.get(str)) != null) {
            abstractC1817700xID.LIZ(1, num);
        }
    }

    public final void LIZLLL(final String key, final boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateNodeOptional, key = ");
        sb.append(key);
        sb.append(", isOptional = ");
        sb.append(z);
        sb.append(", role = ");
        sb.append(this.LIZIZ);
        xrRtcLogger.LJI("CallingPatronSaint_xrmonitor", StringBuilderCache.release(sb));
        LIZJ(new Runnable() { // from class: X.0xHU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1817700xID abstractC1817700xID;
                boolean z2;
                C1817220xHR c1817220xHR = this.a;
                String str = key;
                synchronized (c1817220xHR) {
                    abstractC1817700xID = c1817220xHR.LJ.get(str);
                    if (abstractC1817700xID == null) {
                        XrRtcLogger.LIZ.LJI("CallingPatronSaint_xrmonitor", "INodeController get failed, currentNode = null");
                    }
                }
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateNodeOptional, key = ");
                sb2.append(key);
                sb2.append(", node = ");
                sb2.append(abstractC1817700xID);
                xrRtcLogger2.LJI("CallingPatronSaint_xrmonitor", StringBuilderCache.release(sb2));
                if (abstractC1817700xID != null && abstractC1817700xID.LJ != (z2 = z)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("bindReferenceNodes, isOptional = ");
                    sb3.append(z2);
                    xrRtcLogger2.LJI("BaseMonitorNode_xrmonitor", StringBuilderCache.release(sb3));
                    abstractC1817700xID.LJ = z2;
                    Iterator<InterfaceC1818470xJS> it = abstractC1817700xID.LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ(abstractC1817700xID.LIZ, z2);
                    }
                }
            }
        });
    }

    public static void LJ(final C1817220xHR c1817220xHR, final String key, final int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateNodeValue, key = ");
        sb.append(key);
        sb.append(", status = ");
        sb.append(i);
        sb.append(", reason = ");
        final Integer num = null;
        sb.append((Object) null);
        sb.append(", ext = ");
        sb.append((Object) null);
        sb.append(", role = ");
        sb.append(c1817220xHR.LIZIZ);
        xrRtcLogger.LJI("CallingPatronSaint_xrmonitor", StringBuilderCache.release(sb));
        c1817220xHR.LIZJ(new Runnable() { // from class: X.0xGu
            public CallbackRunnable _d_p;

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0168  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 400
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1816890xGu.run():void");
            }
        });
    }
}
