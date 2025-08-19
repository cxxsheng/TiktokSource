package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FDf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390640FDf {
    public final String LIZ;
    public final InterfaceC1359105Dm LIZIZ;
    public final Integer LIZJ;

    public C390640FDf() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C390640FDf)) {
            return false;
        }
        C390640FDf c390640FDf = (C390640FDf) obj;
        return Intrinsics.areEqual(this.LIZ, c390640FDf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c390640FDf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c390640FDf.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        InterfaceC1359105Dm interfaceC1359105Dm = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC1359105Dm == null ? 0 : interfaceC1359105Dm.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleConfig(title=");
        sb.append(this.LIZ);
        sb.append(", rightTextBtnRender=");
        sb.append(this.LIZIZ);
        sb.append(", leftDrawable=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C390640FDf(String title, C0FEL c0fel, Integer num, int i) {
        title = (i & 1) != 0 ? "" : title;
        c0fel = (i & 2) != 0 ? null : c0fel;
        num = (i & 4) != 0 ? null : num;
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        this.LIZIZ = c0fel;
        this.LIZJ = num;
    }
}
