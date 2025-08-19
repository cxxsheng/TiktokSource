package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A9C, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A9C {

    @SerializedName("icon")
    public final ECUrlModel LIZ;

    @SerializedName("jump_url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A9C)) {
            return false;
        }
        C0A9C c0a9c = (C0A9C) obj;
        return Intrinsics.areEqual(this.LIZ, c0a9c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0a9c.LIZIZ);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowGenericButtonDTO(icon=");
        sb.append(this.LIZ);
        sb.append(", jumpUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C0A9C(ECUrlModel eCUrlModel, String str) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = str;
    }
}
