package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.dito.poi.component.DataType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.162x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207536162x {
    public final DataType LIZ;
    public final float LIZIZ;
    public final UrlModel LIZJ;

    public C207536162x() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C207536162x)) {
            return false;
        }
        C207536162x c207536162x = (C207536162x) obj;
        return this.LIZ == c207536162x.LIZ && Float.compare(this.LIZIZ, c207536162x.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c207536162x.LIZJ);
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

    public /* synthetic */ C207536162x(DataType dataType, int i) {
        this((i & 1) != 0 ? DataType.VIDEO : dataType, 0.0f, null);
    }

    public C207536162x(DataType type, float f, UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = f;
        this.LIZJ = urlModel;
    }
}
