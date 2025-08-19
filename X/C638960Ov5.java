package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ov5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C638960Ov5 {
    public final String LIZ;
    public final Pair<Integer, Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C638960Ov5)) {
            return false;
        }
        C638960Ov5 c638960Ov5 = (C638960Ov5) obj;
        return Intrinsics.areEqual(this.LIZ, c638960Ov5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c638960Ov5.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Pair<Integer, Integer> pair = this.LIZIZ;
        return iHashCode + (pair != null ? pair.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewLiveStreamConfig(sdkParams=");
        sb.append(this.LIZ);
        sb.append(", landscapeRatio=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C638960Ov5(String str, Pair<Integer, Integer> pair) {
        this.LIZ = str;
        this.LIZIZ = pair;
    }
}
