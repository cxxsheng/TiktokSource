package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14vd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20464214vd {

    @SerializedName("config_type")
    public int LIZ;

    @SerializedName("click_action")
    public int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20464214vd) {
            return CheckNpe.checkEqual(((C20464214vd) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoticeInteractiveConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C20464214vd() {
        this(-1, -1);
    }

    public C20464214vd(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
