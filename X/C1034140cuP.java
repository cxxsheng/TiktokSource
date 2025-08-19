package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cuP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034140cuP {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("has_unread")
    public boolean LIZJ;

    @SerializedName("unread_count")
    public int LIZLLL;
    public boolean LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final void LJ() {
        this.LIZLLL = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1034140cuP) {
            return CheckNpe.checkEqual(((C1034140cuP) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeneralNoticeTypeStruct:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C1034140cuP(int i, String name, boolean z, int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = i;
        this.LIZIZ = name;
        this.LIZJ = z;
        this.LIZLLL = i2;
        this.LJ = z2;
    }
}
