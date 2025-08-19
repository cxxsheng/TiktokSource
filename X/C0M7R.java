package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M7R, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M7R {

    @SerializedName("fast_album_config")
    public final C0M7S LIZ;

    @SerializedName("im_album_config")
    public final C0M7C LIZIZ;

    @SerializedName("cache_config")
    public final C0M7D LIZJ;

    @SerializedName("common_config")
    public final C0M6W LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0M7R)) {
            return false;
        }
        C0M7R c0m7r = (C0M7R) obj;
        return Intrinsics.areEqual(this.LIZ, c0m7r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0m7r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0m7r.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0m7r.LIZLLL);
    }

    public final int hashCode() {
        C0M7S c0m7s = this.LIZ;
        int iHashCode = (c0m7s == null ? 0 : c0m7s.hashCode()) * 31;
        C0M7C c0m7c = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0m7c == null ? 0 : c0m7c.hashCode())) * 31;
        C0M7D c0m7d = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0m7d == null ? 0 : c0m7d.hashCode())) * 31;
        C0M6W c0m6w = this.LIZLLL;
        return iHashCode3 + (c0m6w != null ? c0m6w.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImMediaDataConfig(fastAlbumQueryConfig=");
        sb.append(this.LIZ);
        sb.append(", imAlbumQueryConfig=");
        sb.append(this.LIZIZ);
        sb.append(", cacheConfig=");
        sb.append(this.LIZJ);
        sb.append(", commonConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0M7D LIZ() {
        return this.LIZJ;
    }

    public final C0M6W LIZIZ() {
        return this.LIZLLL;
    }

    public C0M7R() {
        this(new C0M7S(50, 1000, QueryMediaType.All), new C0M7C(LivePhotoEditExperiments.DEFAULT, QueryMediaType.All, false, true), new C0M7D(1000, 100), new C0M6W(3, 512, 384, false, false, true, true, true, true, true, 1, true, 20, 12, 8, 10, true));
    }

    public C0M7R(C0M7S c0m7s, C0M7C c0m7c, C0M7D c0m7d, C0M6W c0m6w) {
        this.LIZ = c0m7s;
        this.LIZIZ = c0m7c;
        this.LIZJ = c0m7d;
        this.LIZLLL = c0m6w;
    }
}
