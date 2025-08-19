package X;

import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18N6, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18N6 {
    public final C18N5 LIZ;
    public final C18N5 LIZIZ;
    public final CommonLifecycle LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18N6)) {
            return false;
        }
        C18N6 c18n6 = (C18N6) obj;
        return Intrinsics.areEqual(this.LIZ, c18n6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18n6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18n6.LIZJ) && this.LIZLLL == c18n6.LIZLLL && Intrinsics.areEqual(this.LJ, c18n6.LJ);
    }

    public final int hashCode() {
        C18N5 c18n5 = this.LIZ;
        int iHashCode = (c18n5 == null ? 0 : c18n5.hashCode()) * 31;
        C18N5 c18n52 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c18n52 == null ? 0 : c18n52.hashCode())) * 31;
        CommonLifecycle commonLifecycle = this.LIZJ;
        return ((((iHashCode2 + (commonLifecycle != null ? commonLifecycle.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogModel(aLogParam=");
        sb.append(this.LIZ);
        sb.append(", debugLog=");
        sb.append(this.LIZIZ);
        sb.append(", context=");
        sb.append(this.LIZJ);
        sb.append(", allowDelay=");
        sb.append(this.LIZLLL);
        sb.append(", tag=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18N6(C18N5 c18n5, C18N5 c18n52, boolean z, String tag, int i) {
        c18n5 = (i & 1) != 0 ? null : c18n5;
        c18n52 = (i & 2) != 0 ? null : c18n52;
        z = (i & 8) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = c18n5;
        this.LIZIZ = c18n52;
        this.LIZJ = null;
        this.LIZLLL = z;
        this.LJ = tag;
    }
}
