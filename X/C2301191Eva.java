package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Eva, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301191Eva {
    public final C2301141EvV LIZ;
    public final C2301131EvU LIZIZ;
    public final C2301181EvZ LIZJ;
    public final C2301161EvX LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C2301191Eva() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301191Eva)) {
            return false;
        }
        C2301191Eva c2301191Eva = (C2301191Eva) obj;
        return Intrinsics.areEqual(this.LIZ, c2301191Eva.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2301191Eva.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2301191Eva.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2301191Eva.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C2301181EvZ c2301181EvZ = this.LIZJ;
        int iHashCode2 = (iHashCode + (c2301181EvZ == null ? 0 : c2301181EvZ.hashCode())) * 31;
        C2301161EvX c2301161EvX = this.LIZLLL;
        return iHashCode2 + (c2301161EvX != null ? c2301161EvX.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlideConfig(dataConfig=");
        sb.append(this.LIZ);
        sb.append(", uiConfig=");
        sb.append(this.LIZIZ);
        sb.append(", recordConfig=");
        sb.append(this.LIZJ);
        sb.append(", editConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C2301191Eva LIZ(C2301191Eva c2301191Eva, C2301161EvX c2301161EvX) {
        C2301141EvV dataConfig = c2301191Eva.LIZ;
        C2301131EvU uiConfig = c2301191Eva.LIZIZ;
        C2301181EvZ c2301181EvZ = c2301191Eva.LIZJ;
        c2301191Eva.getClass();
        Intrinsics.checkNotNullParameter(dataConfig, "dataConfig");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        return new C2301191Eva(dataConfig, uiConfig, c2301181EvZ, c2301161EvX);
    }

    public C2301191Eva(C2301141EvV dataConfig, C2301131EvU uiConfig, C2301181EvZ c2301181EvZ, C2301161EvX c2301161EvX) {
        Intrinsics.checkNotNullParameter(dataConfig, "dataConfig");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        this.LIZ = dataConfig;
        this.LIZIZ = uiConfig;
        this.LIZJ = c2301181EvZ;
        this.LIZLLL = c2301161EvX;
    }

    public /* synthetic */ C2301191Eva(C2301141EvV c2301141EvV, C2301131EvU c2301131EvU, C2301181EvZ c2301181EvZ, C2301161EvX c2301161EvX, int i) {
        this((i & 1) != 0 ? new C2301141EvV(null, null, null, null, null, null, null, null, null, null, null, false, null, 0, 0, false, null, 131071) : c2301141EvV, (i & 2) != 0 ? new C2301131EvU(null, null, null, null, null, null, null, null, null, null, false, false, false, 0, 0, 0, null, null, null, null, 0, null, 33554431) : c2301131EvU, (i & 4) != 0 ? null : c2301181EvZ, (i & 8) == 0 ? c2301161EvX : null);
    }
}
