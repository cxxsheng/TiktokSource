package X;

import com.bytedance.android.format.model.FormatLiveRoom;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dxr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277121Dxr {
    public final FormatLiveRoom.SliceItemInfo LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatLiveEvent$SliceChangeEvent:%s", this.LIZ);
    }

    public C2277121Dxr(FormatLiveRoom.SliceItemInfo sliceItemInfo) {
        Intrinsics.checkNotNullParameter(sliceItemInfo, "sliceItemInfo");
        this.LIZ = sliceItemInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2277121Dxr)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2277121Dxr) obj).LIZ}, new Object[]{this.LIZ});
    }
}
