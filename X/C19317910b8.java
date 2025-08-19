package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10b8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19317910b8 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Integer LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19317910b8)) {
            return false;
        }
        C19317910b8 c19317910b8 = (C19317910b8) obj;
        return this.LIZ == c19317910b8.LIZ && Intrinsics.areEqual(this.LIZIZ, c19317910b8.LIZIZ) && this.LIZJ == c19317910b8.LIZJ && this.LIZLLL == c19317910b8.LIZLLL && Intrinsics.areEqual(this.LJ, c19317910b8.LJ) && this.LJFF == c19317910b8.LJFF;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Integer num = this.LJ;
        return ((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MateBtnUIParam(visible=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", gravity=");
        sb.append(this.LIZJ);
        sb.append(", textColorRes=");
        sb.append(this.LIZLLL);
        sb.append(", backgroundRes=");
        sb.append(this.LJ);
        sb.append(", canClick=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C19317910b8(String str, int i, boolean z, Integer num) {
        this(17, str, i, z, true, num);
    }

    public C19317910b8(int i, String str, int i2, boolean z, boolean z2, Integer num) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = num;
        this.LJFF = z2;
    }
}
