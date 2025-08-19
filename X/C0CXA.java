package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXA, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CXA {
    public final String LIZ;
    public final List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CXA)) {
            return false;
        }
        C0CXA c0cxa = (C0CXA) obj;
        return Intrinsics.areEqual(this.LIZ, c0cxa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cxa.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Integer> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicBeatSimpleInfo(musicId=");
        sb.append(this.LIZ);
        sb.append(", beats=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CXA(String str, List<Integer> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
