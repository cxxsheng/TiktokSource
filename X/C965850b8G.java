package X;

import com.bytedance.locallife.host.model.UrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965850b8G {

    @SerializedName("activity_label_url")
    public final UrlModel LIZ;

    @SerializedName("config_id")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965850b8G)) {
            return false;
        }
        C965850b8G c965850b8G = (C965850b8G) obj;
        return Intrinsics.areEqual(this.LIZ, c965850b8G.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965850b8G.LIZIZ);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityConfig(activityLabelUrl=");
        sb.append(this.LIZ);
        sb.append(", configId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public C965850b8G() {
        this(null, null);
    }

    public C965850b8G(UrlModel urlModel, Long l) {
        this.LIZ = urlModel;
        this.LIZIZ = l;
    }
}
