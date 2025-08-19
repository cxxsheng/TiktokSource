package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cZJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021060cZJ implements InterfaceC1007790cDu {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final C1021350cZm LJFF;
    public final AbstractC1021500ca1 LJI;
    public final Object LJII;
    public final Map<String, Object> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1021060cZJ)) {
            return false;
        }
        C1021060cZJ c1021060cZJ = (C1021060cZJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1021060cZJ.LIZ) && this.LIZIZ == c1021060cZJ.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1021060cZJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1021060cZJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1021060cZJ.LJ) && Intrinsics.areEqual(this.LJFF, c1021060cZJ.LJFF) && Intrinsics.areEqual(this.LJI, c1021060cZJ.LJI) && Intrinsics.areEqual(this.LJII, c1021060cZJ.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return ((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode();
    }

    @Override // X.InterfaceC1007790cDu
    public final Object LIZ() {
        return this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('-');
        sb.append(this.LJ);
        sb.append("-level=");
        sb.append(this.LIZIZ);
        sb.append('-');
        sb.append(this.LJI);
        sb.append("-type=");
        sb.append(this.LJFF.LJIJ());
        return StringBuilderCache.release(sb);
    }

    public C1021060cZJ(String componentId, int i, String str, String str2, String tabId, C1021350cZm originData, AbstractC1021500ca1 trigger, Object mrContextRef) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(originData, "originData");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(mrContextRef, "mrContextRef");
        this.LIZ = componentId;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = tabId;
        this.LJFF = originData;
        this.LJI = trigger;
        this.LJII = mrContextRef;
        this.LJIIIIZZ = new LinkedHashMap();
    }
}
