package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771160U6t {
    public final InterfaceC741680SwN LIZ;
    public final InterfaceC771180U6v LIZIZ;
    public final GenericTemplate LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public InterfaceC741680SwN LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C771160U6t)) {
            return false;
        }
        C771160U6t c771160U6t = (C771160U6t) obj;
        return Intrinsics.areEqual(this.LIZ, c771160U6t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c771160U6t.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c771160U6t.LIZJ) && this.LIZLLL == c771160U6t.LIZLLL && this.LJ == c771160U6t.LJ && Intrinsics.areEqual(this.LJFF, c771160U6t.LJFF) && this.LJI == c771160U6t.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        GenericTemplate genericTemplate = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (genericTemplate == null ? 0 : genericTemplate.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        InterfaceC741680SwN interfaceC741680SwN = this.LJFF;
        return ((iHashCode2 + (interfaceC741680SwN != null ? interfaceC741680SwN.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoApplyTemplateConfig(pack=");
        sb.append(this.LIZ);
        sb.append(", callback=");
        sb.append(this.LIZIZ);
        sb.append(", preGenericTemplate=");
        sb.append(this.LIZJ);
        sb.append(", isMultiTemplate=");
        sb.append(this.LIZLLL);
        sb.append(", needCreateNewPack=");
        sb.append(this.LJ);
        sb.append(", newPack=");
        sb.append(this.LJFF);
        sb.append(", isMultiFollow=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C771160U6t(InterfaceC741680SwN pack, InterfaceC771180U6v callback, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = pack;
        this.LIZIZ = callback;
        this.LIZJ = null;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = null;
        this.LJI = z3;
    }
}
