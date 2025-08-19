package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359090Dvk {
    public final String LIZ;
    public final String LIZIZ;
    public final ECUrlModel LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C359090Dvk)) {
            return false;
        }
        C359090Dvk c359090Dvk = (C359090Dvk) obj;
        return Intrinsics.areEqual(this.LIZ, c359090Dvk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c359090Dvk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c359090Dvk.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LIZJ;
        return iHashCode2 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagsVO(tagType=");
        sb.append(this.LIZ);
        sb.append(", tagText=");
        sb.append(this.LIZIZ);
        sb.append(", tagIcon=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C359090Dvk(String str, String str2, ECUrlModel eCUrlModel) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = eCUrlModel;
    }
}
