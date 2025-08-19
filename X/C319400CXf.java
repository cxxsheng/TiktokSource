package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319400CXf {
    public final Integer LIZ;
    public final ECUrlModel LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319400CXf)) {
            return false;
        }
        C319400CXf c319400CXf = (C319400CXf) obj;
        return Intrinsics.areEqual(this.LIZ, c319400CXf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319400CXf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319400CXf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c319400CXf.LIZLLL) && Intrinsics.areEqual(this.LJ, c319400CXf.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LJ;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogisticItemVO(itemType=");
        sb.append(this.LIZ);
        sb.append(", pic=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", fontColor=");
        sb.append(this.LIZLLL);
        sb.append(", fontType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319400CXf() {
        this(null, null, null, null, null);
    }

    public C319400CXf(Integer num, ECUrlModel eCUrlModel, String str, String str2, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = eCUrlModel;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = num2;
    }
}
