package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405400mZD {
    public final C1405370mZA LIZ;
    public final boolean LIZIZ;
    public final InterfaceC1405540mZR LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1405400mZD)) {
            return false;
        }
        C1405400mZD c1405400mZD = (C1405400mZD) obj;
        return Intrinsics.areEqual(this.LIZ, c1405400mZD.LIZ) && this.LIZIZ == c1405400mZD.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1405400mZD.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        InterfaceC1405540mZR interfaceC1405540mZR = this.LIZJ;
        return iHashCode + (interfaceC1405540mZR == null ? 0 : interfaceC1405540mZR.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RepoConfig(requestParams=");
        sb.append(this.LIZ);
        sb.append(", canInsertWhenFakeNotExist=");
        sb.append(this.LIZIZ);
        sb.append(", dataNode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1405400mZD(C1405370mZA requestParams, InterfaceC1405540mZR interfaceC1405540mZR) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        this.LIZ = requestParams;
        this.LIZIZ = false;
        this.LIZJ = interfaceC1405540mZR;
    }
}
