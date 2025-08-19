package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13ju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20136713ju {

    @SerializedName("sort_has_more")
    public final boolean LIZ;

    @SerializedName("item_ids")
    public final String LIZIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final int LIZJ;

    @SerializedName("is_demotion")
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20136713ju)) {
            return false;
        }
        C20136713ju c20136713ju = (C20136713ju) obj;
        return this.LIZ == c20136713ju.LIZ && Intrinsics.areEqual(this.LIZIZ, c20136713ju.LIZIZ) && this.LIZJ == c20136713ju.LIZJ && this.LIZLLL == c20136713ju.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportReachEndResponse(hasMoreSort=");
        sb.append(this.LIZ);
        sb.append(", itemsId=");
        sb.append(this.LIZIZ);
        sb.append(", scene=");
        sb.append(this.LIZJ);
        sb.append(", isDemotion=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public C20136713ju() {
        this(false, "", 0, false);
    }

    public C20136713ju(boolean z, String str, int i, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = z2;
    }
}
