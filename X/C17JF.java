package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17JF, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17JF implements InterfaceC21054317Ko {
    public static final /* synthetic */ int LIZJ = 0;
    public final InterfaceC21044117Gq LIZ;
    public final InterfaceC21056917Lo LIZIZ;

    public C17JF() {
        this(null, null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17JF)) {
            return false;
        }
        C17JF c17jf = (C17JF) obj;
        return Intrinsics.areEqual(this.LIZ, c17jf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c17jf.LIZIZ);
    }

    public final int hashCode() {
        InterfaceC21044117Gq interfaceC21044117Gq = this.LIZ;
        int iHashCode = (interfaceC21044117Gq == null ? 0 : interfaceC21044117Gq.hashCode()) * 31;
        InterfaceC21056917Lo interfaceC21056917Lo = this.LIZIZ;
        return iHashCode + (interfaceC21056917Lo != null ? interfaceC21056917Lo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaLinkSwitchExtraContext(multiLinkAnchorSwitchContext=");
        sb.append(this.LIZ);
        sb.append(", multiLinkAudienceSwitchContext=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC21054317Ko
    public final InterfaceC21044117Gq LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC21054317Ko
    public final InterfaceC21056917Lo rh() {
        return this.LIZIZ;
    }

    public C17JF(C21044017Gp c21044017Gp, C17JW c17jw, int i) {
        c21044017Gp = (i & 1) != 0 ? null : c21044017Gp;
        c17jw = (i & 2) != 0 ? null : c17jw;
        this.LIZ = c21044017Gp;
        this.LIZIZ = c17jw;
    }
}
