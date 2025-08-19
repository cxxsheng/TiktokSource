package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854480XXf {

    @SerializedName("double_click_homepage_enable")
    public final int LIZ;

    @SerializedName("long_press_homepage_enable")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C854480XXf) {
            return CheckNpe.checkEqual(((C854480XXf) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BottomTabHomeTabRefreshOptExp$ABConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C854480XXf() {
        this(0, 0);
    }

    public C854480XXf(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
