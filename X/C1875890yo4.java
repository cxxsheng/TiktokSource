package X;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yo4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875890yo4 {
    public final long LIZ;
    public final CKGenericTemplateModel LIZIZ;

    public C1875890yo4() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1875890yo4)) {
            return false;
        }
        C1875890yo4 c1875890yo4 = (C1875890yo4) obj;
        return this.LIZ == c1875890yo4.LIZ && Intrinsics.areEqual(this.LIZIZ, c1875890yo4.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        CKGenericTemplateModel cKGenericTemplateModel = this.LIZIZ;
        return i + (cKGenericTemplateModel == null ? 0 : cKGenericTemplateModel.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadTemplateSuccess(duration=");
        sb.append(this.LIZ);
        sb.append(", template=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1875890yo4(CKGenericTemplateModel cKGenericTemplateModel, int i) {
        cKGenericTemplateModel = (i & 2) != 0 ? null : cKGenericTemplateModel;
        this.LIZ = 0L;
        this.LIZIZ = cKGenericTemplateModel;
    }
}
