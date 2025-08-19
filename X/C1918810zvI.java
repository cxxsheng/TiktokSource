package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918810zvI {

    @SerializedName("shoot_position_collect_schema")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1918810zvI) && Intrinsics.areEqual(this.LIZ, ((C1918810zvI) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(collectTabSchema=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1918810zvI() {
        this("aweme://hunter_lynxview?hide_nav_bar=1&channel=lynx_shoot_position&bundle=pages%2Fcollect%2Ftemplate.js&enable_prefetch=1&settings_key=shoot_position_config&should_full_screen=1&status_font_mode=dark&font_scale=1");
    }

    public C1918810zvI(String str) {
        this.LIZ = str;
    }
}
