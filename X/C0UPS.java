package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UPS, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UPS {

    @SerializedName("footer_card_priority")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UPS) {
            return CheckNpe.checkEqual(((C0UPS) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiFooterCardData:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C0UPS() {
        this(UserPublishActiveness.INVALID_VALUE);
    }

    public C0UPS(int i) {
        this.LIZ = i;
    }
}
