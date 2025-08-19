package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132320fSl {

    @SerializedName("pendant")
    public final C1132990fTq LIZ;

    @SerializedName("ad_coins_task")
    public final C1132190fSY LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1132320fSl)) {
            return false;
        }
        C1132320fSl c1132320fSl = (C1132320fSl) obj;
        return Intrinsics.areEqual(this.LIZ, c1132320fSl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1132320fSl.LIZIZ);
    }

    public final int hashCode() {
        C1132990fTq c1132990fTq = this.LIZ;
        int iHashCode = (c1132990fTq == null ? 0 : c1132990fTq.hashCode()) * 31;
        C1132190fSY c1132190fSY = this.LIZIZ;
        return iHashCode + (c1132190fSY != null ? c1132190fSY.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeUpdatePendantModel(pendant=");
        sb.append(this.LIZ);
        sb.append(", adCoinsTaskModel=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1132190fSY LIZ() {
        return this.LIZIZ;
    }

    public final C1132990fTq LIZIZ() {
        return this.LIZ;
    }

    public C1132320fSl() {
        this(null, null);
    }

    public C1132320fSl(C1132990fTq c1132990fTq, C1132190fSY c1132190fSY) {
        this.LIZ = c1132990fTq;
        this.LIZIZ = c1132190fSY;
    }
}
