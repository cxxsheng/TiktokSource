package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelSpeedOptimize;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tZh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674780tZh {

    @SerializedName("long_press_new_speed_array")
    public final Float[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1674780tZh) && Intrinsics.areEqual(this.LIZ, ((C1674780tZh) obj).LIZ);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpeedOptionConfig(speedOptions=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float[] LIZ() {
        return this.LIZ;
    }

    public C1674780tZh() {
        this(LongPressPanelSpeedOptimize.LIZ);
    }

    public C1674780tZh(Float[] speedOptions) {
        Intrinsics.checkNotNullParameter(speedOptions, "speedOptions");
        this.LIZ = speedOptions;
    }
}
