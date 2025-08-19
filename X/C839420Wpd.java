package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wpd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839420Wpd {
    public final Drawable LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Boolean LJ;

    public C839420Wpd() {
        this(null, null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C839420Wpd)) {
            return false;
        }
        C839420Wpd c839420Wpd = (C839420Wpd) obj;
        return Intrinsics.areEqual(this.LIZ, c839420Wpd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c839420Wpd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c839420Wpd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c839420Wpd.LIZLLL) && Intrinsics.areEqual(this.LJ, c839420Wpd.LJ);
    }

    public final int hashCode() {
        Drawable drawable = this.LIZ;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectionItemData(iconDrawable=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZJ);
        sb.append(", textHint=");
        sb.append(this.LIZLLL);
        sb.append(", isInDarkMode=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C839420Wpd(Drawable drawable, String str, String str2, Boolean bool, int i) {
        drawable = (i & 1) != 0 ? null : drawable;
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 8) != 0 ? null : str2;
        bool = (i & 16) != 0 ? null : bool;
        this.LIZ = drawable;
        this.LIZIZ = str;
        this.LIZJ = null;
        this.LIZLLL = str2;
        this.LJ = bool;
    }
}
