package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969640bEN {
    public final String LIZ;
    public final Float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969640bEN)) {
            return false;
        }
        C969640bEN c969640bEN = (C969640bEN) obj;
        return Intrinsics.areEqual(this.LIZ, c969640bEN.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c969640bEN.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.LIZIZ;
        return iHashCode + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderImageInfo(headImage=");
        sb.append(this.LIZ);
        sb.append(", headWhRatio=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C969640bEN(String str, Float f) {
        this.LIZ = str;
        this.LIZIZ = f;
    }
}
