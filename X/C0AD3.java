package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AD3, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AD3 {
    public final String LIZ;
    public final ECUrlModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AD3)) {
            return false;
        }
        C0AD3 c0ad3 = (C0AD3) obj;
        return Intrinsics.areEqual(this.LIZ, c0ad3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ad3.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.LIZIZ;
        return iHashCode + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BrandVO(cnCountryName=");
        sb.append(this.LIZ);
        sb.append(", cnCountryIcon=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0AD3(ECUrlModel eCUrlModel, String str) {
        this.LIZ = str;
        this.LIZIZ = eCUrlModel;
    }
}
