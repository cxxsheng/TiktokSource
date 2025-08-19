package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A45, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A45 {

    @SerializedName("cover")
    public final ECUrlModel LIZ;

    @SerializedName("show_index")
    public final boolean LIZIZ;

    @SerializedName("index")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A45)) {
            return false;
        }
        C0A45 c0a45 = (C0A45) obj;
        return Intrinsics.areEqual(this.LIZ, c0a45.LIZ) && this.LIZIZ == c0a45.LIZIZ && this.LIZJ == c0a45.LIZJ;
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        return ((((eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECInteractionProduct(cover=");
        sb.append(this.LIZ);
        sb.append(", showIndex=");
        sb.append(this.LIZIZ);
        sb.append(", index=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C0A45() {
        this(null, false, 0);
    }

    public C0A45(ECUrlModel eCUrlModel, boolean z, int i) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = z;
        this.LIZJ = i;
    }
}
