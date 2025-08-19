package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fu3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409000Fu3 {

    @SerializedName("image")
    public final C408910Ftu LIZ;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final C409080FuB LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409000Fu3)) {
            return false;
        }
        C409000Fu3 c409000Fu3 = (C409000Fu3) obj;
        return Intrinsics.areEqual(this.LIZ, c409000Fu3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409000Fu3.LIZIZ);
    }

    public final int hashCode() {
        C408910Ftu c408910Ftu = this.LIZ;
        int iHashCode = (c408910Ftu == null ? 0 : c408910Ftu.hashCode()) * 31;
        C409080FuB c409080FuB = this.LIZIZ;
        return iHashCode + (c409080FuB != null ? c409080FuB.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemData(image=");
        sb.append(this.LIZ);
        sb.append(", video=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C408910Ftu LIZ() {
        return this.LIZ;
    }

    public final C409080FuB LIZIZ() {
        return this.LIZIZ;
    }

    public C409000Fu3() {
        this(null, null);
    }

    public C409000Fu3(C408910Ftu c408910Ftu, C409080FuB c409080FuB) {
        this.LIZ = c408910Ftu;
        this.LIZIZ = c409080FuB;
    }
}
