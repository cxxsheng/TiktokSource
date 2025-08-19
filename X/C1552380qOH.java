package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qOH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552380qOH {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public final int LIZ;
    public final JSONObject LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final String LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final JSONObject LJIIIZ;
    public final JSONObject LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1552380qOH)) {
            return false;
        }
        C1552380qOH c1552380qOH = (C1552380qOH) obj;
        return this.LIZ == c1552380qOH.LIZ && Intrinsics.areEqual(this.LIZIZ, c1552380qOH.LIZIZ) && this.LIZJ == c1552380qOH.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1552380qOH.LIZLLL) && this.LJ == c1552380qOH.LJ && this.LJFF == c1552380qOH.LJFF && Intrinsics.areEqual(this.LJI, c1552380qOH.LJI) && this.LJII == c1552380qOH.LJII && this.LJIIIIZZ == c1552380qOH.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1552380qOH.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1552380qOH.LJIIJ) && this.LJIIJJI == c1552380qOH.LJIIJJI && this.LJIIL == c1552380qOH.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c1552380qOH.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        JSONObject jSONObject = this.LJIIIZ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.LJIIJ;
        return ((((((iHashCode2 + (jSONObject2 != null ? jSONObject2.hashCode() : 0)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + this.LJIILIIL.hashCode();
    }

    public final String toString() {
        return "BulletPanelConfig(mode=" + this.LIZ + ", extras=" + this.LIZIZ + ", triggerOrigin=" + this.LIZJ + ", schema=" + this.LIZLLL + ", showClose=" + this.LJ + ", height=" + this.LJFF + ", maskColor=" + this.LJI + ", closeByMask=" + this.LJII + ", closeByGesture=" + this.LJIIIIZZ + ", keyboardStyle=" + this.LJIIIZ + ", style=" + this.LJIIJ + ", blockBackPress=" + this.LJIIJJI + ", listenKeyboard=" + this.LJIIL + ", lastContainerID=" + this.LJIILIIL + ')';
    }

    public C1552380qOH() {
        this(0, 0, 0, "", "#00000000", "", new JSONObject(), null, null, false, false, false, false, false);
    }

    public C1552380qOH(int i, int i2, int i3, String schema, String maskColor, String lastContainerID, JSONObject extras, JSONObject jSONObject, JSONObject jSONObject2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(maskColor, "maskColor");
        Intrinsics.checkNotNullParameter(lastContainerID, "lastContainerID");
        this.LIZ = i;
        this.LIZIZ = extras;
        this.LIZJ = i2;
        this.LIZLLL = schema;
        this.LJ = z;
        this.LJFF = i3;
        this.LJI = maskColor;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = jSONObject;
        this.LJIIJ = jSONObject2;
        this.LJIIJJI = z4;
        this.LJIIL = z5;
        this.LJIILIIL = lastContainerID;
    }
}
