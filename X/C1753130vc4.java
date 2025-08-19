package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vc4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753130vc4 {
    public static int LIZJ;
    public final List<C1733130v5o> LIZ;
    public final int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopMsgData(topMessageModels=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.LIZIZ;
    }

    public C1753130vc4(List<C1733130v5o> list) {
        this.LIZ = list;
        int i = LIZJ;
        LIZJ = i + 1;
        this.LIZIZ = i;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1753130vc4.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.TopMsgData");
        C1753130vc4 c1753130vc4 = (C1753130vc4) obj;
        if (this.LIZIZ == c1753130vc4.LIZIZ && Intrinsics.areEqual(this.LIZ, c1753130vc4.LIZ)) {
            return true;
        }
        return false;
    }
}
