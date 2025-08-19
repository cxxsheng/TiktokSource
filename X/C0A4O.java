package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A4O, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A4O {

    @SerializedName("icon")
    public final ECUrlModel LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0A4O) && Intrinsics.areEqual(this.LIZ, ((C0A4O) obj).LIZ);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        if (eCUrlModel == null) {
            return 0;
        }
        return eCUrlModel.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerIconDto(icon=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel LIZ() {
        return this.LIZ;
    }

    public C0A4O() {
        this(null);
    }

    public C0A4O(ECUrlModel eCUrlModel) {
        this.LIZ = eCUrlModel;
    }
}
