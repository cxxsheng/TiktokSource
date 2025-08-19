package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03U0, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03U0 {
    public final List<ECUrlModel> LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03U0)) {
            return false;
        }
        C03U0 c03u0 = (C03U0) obj;
        return Intrinsics.areEqual(this.LIZ, c03u0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c03u0.LIZIZ);
    }

    public final int hashCode() {
        List<ECUrlModel> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleInfo(labels=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C03U0(List<? extends ECUrlModel> list, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = list;
        this.LIZIZ = text;
    }
}
