package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.060K, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C060K {

    @SerializedName("enable_user_enter_message")
    public final int LIZ;

    @SerializedName("enable_explain_card_message")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C060K) {
            return CheckNpe.checkEqual(((C060K) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameDownloadMessageConfig:%s,%s", LIZ());
    }

    public C060K() {
        this(0, 0);
    }

    public C060K(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
