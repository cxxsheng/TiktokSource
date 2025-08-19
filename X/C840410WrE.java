package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WrE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840410WrE {
    public final C840400WrD LIZ;
    public final AnonymousClass0851 LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public C840410WrE() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C840410WrE)) {
            return false;
        }
        C840410WrE c840410WrE = (C840410WrE) obj;
        return Intrinsics.areEqual(this.LIZ, c840410WrE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c840410WrE.LIZIZ) && this.LIZJ == c840410WrE.LIZJ && this.LIZLLL == c840410WrE.LIZLLL && this.LJ == c840410WrE.LJ && this.LJFF == c840410WrE.LJFF;
    }

    public final int hashCode() {
        C840400WrD c840400WrD = this.LIZ;
        int iHashCode = (c840400WrD == null ? 0 : c840400WrD.hashCode()) * 31;
        AnonymousClass0851 anonymousClass0851 = this.LIZIZ;
        return ((((((((iHashCode + (anonymousClass0851 != null ? anonymousClass0851.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelUiConfig(shadowConfig=");
        sb.append(this.LIZ);
        sb.append(", animConfig=");
        sb.append(this.LIZIZ);
        sb.append(", showPanelWithPost=");
        sb.append(this.LIZJ);
        sb.append(", hideWhenShowKeyboard=");
        sb.append(this.LIZLLL);
        sb.append(", hideWhenStartAsr=");
        sb.append(this.LJ);
        sb.append(", hideWhenExpandInputPanel=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C840410WrE(int i) {
        this(null, null, false, false, false, false);
    }

    public C840410WrE(C840400WrD c840400WrD, AnonymousClass0851 anonymousClass0851, boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = c840400WrD;
        this.LIZIZ = anonymousClass0851;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
    }
}
