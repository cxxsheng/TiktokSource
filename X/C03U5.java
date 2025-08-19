package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03U5, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03U5 {

    @SerializedName("inner_page_background")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final UrlModel LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C03U5) && Intrinsics.areEqual(this.LIZ, ((C03U5) obj).LIZ);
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
        sb.append("PoiInnerPageSkinStyle(innerPageBackground=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.LIZ;
    }

    public C03U5() {
        this(null);
    }

    public C03U5(UrlModel urlModel) {
        this.LIZ = urlModel;
    }
}
