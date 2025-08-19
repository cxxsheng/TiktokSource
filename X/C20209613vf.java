package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20209613vf {

    @SerializedName("show")
    public final Boolean LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    @SerializedName("cover_image")
    public final C207555163q LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20209613vf)) {
            return false;
        }
        C20209613vf c20209613vf = (C20209613vf) obj;
        return Intrinsics.areEqual(this.LIZ, c20209613vf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20209613vf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20209613vf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20209613vf.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C207555163q c207555163q = this.LIZLLL;
        return iHashCode3 + (c207555163q != null ? c207555163q.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiNavigationIcon(show=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", coverImage=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20209613vf() {
        this(Boolean.FALSE, null, null, null);
    }

    public C20209613vf(Boolean bool, String str, String str2, C207555163q c207555163q) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c207555163q;
    }
}
