package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uf6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716570uf6 {

    @SerializedName("enabled")
    public final boolean LIZ;

    @SerializedName("message_scroll_preload_size")
    public final int LIZIZ;

    @SerializedName("message_enter_preload_limit")
    public final int LIZJ;

    @SerializedName("action_bar_preload_limit")
    public final int LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1716570uf6) {
            return CheckNpe.checkEqual(((C1716570uf6) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImFrescoPreloadControlExp$Config:%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C1716570uf6() {
        this(false, 10, 15, UserPublishActiveness.INVALID_VALUE);
    }

    public C1716570uf6(boolean z, int i, int i2, int i3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
