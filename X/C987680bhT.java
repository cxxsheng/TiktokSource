package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bhT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987680bhT implements InterfaceC1279060jHR {
    public final InterfaceC1013140cMX LIZ;
    public final InterfaceC1013140cMX LIZIZ;
    public final InterfaceC1013140cMX LIZJ;
    public final InterfaceC1013140cMX LIZLLL;
    public final InterfaceC1013140cMX LJ;

    @Override // X.InterfaceC1279060jHR
    public final InterfaceC1013140cMX LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1279060jHR
    public final InterfaceC1013140cMX LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1279060jHR
    public final InterfaceC1013140cMX LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1279060jHR
    public final InterfaceC1013140cMX LIZLLL() {
        return this.LJ;
    }

    @Override // X.InterfaceC1279060jHR
    public final InterfaceC1013140cMX getMemory() {
        return this.LIZJ;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        InterfaceC1013140cMX interfaceC1013140cMX = this.LIZ;
        int iHashCode5 = 0;
        if (interfaceC1013140cMX != null) {
            iHashCode = interfaceC1013140cMX.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        InterfaceC1013140cMX interfaceC1013140cMX2 = this.LIZIZ;
        if (interfaceC1013140cMX2 != null) {
            iHashCode2 = interfaceC1013140cMX2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        InterfaceC1013140cMX interfaceC1013140cMX3 = this.LIZJ;
        if (interfaceC1013140cMX3 != null) {
            iHashCode3 = interfaceC1013140cMX3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        InterfaceC1013140cMX interfaceC1013140cMX4 = this.LIZLLL;
        if (interfaceC1013140cMX4 != null) {
            iHashCode4 = interfaceC1013140cMX4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        InterfaceC1013140cMX interfaceC1013140cMX5 = this.LJ;
        if (interfaceC1013140cMX5 != null) {
            iHashCode5 = interfaceC1013140cMX5.hashCode();
        }
        return i4 + iHashCode5;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PerfProfileImpl(main=");
        sb.append(this.LIZ);
        sb.append(", compute=");
        sb.append(this.LIZIZ);
        sb.append(", memory=");
        sb.append(this.LIZJ);
        sb.append(", network=");
        sb.append(this.LIZLLL);
        sb.append(", power=");
        sb.append(this.LJ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public C987680bhT(C134M main) {
        Intrinsics.checkNotNullParameter(main, "main");
        this.LIZ = main;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C987680bhT) {
                C987680bhT c987680bhT = (C987680bhT) obj;
                if (Intrinsics.areEqual(this.LIZ, c987680bhT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c987680bhT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c987680bhT.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c987680bhT.LIZLLL) && Intrinsics.areEqual(this.LJ, c987680bhT.LJ)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
