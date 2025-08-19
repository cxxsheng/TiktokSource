package X;

import com.bytedance.android.ec.model.response.LivePromotionBargainResponse;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OV0, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OV0 {
    public final Float LIZ;
    public final LivePromotionBargainResponse LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OV0)) {
            return false;
        }
        C0OV0 c0ov0 = (C0OV0) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c0ov0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ov0.LIZIZ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        return ((f == null ? 0 : f.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutPriceVO(preInitUnderViewHeight=");
        sb.append(this.LIZ);
        sb.append(", bargainData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0OV0(Float f, LivePromotionBargainResponse bargainData) {
        Intrinsics.checkNotNullParameter(bargainData, "bargainData");
        this.LIZ = f;
        this.LIZIZ = bargainData;
    }
}
