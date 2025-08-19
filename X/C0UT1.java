package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UT1, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UT1 {
    public final String LIZ = "poi_moreview_collect_popup";

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiPopupRegisterEvent:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UT1)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UT1) obj).LIZ}, new Object[]{this.LIZ});
    }
}
