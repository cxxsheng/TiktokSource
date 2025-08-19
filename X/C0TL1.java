package X;

import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TL1, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TL1 {
    public final Parcelable LIZ;
    public final Parcelable LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TL1)) {
            return false;
        }
        C0TL1 c0tl1 = (C0TL1) obj;
        return Intrinsics.areEqual(this.LIZ, c0tl1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0tl1.LIZIZ);
    }

    public final int hashCode() {
        Parcelable parcelable = this.LIZ;
        int iHashCode = (parcelable == null ? 0 : parcelable.hashCode()) * 31;
        Parcelable parcelable2 = this.LIZIZ;
        return iHashCode + (parcelable2 != null ? parcelable2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RestoredStateData(titleState=");
        sb.append(this.LIZ);
        sb.append(", contentState=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0TL1(Parcelable parcelable, Parcelable parcelable2) {
        this.LIZ = parcelable;
        this.LIZIZ = parcelable2;
    }
}
