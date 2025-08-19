package X;

import com.bytedance.ies.bullet.service.base.CacheItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0psz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532980psz {
    public C1532920pst LIZ;

    public C1532980psz(int i) {
        this.LIZ = new C1532920pst(i);
    }

    public final CacheItem LIZ(Object uniqueSchema, boolean z) {
        Intrinsics.checkNotNullParameter(uniqueSchema, "uniqueSchema");
        if (z) {
            return this.LIZ.remove(uniqueSchema);
        }
        return this.LIZ.get(uniqueSchema);
    }
}
