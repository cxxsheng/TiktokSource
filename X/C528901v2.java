package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01v2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C528901v2 {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C528901v2)) {
            return false;
        }
        C528901v2 c528901v2 = (C528901v2) obj;
        return Intrinsics.areEqual(this.LIZ, c528901v2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c528901v2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c528901v2.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenCommentInputPanelEvent(inputHint=");
        sb.append(this.LIZ);
        sb.append(", logExtra=");
        sb.append(this.LIZIZ);
        sb.append(", pageHashCode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C528901v2(Integer num, String str, Map map) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = num;
    }
}
