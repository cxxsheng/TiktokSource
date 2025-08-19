package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617710O4o {
    public final Function0<Unit> LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C617710O4o)) {
            return false;
        }
        C617710O4o c617710O4o = (C617710O4o) obj;
        return Intrinsics.areEqual(this.LIZ, c617710O4o.LIZ) && this.LIZIZ == c617710O4o.LIZIZ && Intrinsics.areEqual(this.LIZJ, c617710O4o.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c617710O4o.LIZLLL) && this.LJ == c617710O4o.LJ;
    }

    public final int hashCode() {
        Function0<Unit> function0 = this.LIZ;
        return ((((((((function0 == null ? 0 : function0.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECShopShareActionEntry(action=");
        sb.append(this.LIZ);
        sb.append(", iconId=");
        sb.append(this.LIZIZ);
        sb.append(", key=");
        sb.append(this.LIZJ);
        sb.append(", labelText=");
        sb.append(this.LIZLLL);
        sb.append(", type=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C617710O4o() {
        this(null, 0, "", "", 0);
    }

    public C617710O4o(Function0<Unit> function0, int i, String key, String labelText, int i2) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(labelText, "labelText");
        this.LIZ = function0;
        this.LIZIZ = i;
        this.LIZJ = key;
        this.LIZLLL = labelText;
        this.LJ = i2;
    }
}
