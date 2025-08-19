package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13vg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20209713vg {

    @SerializedName("show")
    public final Boolean LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    @SerializedName("cover_image")
    public final C207554163p LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20209713vg)) {
            return false;
        }
        C20209713vg c20209713vg = (C20209713vg) obj;
        return Intrinsics.areEqual(this.LIZ, c20209713vg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20209713vg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20209713vg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20209713vg.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C207554163p c207554163p = this.LIZLLL;
        return iHashCode3 + (c207554163p != null ? c207554163p.hashCode() : 0);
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

    public final C207554163p LIZ() {
        return this.LIZLLL;
    }

    public C20209713vg() {
        this(Boolean.FALSE, null, null, null);
    }

    public C20209713vg(Boolean bool, String str, String str2, C207554163p c207554163p) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c207554163p;
    }
}
