package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MFC, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MFC {
    public final String LIZ;
    public final int[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MFC)) {
            return false;
        }
        C0MFC c0mfc = (C0MFC) obj;
        return Intrinsics.areEqual(this.LIZ, c0mfc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0mfc.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardPos(aid=");
        sb.append(this.LIZ);
        sb.append(", viewInfo=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0MFC(String str, int[] viewInfo) {
        Intrinsics.checkNotNullParameter(viewInfo, "viewInfo");
        this.LIZ = str;
        this.LIZIZ = viewInfo;
    }
}
