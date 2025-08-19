package X;

import com.bytedance.android.live.liveinteract.linkbase.api.SeatItemId;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pvg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664810Pvg extends C665270PwQ {

    @SerializedName("resource_type")
    public String LJ;

    @SerializedName("value")
    public String LJFF;

    @SerializedName("style")
    public C664940Pvt LJI;

    public final String LJI() {
        return this.LJ;
    }

    public final C664940Pvt LJII() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LJFF;
    }

    public C664810Pvg() {
        super(SeatItemId.UNKNOWN, 0, "", -1);
        this.LJ = "0";
    }

    @Override // X.C665270PwQ
    public final String toString() {
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resourceType = ");
        sb.append(this.LJ);
        sb.append(", value = ");
        sb.append(this.LJFF);
        sb.append(",visible:");
        sb.append(LIZLLL());
        sb.append("--");
        sb.append(LIZJ());
        sb.append("---animationType:");
        C664940Pvt c664940Pvt = this.LJI;
        if (c664940Pvt != null) {
            strLIZ = c664940Pvt.LIZ();
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C665270PwQ
    public final boolean LJ(C665270PwQ c665270PwQ) {
        C664940Pvt c664940Pvt;
        if (!super.LJ(c665270PwQ)) {
            return false;
        }
        if (this == c665270PwQ) {
            return true;
        }
        if (c665270PwQ == null || !Intrinsics.areEqual(C664810Pvg.class, c665270PwQ.getClass())) {
            return false;
        }
        C664810Pvg c664810Pvg = (C664810Pvg) c665270PwQ;
        if (!Intrinsics.areEqual(this.LJ, c664810Pvg.LJ) || !Intrinsics.areEqual(this.LJFF, c664810Pvg.LJFF) || (c664940Pvt = this.LJI) == null || !c664940Pvt.LJFF(c664810Pvg.LJI)) {
            return false;
        }
        return true;
    }
}
