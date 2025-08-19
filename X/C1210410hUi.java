package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210410hUi {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;

    public C1210410hUi() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1210410hUi)) {
            return false;
        }
        C1210410hUi c1210410hUi = (C1210410hUi) obj;
        return Intrinsics.areEqual(this.LIZ, c1210410hUi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1210410hUi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1210410hUi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1210410hUi.LIZLLL) && Intrinsics.areEqual(this.LJ, c1210410hUi.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadingTipsConfig(loadingText=");
        sb.append(this.LIZ);
        sb.append(", failText=");
        sb.append(this.LIZIZ);
        sb.append(", finishText=");
        sb.append(this.LIZJ);
        sb.append(", finishIconLight=");
        sb.append(this.LIZLLL);
        sb.append(", finishIconDark=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1210410hUi(int i) {
        this.LIZ = "正在生成回答";
        this.LIZIZ = "回答生成失败...";
        this.LIZJ = "已生成回答";
        this.LIZLLL = null;
        this.LJ = null;
    }
}
