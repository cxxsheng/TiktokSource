package X;

import com.bytedance.android.shopping.anchorv4.voavhs.head.view.FeaturedComment;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319070CVy {

    @SerializedName("buy_show_comment")
    public final C0CWT LIZ;

    @SerializedName("featured_comment")
    public final FeaturedComment LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319070CVy)) {
            return false;
        }
        C319070CVy c319070CVy = (C319070CVy) obj;
        return Intrinsics.areEqual(this.LIZ, c319070CVy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319070CVy.LIZIZ);
    }

    public final int hashCode() {
        C0CWT c0cwt = this.LIZ;
        int iHashCode = (c0cwt == null ? 0 : c0cwt.hashCode()) * 31;
        FeaturedComment featuredComment = this.LIZIZ;
        return iHashCode + (featuredComment != null ? featuredComment.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeadCommentInfo(featuredShow=");
        sb.append(this.LIZ);
        sb.append(", featuredComment=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FeaturedComment LIZ() {
        return this.LIZIZ;
    }

    public final C0CWT LIZIZ() {
        return this.LIZ;
    }

    public C319070CVy() {
        this(null, null);
    }

    public C319070CVy(C0CWT c0cwt, FeaturedComment featuredComment) {
        this.LIZ = c0cwt;
        this.LIZIZ = featuredComment;
    }
}
