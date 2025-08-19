package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414050G5g {

    @SerializedName("icon_key")
    public final String LIZ;

    @SerializedName("url_struct")
    public final UrlModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C414050G5g)) {
            return false;
        }
        C414050G5g c414050G5g = (C414050G5g) obj;
        return Intrinsics.areEqual(this.LIZ, c414050G5g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c414050G5g.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.LIZIZ;
        return iHashCode + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiScoreIconUriMap(iconKey=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final UrlModel LIZIZ() {
        return this.LIZIZ;
    }

    public C414050G5g() {
        this(null, null);
    }

    public C414050G5g(String str, UrlModel urlModel) {
        this.LIZ = str;
        this.LIZIZ = urlModel;
    }
}
