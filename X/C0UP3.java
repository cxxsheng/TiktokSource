package X;

import com.bytedance.live.richcontent.resource.cache.ResourceCache$CacheType;
import com.bytedance.live.richcontent.resource.cache.ResourceCache$ReferenceType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UP3, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UP3 {
    public final String LIZ;
    public final ResourceCache$CacheType LIZIZ;
    public final ResourceCache$ReferenceType LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UP3) {
            return CheckNpe.checkEqual(((C0UP3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResourceCache$CacheParams:%s,%s,%s,%s", LIZ());
    }

    public C0UP3(String name, ResourceCache$CacheType cacheType, ResourceCache$ReferenceType referenceType, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        Intrinsics.checkNotNullParameter(referenceType, "referenceType");
        this.LIZ = name;
        this.LIZIZ = cacheType;
        this.LIZJ = referenceType;
        this.LIZLLL = i;
    }
}
