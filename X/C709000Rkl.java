package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rkl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C709000Rkl<DATA> {
    public final DATA LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final Bundle LJI;
    public final InterfaceC700690RTs LJII;
    public final Function0<Unit> LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C709000Rkl)) {
            return false;
        }
        C709000Rkl c709000Rkl = (C709000Rkl) obj;
        return Intrinsics.areEqual(this.LIZ, c709000Rkl.LIZ) && this.LIZIZ == c709000Rkl.LIZIZ && this.LIZJ == c709000Rkl.LIZJ && this.LIZLLL == c709000Rkl.LIZLLL && this.LJ == c709000Rkl.LJ && this.LJFF == c709000Rkl.LJFF && Intrinsics.areEqual(this.LJI, c709000Rkl.LJI) && Intrinsics.areEqual(this.LJII, c709000Rkl.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c709000Rkl.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c709000Rkl.LJIIIZ);
    }

    public final int hashCode() {
        DATA data = this.LIZ;
        int iHashCode = (((((((((((data == null ? 0 : data.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Bundle bundle = this.LJI;
        int iHashCode2 = (iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31;
        InterfaceC700690RTs interfaceC700690RTs = this.LJII;
        int iHashCode3 = (iHashCode2 + (interfaceC700690RTs == null ? 0 : interfaceC700690RTs.hashCode())) * 31;
        Function0<Unit> function0 = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Unit> function02 = this.LJIIIZ;
        return iHashCode4 + (function02 != null ? function02.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerSelectRequest(effect=");
        sb.append(this.LIZ);
        sb.append(", adapterPosition=");
        sb.append(this.LIZIZ);
        sb.append(", categoryPosition=");
        sb.append(this.LIZJ);
        sb.append(", supportCancel=");
        sb.append(this.LIZLLL);
        sb.append(", isChildEffect=");
        sb.append(this.LJ);
        sb.append(", autoDownloadNext=");
        sb.append(this.LJFF);
        sb.append(", extraData=");
        sb.append(this.LJI);
        sb.append(", onUpdate=");
        sb.append(this.LJII);
        sb.append(", doOnCancel=");
        sb.append(this.LJIIIIZZ);
        sb.append(", doOnSelected=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C709000Rkl(DATA data, int i, int i2, boolean z, boolean z2, boolean z3, Bundle bundle, InterfaceC700690RTs interfaceC700690RTs, Function0<Unit> function0, Function0<Unit> function02) {
        this.LIZ = data;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = bundle;
        this.LJII = interfaceC700690RTs;
        this.LJIIIIZZ = function0;
        this.LJIIIZ = function02;
    }

    public /* synthetic */ C709000Rkl(Object obj, int i, int i2, boolean z, boolean z2, boolean z3, Bundle bundle, InterfaceC700690RTs interfaceC700690RTs, Function0 function0, Function0 function02, int i3) {
        this(obj, i, i2, (i3 & 8) != 0 ? true : z, (i3 & 16) != 0 ? false : z2, (i3 & 32) != 0 ? false : z3, (i3 & 64) != 0 ? null : bundle, (i3 & 128) != 0 ? null : interfaceC700690RTs, (i3 & 256) != 0 ? null : function0, (i3 & 512) == 0 ? function02 : null);
    }
}
