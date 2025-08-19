package X;

import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277201Dxz {
    public final FormatLivePlayInfo LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatLiveEvent$FormatPlayInfoUpdateEvent:%s", this.LIZ);
    }

    public C2277201Dxz(FormatLivePlayInfo playInfo) {
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        this.LIZ = playInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2277201Dxz)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2277201Dxz) obj).LIZ}, new Object[]{this.LIZ});
    }
}
