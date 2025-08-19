package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BQv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292260BQv {
    public final ECUrlModel LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C292260BQv)) {
            return false;
        }
        C292260BQv c292260BQv = (C292260BQv) obj;
        return Intrinsics.areEqual(this.LIZ, c292260BQv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c292260BQv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c292260BQv.LIZJ);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStrandVO(avatar=");
        sb.append(this.LIZ);
        sb.append(", navLink=");
        sb.append(this.LIZIZ);
        sb.append(", nickName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C292260BQv() {
        this(null, null, null);
    }

    public C292260BQv(ECUrlModel eCUrlModel, String str, String str2) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
