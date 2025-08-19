package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B4N, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B4N {

    @SerializedName("horizontal_cover")
    public final UrlModel LIZ;

    @SerializedName("vertical_cover")
    public final UrlModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1B4N)) {
            return false;
        }
        C1B4N c1b4n = (C1B4N) obj;
        return Intrinsics.areEqual(this.LIZ, c1b4n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1b4n.LIZIZ);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        UrlModel urlModel2 = this.LIZIZ;
        return iHashCode + (urlModel2 != null ? urlModel2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmallBannerCover(horiCover=");
        sb.append(this.LIZ);
        sb.append(", verticalCover=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.LIZ;
    }

    public final UrlModel LIZIZ() {
        return this.LIZIZ;
    }

    public C1B4N() {
        this(null, null);
    }

    public C1B4N(UrlModel urlModel, UrlModel urlModel2) {
        this.LIZ = urlModel;
        this.LIZIZ = urlModel2;
    }
}
