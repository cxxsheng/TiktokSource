package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09KK, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09KK {

    @SerializedName("highlight_info")
    public final C09KL LIZ;

    @SerializedName("episode_info")
    public Aweme LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C09KK)) {
            return false;
        }
        C09KK c09kk = (C09KK) obj;
        return Intrinsics.areEqual(this.LIZ, c09kk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c09kk.LIZIZ);
    }

    public final int hashCode() {
        C09KL c09kl = this.LIZ;
        int iHashCode = (c09kl == null ? 0 : c09kl.hashCode()) * 31;
        Aweme aweme = this.LIZIZ;
        return iHashCode + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewLVideoStruct(highlightInfo=");
        sb.append(this.LIZ);
        sb.append(", episodeInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.LIZIZ;
    }

    public final C09KL LIZIZ() {
        return this.LIZ;
    }

    public C09KK() {
        this(null, null);
    }

    public C09KK(C09KL c09kl, Aweme aweme) {
        this.LIZ = c09kl;
        this.LIZIZ = aweme;
    }
}
