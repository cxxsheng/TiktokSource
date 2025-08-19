package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ijg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479010Ijg {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C479010Ijg)) {
            return false;
        }
        C479010Ijg c479010Ijg = (C479010Ijg) obj;
        return Intrinsics.areEqual(this.LIZ, c479010Ijg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c479010Ijg.LIZIZ) && this.LIZJ == c479010Ijg.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameClubDataModel(dataJson=");
        sb.append(this.LIZ);
        sb.append(", signature=");
        sb.append(this.LIZIZ);
        sb.append(", authStatus=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C479010Ijg(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
