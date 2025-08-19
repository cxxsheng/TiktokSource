package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cZK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021070cZK implements InterfaceC1007790cDu {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final C1021060cZJ LIZ;
    public final String LIZIZ;
    public final C1021350cZm LIZJ;
    public final AbstractC1021500ca1 LIZLLL;
    public final Object LJ;
    public final int LJFF;
    public final String LJI;
    public final Integer LJII;
    public final boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1021070cZK)) {
            return false;
        }
        C1021070cZK c1021070cZK = (C1021070cZK) obj;
        return Intrinsics.areEqual(this.LIZ, c1021070cZK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1021070cZK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1021070cZK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1021070cZK.LIZLLL) && Intrinsics.areEqual(this.LJ, c1021070cZK.LJ) && this.LJFF == c1021070cZK.LJFF && Intrinsics.areEqual(this.LJI, c1021070cZK.LJI) && Intrinsics.areEqual(this.LJII, c1021070cZK.LJII) && this.LJIIIIZZ == c1021070cZK.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1021070cZK.LJIIIZ) && this.LJIIJ == c1021070cZK.LJIIJ;
    }

    public final int hashCode() {
        C1021060cZJ c1021060cZJ = this.LIZ;
        int iHashCode = (((((((((((c1021060cZJ == null ? 0 : c1021060cZJ.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31;
        String str = this.LJI;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        String str2 = this.LJIIIZ;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "MsgReachComponentBlocked(entity=" + this.LIZ + ", tabId=" + this.LIZIZ + ", component=" + this.LIZJ + ", trigger=" + this.LIZLLL + ", mrContextRef=" + this.LJ + ", blockCode=" + this.LJFF + ", blockDesc=" + this.LJI + ", blockSubCode=" + this.LJII + ", isFromCache=" + this.LJIIIIZZ + ", retryBlockDesc=" + this.LJIIIZ + ", fromDowngrade=" + this.LJIIJ + ')';
    }

    @Override // X.InterfaceC1007790cDu
    public final Object LIZ() {
        return this.LJ;
    }

    public /* synthetic */ C1021070cZK(C1021060cZJ c1021060cZJ, int i, String str, Integer num) {
        this(c1021060cZJ, i, str, num, null, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1021070cZK(C1021060cZJ entity, int i, String str, Integer num, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        String str3 = entity.LJ;
        C1021350cZm c1021350cZm = entity.LJFF;
        AbstractC1021500ca1 abstractC1021500ca1 = entity.LJI;
        this(entity, str3, c1021350cZm, abstractC1021500ca1, entity.LJII, i, str, num, abstractC1021500ca1 instanceof C1013910cNm, str2, z);
    }

    public /* synthetic */ C1021070cZK(C1021060cZJ c1021060cZJ, String str, C1021350cZm c1021350cZm, AbstractC1021500ca1 abstractC1021500ca1, Object obj, int i, String str2, Integer num) {
        this(c1021060cZJ, str, c1021350cZm, abstractC1021500ca1, obj, i, str2, num, false, null, false);
    }

    public C1021070cZK(C1021060cZJ c1021060cZJ, String tabId, C1021350cZm component, AbstractC1021500ca1 trigger, Object mrContextRef, int i, String str, Integer num, boolean z, String str2, boolean z2) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(mrContextRef, "mrContextRef");
        this.LIZ = c1021060cZJ;
        this.LIZIZ = tabId;
        this.LIZJ = component;
        this.LIZLLL = trigger;
        this.LJ = mrContextRef;
        this.LJFF = i;
        this.LJI = str;
        this.LJII = num;
        this.LJIIIIZZ = z;
        this.LJIIIZ = str2;
        this.LJIIJ = z2;
    }
}
