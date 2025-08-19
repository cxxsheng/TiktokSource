package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A4E, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A4E {

    @SerializedName("slogan_type")
    public final Integer LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("image")
    public final ECUrlModel LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A4E)) {
            return false;
        }
        C0A4E c0a4e = (C0A4E) obj;
        return Intrinsics.areEqual(this.LIZ, c0a4e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0a4e.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0a4e.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LIZJ;
        return iHashCode2 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GirdleSlogan(sloganType=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", image=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C0A4E() {
        this(0, null, null);
    }

    public C0A4E(Integer num, String str, ECUrlModel eCUrlModel) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = eCUrlModel;
    }
}
