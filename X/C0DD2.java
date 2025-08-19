package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DD2, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DD2 {
    public final ECUrlModel LIZ;
    public final C339620DCz LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DD2)) {
            return false;
        }
        C0DD2 c0dd2 = (C0DD2) obj;
        return Intrinsics.areEqual(this.LIZ, c0dd2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dd2.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C339620DCz c339620DCz = this.LIZIZ;
        return iHashCode + (c339620DCz == null ? 0 : c339620DCz.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageItemData(image=");
        sb.append(this.LIZ);
        sb.append(", inflowProduct=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0DD2(ECUrlModel image, C339620DCz c339620DCz) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.LIZ = image;
        this.LIZIZ = c339620DCz;
    }
}
