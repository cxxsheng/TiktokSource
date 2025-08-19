package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851810XMy {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Integer LIZLLL;
    public final Float LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C851810XMy)) {
            return false;
        }
        C851810XMy c851810XMy = (C851810XMy) obj;
        return this.LIZ == c851810XMy.LIZ && Intrinsics.areEqual(this.LIZIZ, c851810XMy.LIZIZ) && this.LIZJ == c851810XMy.LIZJ && Intrinsics.areEqual(this.LIZLLL, c851810XMy.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c851810XMy.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.LJ;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchTextItemConfig(id=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", checked=");
        sb.append(this.LIZJ);
        sb.append(", textColor=");
        sb.append(this.LIZLLL);
        sb.append(", textSize=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C851810XMy(int i, String text, boolean z, int i2) {
        z = (i2 & 4) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = i;
        this.LIZIZ = text;
        this.LIZJ = z;
        this.LIZLLL = null;
        this.LJ = null;
    }
}
