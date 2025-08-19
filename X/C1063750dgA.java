package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dgA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063750dgA {
    public final boolean LIZ = true;
    public final List<TextExtraStruct> LIZIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1063750dgA)) {
            return false;
        }
        C1063750dgA c1063750dgA = (C1063750dgA) obj;
        return this.LIZ == c1063750dgA.LIZ && Intrinsics.areEqual(this.LIZIZ, c1063750dgA.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<TextExtraStruct> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditInputExtraParam(needSetExtra=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
