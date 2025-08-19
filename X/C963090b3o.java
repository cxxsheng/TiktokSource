package X;

import com.bytedance.im.core.model.TopMessageModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963090b3o {
    public final List<TopMessageModel> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963090b3o) && Intrinsics.areEqual(this.LIZ, ((C963090b3o) obj).LIZ);
    }

    public final int hashCode() {
        List<TopMessageModel> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopMessageModelList(topMessageModels=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963090b3o(List<TopMessageModel> list) {
        this.LIZ = list;
    }
}
