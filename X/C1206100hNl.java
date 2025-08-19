package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBoundingBox;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206100hNl {
    public final Integer LIZ;
    public final AiQueryBoundingBox LIZIZ;
    public final Boolean LIZJ;
    public final Boolean LIZLLL;
    public final InterfaceC850850XJg LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1206100hNl)) {
            return false;
        }
        C1206100hNl c1206100hNl = (C1206100hNl) obj;
        return Intrinsics.areEqual(this.LIZ, c1206100hNl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1206100hNl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1206100hNl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1206100hNl.LIZLLL) && Intrinsics.areEqual(this.LJ, c1206100hNl.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        AiQueryBoundingBox aiQueryBoundingBox = this.LIZIZ;
        int iHashCode2 = (iHashCode + (aiQueryBoundingBox == null ? 0 : aiQueryBoundingBox.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        InterfaceC850850XJg interfaceC850850XJg = this.LJ;
        return iHashCode4 + (interfaceC850850XJg != null ? interfaceC850850XJg.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(defaultIndex=");
        sb.append(this.LIZ);
        sb.append(", boundingBox=");
        sb.append(this.LIZIZ);
        sb.append(", enableSelectDetection=");
        sb.append(this.LIZJ);
        sb.append(", allowClickDetection=");
        sb.append(this.LIZLLL);
        sb.append(", selectListener=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1206100hNl(Integer num, AiQueryBoundingBox aiQueryBoundingBox, Boolean bool, Boolean bool2, C1206040hNf c1206040hNf) {
        this.LIZ = num;
        this.LIZIZ = aiQueryBoundingBox;
        this.LIZJ = bool;
        this.LIZLLL = bool2;
        this.LJ = c1206040hNf;
    }
}
