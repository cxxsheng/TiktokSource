package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.060H, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C060H {

    @SerializedName("enable_user_enter_message")
    public final int LIZ;

    @SerializedName("enable_explain_card_message")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C060H) {
            return CheckNpe.checkEqual(((C060H) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameDownloadMessageConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C060H() {
        this(0, 0);
    }

    public C060H(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
