package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599790NXq {
    public final String LIZ;
    public final ECUrlModel LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C599790NXq)) {
            return false;
        }
        C599790NXq c599790NXq = (C599790NXq) obj;
        return Intrinsics.areEqual(this.LIZ, c599790NXq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c599790NXq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c599790NXq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c599790NXq.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarqueeBubbleItemVO(nickName=");
        sb.append(this.LIZ);
        sb.append(", userAvatar=");
        sb.append(this.LIZIZ);
        sb.append(", marqueeText=");
        sb.append(this.LIZJ);
        sb.append(", marqueeType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C599790NXq() {
        this(null, null, null, null);
    }

    public C599790NXq(String str, ECUrlModel eCUrlModel, String str2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = eCUrlModel;
        this.LIZJ = str2;
        this.LIZLLL = num;
    }
}
