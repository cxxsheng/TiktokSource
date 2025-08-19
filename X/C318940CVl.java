package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318940CVl {
    public static final /* synthetic */ int LJ = 0;
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318940CVl)) {
            return false;
        }
        C318940CVl c318940CVl = (C318940CVl) obj;
        return Intrinsics.areEqual(this.LIZ, c318940CVl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c318940CVl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c318940CVl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c318940CVl.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudGameLynxPanelConfig(containerHeight=");
        sb.append(this.LIZ);
        sb.append(", containerWidth=");
        sb.append(this.LIZIZ);
        sb.append(", containerBackground=");
        sb.append(this.LIZJ);
        sb.append(", containerRadius=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318940CVl(Integer num, Integer num2, String str, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = num3;
    }
}
