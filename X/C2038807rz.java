package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.BoxData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07rz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2038807rz {

    @SerializedName("boxes")
    public final List<BoxData> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2038807rz) && Intrinsics.areEqual(this.LIZ, ((C2038807rz) obj).LIZ);
    }

    public final int hashCode() {
        List<BoxData> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IndicationLinkTrackDataResponse(boxes=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<BoxData> LIZ() {
        return this.LIZ;
    }

    public C2038807rz() {
        this(new ArrayList());
    }

    public C2038807rz(List<BoxData> list) {
        this.LIZ = list;
    }
}
