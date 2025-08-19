package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gaa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422410Gaa {
    public final InterfaceC419650GQu LIZ;
    public final AigcRefImageResource LIZIZ;
    public final boolean LIZJ;

    public C422410Gaa() {
        this(false, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C422410Gaa)) {
            return false;
        }
        C422410Gaa c422410Gaa = (C422410Gaa) obj;
        return Intrinsics.areEqual(this.LIZ, c422410Gaa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c422410Gaa.LIZIZ) && this.LIZJ == c422410Gaa.LIZJ;
    }

    public final int hashCode() {
        InterfaceC419650GQu interfaceC419650GQu = this.LIZ;
        int iHashCode = (interfaceC419650GQu == null ? 0 : interfaceC419650GQu.hashCode()) * 31;
        AigcRefImageResource aigcRefImageResource = this.LIZIZ;
        return ((iHashCode + (aigcRefImageResource != null ? aigcRefImageResource.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCUgcFusionToolsImagePreviewStates(createObject=");
        sb.append(this.LIZ);
        sb.append(", selectedRefImage=");
        sb.append(this.LIZIZ);
        sb.append(", isDarkMode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C422410Gaa(boolean z, int i) {
        this(null, null, (i & 4) != 0 ? true : z);
    }

    public C422410Gaa(InterfaceC419650GQu interfaceC419650GQu, AigcRefImageResource aigcRefImageResource, boolean z) {
        this.LIZ = interfaceC419650GQu;
        this.LIZIZ = aigcRefImageResource;
        this.LIZJ = z;
    }
}
