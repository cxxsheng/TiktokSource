package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03bM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C916503bM {
    public final Drawable LIZ;
    public final int LIZIZ;
    public final Map<String, Object> LIZJ;

    public C916503bM() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C916503bM)) {
            return false;
        }
        C916503bM c916503bM = (C916503bM) obj;
        return Intrinsics.areEqual(this.LIZ, c916503bM.LIZ) && this.LIZIZ == c916503bM.LIZIZ && Intrinsics.areEqual(this.LIZJ, c916503bM.LIZJ);
    }

    public final int hashCode() {
        Drawable drawable = this.LIZ;
        return ((((drawable == null ? 0 : drawable.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadedImages(drawable=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C916503bM(Drawable drawable, int i) {
        HashMap map = new HashMap();
        this.LIZ = drawable;
        this.LIZIZ = i;
        this.LIZJ = map;
    }
}
