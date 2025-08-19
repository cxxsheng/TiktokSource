package X;

import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CLP, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CLP {
    public final Client LIZ;
    public final boolean LIZIZ;
    public final Map<String, Object> LIZJ;
    public final LiveCore LIZLLL;
    public final boolean LJ;
    public Object LJFF;

    public C0CLP() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CLP)) {
            return false;
        }
        C0CLP c0clp = (C0CLP) obj;
        return Intrinsics.areEqual(this.LIZ, c0clp.LIZ) && this.LIZIZ == c0clp.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0clp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0clp.LIZLLL) && this.LJ == c0clp.LJ && Intrinsics.areEqual(this.LJFF, c0clp.LJFF);
    }

    public final int hashCode() {
        Client client = this.LIZ;
        int iHashCode = (((((client == null ? 0 : client.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31;
        LiveCore liveCore = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (liveCore == null ? 0 : liveCore.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Object obj = this.LJFF;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RtcManagerData(mClient=");
        sb.append(this.LIZ);
        sb.append(", isEngineOn=");
        sb.append(this.LIZIZ);
        sb.append(", remoteMap=");
        sb.append(this.LIZJ);
        sb.append(", liveCore=");
        sb.append(this.LIZLLL);
        sb.append(", hasLinkAudience4Stop=");
        sb.append(this.LJ);
        sb.append(", liveClient=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CLP(Client client, boolean z, Map remoteMap, LiveCore liveCore, boolean z2, InterfaceC316240CLb interfaceC316240CLb, int i) {
        z2 = (i & 16) != 0 ? false : z2;
        interfaceC316240CLb = (i & 32) != 0 ? null : interfaceC316240CLb;
        Intrinsics.checkNotNullParameter(remoteMap, "remoteMap");
        this.LIZ = client;
        this.LIZIZ = z;
        this.LIZJ = remoteMap;
        this.LIZLLL = liveCore;
        this.LJ = z2;
        this.LJFF = interfaceC316240CLb;
    }
}
