package X;

import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pv4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534270pv4 {
    public final AnnieXLynxView LIZ;
    public final Object LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1534270pv4)) {
            return false;
        }
        C1534270pv4 c1534270pv4 = (C1534270pv4) obj;
        return Intrinsics.areEqual(this.LIZ, c1534270pv4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1534270pv4.LIZIZ) && this.LIZJ == c1534270pv4.LIZJ;
    }

    public final int hashCode() {
        AnnieXLynxView annieXLynxView = this.LIZ;
        int iHashCode = (annieXLynxView == null ? 0 : annieXLynxView.hashCode()) * 31;
        Object obj = this.LIZIZ;
        return ((iHashCode + (obj != null ? obj.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnieXLynxInfo(annieXView=");
        sb.append(this.LIZ);
        sb.append(", annieXTemplateData=");
        sb.append(this.LIZIZ);
        sb.append(", isCacheData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1534270pv4(AnnieXLynxView annieXLynxView, Object obj, boolean z) {
        this.LIZ = annieXLynxView;
        this.LIZIZ = obj;
        this.LIZJ = z;
    }
}
