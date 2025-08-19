package X;

import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E5h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363100E5h implements InterfaceC363090E5g {
    public InterfaceC363080E5f LIZ;
    public YataProtocol LIZIZ;

    @Override // X.InterfaceC363090E5g
    public final InterfaceC363080E5f LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC363090E5g
    public final YataProtocol LIZIZ() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        int iHashCode;
        InterfaceC363080E5f interfaceC363080E5f = this.LIZ;
        int iHashCode2 = 0;
        if (interfaceC363080E5f != null) {
            iHashCode = interfaceC363080E5f.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        YataProtocol yataProtocol = this.LIZIZ;
        if (yataProtocol != null) {
            iHashCode2 = yataProtocol.hashCode();
        }
        return i + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NodeContext(storeContext=");
        sb.append(this.LIZ);
        sb.append(", currentProtocol=");
        sb.append(this.LIZIZ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC363090E5g
    public final void LIZJ(YataProtocol yataProtocol) {
        this.LIZIZ = yataProtocol;
    }

    @Override // X.InterfaceC363090E5g
    public final void LIZLLL(C362240E1z c362240E1z) {
        this.LIZ = c362240E1z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C363100E5h) {
                C363100E5h c363100E5h = (C363100E5h) obj;
                if (Intrinsics.areEqual(this.LIZ, c363100E5h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c363100E5h.LIZIZ)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public C363100E5h(C362240E1z c362240E1z, YataProtocol yataProtocol) {
        this.LIZ = c362240E1z;
        this.LIZIZ = yataProtocol;
    }
}
