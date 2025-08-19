package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AZv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269120AZv {

    @SerializedName("module_title_icon")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final UrlModel LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C269120AZv) && Intrinsics.areEqual(this.LIZ, ((C269120AZv) obj).LIZ);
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
        sb.append("COIModuleSkinConfig(moduleTitleIcon=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.LIZ;
    }

    public C269120AZv() {
        this(null);
    }

    public C269120AZv(UrlModel urlModel) {
        this.LIZ = urlModel;
    }
}
