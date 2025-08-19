package X;

import Y.ACallableS411S0100000_24;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dES, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046570dES {
    public final CommentRoot<?> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public Boolean LIZLLL;
    public long LJ;
    public long LJFF;
    public final Long LJI;
    public Integer LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public TransmitHandler LJIIJ;

    public C1046570dES() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1046570dES)) {
            return false;
        }
        C1046570dES c1046570dES = (C1046570dES) obj;
        return Intrinsics.areEqual(this.LIZ, c1046570dES.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1046570dES.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1046570dES.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1046570dES.LIZLLL) && this.LJ == c1046570dES.LJ && this.LJFF == c1046570dES.LJFF && Intrinsics.areEqual(this.LJI, c1046570dES.LJI) && Intrinsics.areEqual(this.LJII, c1046570dES.LJII) && this.LJIIIIZZ == c1046570dES.LJIIIIZZ;
    }

    public final int hashCode() {
        CommentRoot<?> commentRoot = this.LIZ;
        int iHashCode = (commentRoot == null ? 0 : commentRoot.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode3 = bool == null ? 0 : bool.hashCode();
        long j = this.LJ;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJFF;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Long l = this.LJI;
        int iHashCode4 = (i2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LJII;
        return ((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentListFetchMonitor(group=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", requestType=");
        sb.append(this.LIZJ);
        sb.append(", isSuccess=");
        sb.append(this.LIZLLL);
        sb.append(", total=");
        sb.append(this.LJ);
        sb.append(", count=");
        sb.append(this.LJFF);
        sb.append(", startTime=");
        sb.append(this.LJI);
        sb.append(", errorCode=");
        sb.append(this.LJII);
        sb.append(", isTimeout=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1046570dES(CommentRoot<?> commentRoot, String str, String requestType, long j) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Long lValueOf = Long.valueOf(j);
        this.LIZ = commentRoot;
        this.LIZIZ = str;
        this.LIZJ = requestType;
        this.LIZLLL = null;
        this.LJ = 0L;
        this.LJFF = 0L;
        this.LJI = lValueOf;
        this.LJII = null;
        this.LJIIIIZZ = false;
        this.LJIIIZ = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommentListFetchMonitor_<init>");
        TransmitHandler transmitHandler2 = transmitHandler;
        transmitHandler2.postDelayed(new Runnable() { // from class: X.0dER
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1046570dES c1046570dES = this.a;
                c1046570dES.LJIIIIZZ = true;
                Task.callInBackground(new ACallableS411S0100000_24(c1046570dES, 24));
            }
        }, 5000L);
        this.LJIIJ = transmitHandler2;
    }
}
