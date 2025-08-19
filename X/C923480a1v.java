package X;

import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923480a1v {

    @SerializedName("carousel_interval")
    public final long LIZ;

    @SerializedName("carousel_list")
    public final List<PreviewExtendArea> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C923480a1v)) {
            return false;
        }
        C923480a1v c923480a1v = (C923480a1v) obj;
        return this.LIZ == c923480a1v.LIZ && Intrinsics.areEqual(this.LIZIZ, c923480a1v.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<PreviewExtendArea> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ecom(carouselInterval=");
        sb.append(this.LIZ);
        sb.append(", carouselList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final List<PreviewExtendArea> LIZIZ() {
        return this.LIZIZ;
    }

    public C923480a1v() {
        this(0L, null);
    }

    public C923480a1v(long j, List<PreviewExtendArea> list) {
        this.LIZ = j;
        this.LIZIZ = list;
    }
}
