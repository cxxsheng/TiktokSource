package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785470Uko {
    public static final /* synthetic */ int LIZJ = 0;
    public final Map<Long, String> LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C785470Uko)) {
            return false;
        }
        C785470Uko c785470Uko = (C785470Uko) obj;
        return Intrinsics.areEqual(this.LIZ, c785470Uko.LIZ) && Intrinsics.areEqual(this.LIZIZ, c785470Uko.LIZIZ);
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ForwardData(");
        sb.append(this.LIZ.keySet());
        sb.append(", src=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C785470Uko(Map<Long, String> roomMap, String source) {
        Intrinsics.checkNotNullParameter(roomMap, "roomMap");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = roomMap;
        this.LIZIZ = source;
    }
}
