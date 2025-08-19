package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bjm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300710Bjm {

    @SerializedName("style")
    public final int LIZ;

    @SerializedName("cover")
    public final UrlModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C300710Bjm)) {
            return false;
        }
        C300710Bjm c300710Bjm = (C300710Bjm) obj;
        return this.LIZ == c300710Bjm.LIZ && Intrinsics.areEqual(this.LIZIZ, c300710Bjm.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        UrlModel urlModel = this.LIZIZ;
        return i + (urlModel == null ? 0 : urlModel.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongVideoCover(style=");
        sb.append(this.LIZ);
        sb.append(", cover=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C300710Bjm() {
        this(2, null);
    }

    public C300710Bjm(int i, UrlModel urlModel) {
        this.LIZ = i;
        this.LIZIZ = urlModel;
    }
}
