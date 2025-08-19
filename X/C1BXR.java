package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BXR, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BXR {

    @SerializedName(LiveAudienceAvatarConfig.DEFAULT)
    public final C1BXV LIZ;

    @SerializedName("big_font_mode")
    public final C1BXV LIZIZ;

    @SerializedName("elder_mode")
    public final C1BXV LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BXR)) {
            return false;
        }
        C1BXR c1bxr = (C1BXR) obj;
        return Intrinsics.areEqual(this.LIZ, c1bxr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1bxr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1bxr.LIZJ);
    }

    public final int hashCode() {
        C1BXV c1bxv = this.LIZ;
        int iHashCode = (c1bxv == null ? 0 : c1bxv.hashCode()) * 31;
        C1BXV c1bxv2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1bxv2 == null ? 0 : c1bxv2.hashCode())) * 31;
        C1BXV c1bxv3 = this.LIZJ;
        return iHashCode2 + (c1bxv3 != null ? c1bxv3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OriginHomePageTabUiConfig(normal=");
        sb.append(this.LIZ);
        sb.append(", bigFontMode=");
        sb.append(this.LIZIZ);
        sb.append(", elderMode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1BXV LIZ() {
        return this.LIZIZ;
    }

    public final C1BXV LIZIZ() {
        return this.LIZJ;
    }

    public final C1BXV LIZJ() {
        return this.LIZ;
    }

    public C1BXR() {
        this(null, null, null);
    }

    public C1BXR(C1BXV c1bxv, C1BXV c1bxv2, C1BXV c1bxv3) {
        this.LIZ = c1bxv;
        this.LIZIZ = c1bxv2;
        this.LIZJ = c1bxv3;
    }
}
