package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16yY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20991916yY {
    public final InterfaceC20991516yU LIZ;
    public final boolean LIZIZ;
    public final Map<String, Object> LIZJ;
    public final InterfaceC20989816yD LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20991916yY)) {
            return false;
        }
        C20991916yY c20991916yY = (C20991916yY) obj;
        return Intrinsics.areEqual(this.LIZ, c20991916yY.LIZ) && this.LIZIZ == c20991916yY.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20991916yY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20991916yY.LIZLLL) && this.LJ == c20991916yY.LJ;
    }

    public final int hashCode() {
        InterfaceC20991516yU interfaceC20991516yU = this.LIZ;
        int iHashCode = (((((interfaceC20991516yU == null ? 0 : interfaceC20991516yU.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31;
        InterfaceC20989816yD interfaceC20989816yD = this.LIZLLL;
        return ((iHashCode + (interfaceC20989816yD != null ? interfaceC20989816yD.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RtcData(client=");
        sb.append(this.LIZ);
        sb.append(", isEngineOn=");
        sb.append(this.LIZIZ);
        sb.append(", remoteMap=");
        sb.append(this.LIZJ);
        sb.append(", liveCore=");
        sb.append(this.LIZLLL);
        sb.append(", hasLinkAudience4Stop=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20991916yY(InterfaceC20991516yU interfaceC20991516yU, boolean z, Map<String, Object> remoteMap, InterfaceC20989816yD interfaceC20989816yD, boolean z2) {
        Intrinsics.checkNotNullParameter(remoteMap, "remoteMap");
        this.LIZ = interfaceC20991516yU;
        this.LIZIZ = z;
        this.LIZJ = remoteMap;
        this.LIZLLL = interfaceC20989816yD;
        this.LJ = z2;
    }
}
