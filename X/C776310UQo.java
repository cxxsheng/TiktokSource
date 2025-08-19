package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776310UQo {

    @SerializedName("poi_local_living_room_close_rights")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776310UQo) {
            return CheckNpe.checkEqual(((C776310UQo) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiLiveSettingEntity:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C776310UQo() {
        this(false);
    }

    public C776310UQo(boolean z) {
        this.LIZ = z;
    }
}
