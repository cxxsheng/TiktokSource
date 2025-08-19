package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968610bCi {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968610bCi)) {
            return false;
        }
        C968610bCi c968610bCi = (C968610bCi) obj;
        return Intrinsics.areEqual(this.LIZ, c968610bCi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968610bCi.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderEvent(scene=");
        sb.append(this.LIZ);
        sb.append(", packageName=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968610bCi(String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = str;
    }
}
