package X;

import cn.ever.cloud.sdk.entity.EcTaskItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcItemStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.adapter.SelectStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Khn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C528800Khn {
    public final C528780Khl LIZ;
    public final int LIZIZ;
    public boolean LIZJ;
    public EcTaskItem LIZLLL;
    public EcItemStatus LJ;
    public String LJFF;
    public boolean LJI;
    public SelectStatus LJII;

    public C528800Khn() {
        this(null, 0, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C528800Khn)) {
            return false;
        }
        C528800Khn c528800Khn = (C528800Khn) obj;
        return Intrinsics.areEqual(this.LIZ, c528800Khn.LIZ) && this.LIZIZ == c528800Khn.LIZIZ;
    }

    public final int hashCode() {
        C528780Khl c528780Khl = this.LIZ;
        return ((c528780Khl == null ? 0 : c528780Khl.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAssetItemModel(asset=");
        sb.append(this.LIZ);
        sb.append(", style=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C528800Khn(C528780Khl c528780Khl, int i, int i2) {
        c528780Khl = (i2 & 1) != 0 ? null : c528780Khl;
        i = (i2 & 2) != 0 ? 0 : i;
        this.LIZ = c528780Khl;
        this.LIZIZ = i;
        this.LJ = EcItemStatus.DONE;
        this.LJII = SelectStatus.NORMAL;
    }
}
