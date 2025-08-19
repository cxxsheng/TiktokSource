package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A4P, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A4P {
    public final List<IImageModel> LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A4P)) {
            return false;
        }
        C0A4P c0a4p = (C0A4P) obj;
        return Intrinsics.areEqual(this.LIZ, c0a4p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0a4p.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntryInfo(avatars=");
        sb.append(this.LIZ);
        sb.append(", dressId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0A4P(List avatars) {
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        this.LIZ = avatars;
        this.LIZIZ = null;
    }
}
