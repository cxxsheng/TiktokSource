package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16A7, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16A7 implements AnonymousClass1688 {
    public List<String> LIZ;
    public UrlModel LIZIZ;

    public C16A7() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16A7)) {
            return false;
        }
        C16A7 c16a7 = (C16A7) obj;
        return Intrinsics.areEqual(this.LIZ, c16a7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16a7.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        UrlModel urlModel = this.LIZIZ;
        return iHashCode + (urlModel == null ? 0 : urlModel.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleOptState(tags=");
        sb.append(this.LIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        new C16A7(null);
    }

    public C16A7(Object obj) {
        List<String> tags = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.LIZ = tags;
        this.LIZIZ = null;
    }
}
