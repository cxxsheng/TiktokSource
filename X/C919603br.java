package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03br, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C919603br {

    @SerializedName("img_url")
    public final UrlModel LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C919603br) && Intrinsics.areEqual(this.LIZ, ((C919603br) obj).LIZ);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        if (urlModel == null) {
            return 0;
        }
        return urlModel.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImgUrl(urlModel=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.LIZ;
    }

    public C919603br() {
        this(null);
    }

    public C919603br(UrlModel urlModel) {
        this.LIZ = urlModel;
    }
}
