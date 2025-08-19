package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iUr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248940iUr {

    @SerializedName("enable_settings_incremental_updates")
    public final boolean LIZ;

    @SerializedName("gecko_cache_channel_count")
    public final int LIZIZ;

    @SerializedName("fps_drop_frame_config")
    public final C1248880iUl LIZJ;

    @SerializedName("ad_forest_config")
    public final C1248950iUs LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1248940iUr)) {
            return false;
        }
        C1248940iUr c1248940iUr = (C1248940iUr) obj;
        return this.LIZ == c1248940iUr.LIZ && this.LIZIZ == c1248940iUr.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1248940iUr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1248940iUr.LIZLLL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = ((r0 * 31) + this.LIZIZ) * 31;
        C1248880iUl c1248880iUl = this.LIZJ;
        int iHashCode = (i + (c1248880iUl == null ? 0 : c1248880iUl.hashCode())) * 31;
        C1248950iUs c1248950iUs = this.LIZLLL;
        return iHashCode + (c1248950iUs != null ? c1248950iUs.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDASdkRuntimeSettingsModel(enableSettingsIncrementalUpdates=");
        sb.append(this.LIZ);
        sb.append(", geckoCacheChannelCount=");
        sb.append(this.LIZIZ);
        sb.append(", fpsDropFrameSettingConfig=");
        sb.append(this.LIZJ);
        sb.append(", adForestConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1248950iUs LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final C1248880iUl LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C1248940iUr() {
        this(false, 0, new C1248880iUl(false, null, null, 0, 15, null), new C1248950iUs(30, 1, true));
    }

    public C1248940iUr(boolean z, int i, C1248880iUl c1248880iUl, C1248950iUs c1248950iUs) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = c1248880iUl;
        this.LIZLLL = c1248950iUs;
    }
}
