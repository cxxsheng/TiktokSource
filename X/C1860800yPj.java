package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860800yPj {

    @SerializedName("show")
    public final boolean LIZ;

    @SerializedName("icon_uri")
    public final AppImageUri LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1860800yPj)) {
            return false;
        }
        C1860800yPj c1860800yPj = (C1860800yPj) obj;
        return this.LIZ == c1860800yPj.LIZ && Intrinsics.areEqual(this.LIZIZ, c1860800yPj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1860800yPj.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        AppImageUri appImageUri = this.LIZIZ;
        int iHashCode = (i + (appImageUri == null ? 0 : appImageUri.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveChatState(show=");
        sb.append(this.LIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AppImageUri LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C1860800yPj() {
        this(false, null, null);
    }

    public C1860800yPj(boolean z, AppImageUri appImageUri, String str) {
        this.LIZ = z;
        this.LIZIZ = appImageUri;
        this.LIZJ = str;
    }
}
