package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rhb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707040Rhb {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("shoot_way_list")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C707040Rhb)) {
            return false;
        }
        C707040Rhb c707040Rhb = (C707040Rhb) obj;
        return this.LIZ == c707040Rhb.LIZ && Intrinsics.areEqual(this.LIZIZ, c707040Rhb.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerPresetOptimizeConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", shootWays=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C707040Rhb() {
        this(true, "single_song,draft_again,direct_shoot,prop_reuse,prop_page");
    }

    public C707040Rhb(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
