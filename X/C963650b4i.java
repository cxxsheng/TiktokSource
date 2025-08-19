package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963650b4i {
    public final List<C962330b2a> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963650b4i) && Intrinsics.areEqual(this.LIZ, ((C963650b4i) obj).LIZ);
    }

    public final int hashCode() {
        List<C962330b2a> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudienceGameDetailInfoV6Descriptions(additionalDescriptionList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963650b4i() {
        this(null);
    }

    public C963650b4i(List<C962330b2a> list) {
        this.LIZ = list;
    }
}
