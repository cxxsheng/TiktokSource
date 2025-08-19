package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.newdetail.component.feed.grid.DataType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.163K, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C163K {
    public final DataType LIZ;
    public final float LIZIZ;
    public final UrlModel LIZJ;

    public C163K() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C163K)) {
            return false;
        }
        C163K c163k = (C163K) obj;
        return this.LIZ == c163k.LIZ && Float.compare(this.LIZIZ, c163k.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c163k.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        UrlModel urlModel = this.LIZJ;
        return iHashCode + (urlModel == null ? 0 : urlModel.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverData(type=");
        sb.append(this.LIZ);
        sb.append(", radio=");
        sb.append(this.LIZIZ);
        sb.append(", urlModel=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C163K(DataType dataType, int i) {
        this((i & 1) != 0 ? DataType.VIDEO : dataType, 0.0f, null);
    }

    public C163K(DataType type, float f, UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = f;
        this.LIZJ = urlModel;
    }
}
