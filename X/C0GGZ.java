package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GGZ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GGZ {

    @SerializedName("media_type")
    public final Integer LIZ;

    @SerializedName("addr")
    public final UrlStruct LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GGZ)) {
            return false;
        }
        C0GGZ c0ggz = (C0GGZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0ggz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ggz.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        UrlStruct urlStruct = this.LIZIZ;
        return iHashCode + (urlStruct != null ? urlStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiGenerationStructRawMedia(mediaType=");
        sb.append(this.LIZ);
        sb.append(", mediaUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlStruct LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C0GGZ() {
        this((Integer) null, (UrlStruct) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0GGZ(Integer num, UrlModel urlModel) {
        UrlStruct urlStructLIZJ;
        if (urlModel != null) {
            urlStructLIZJ = C416970GGm.LIZJ(urlModel);
        } else {
            urlStructLIZJ = null;
        }
        this(num, urlStructLIZJ);
    }

    public C0GGZ(Integer num, UrlStruct urlStruct) {
        this.LIZ = num;
        this.LIZIZ = urlStruct;
    }
}
