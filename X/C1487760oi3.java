package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oi3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487760oi3 {

    @SerializedName("style")
    public final Map<String, Map<String, String>> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1487760oi3) && Intrinsics.areEqual(this.LIZ, ((C1487760oi3) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, Map<String, String>> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameMountContainerConfig(style=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Map<String, String>> LIZ() {
        return this.LIZ;
    }

    public C1487760oi3() {
        this(MapsKt__MapsKt.mapOf(TuplesKt.to(ProfileManager.VERSION, MapsKt__MapsKt.mapOf(TuplesKt.to("type", "popup"), TuplesKt.to("gravity", "bottom"), TuplesKt.to("height", "5000"), TuplesKt.to("status_bar_color", "black"), TuplesKt.to("trans_status_bar", ProfileManager.VERSION), TuplesKt.to("hide_status_bar", "0"))), TuplesKt.to("2", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "fullscreen"), TuplesKt.to("trans_status_bar", ProfileManager.VERSION), TuplesKt.to("gravity", "bottom"), TuplesKt.to("status_bar_color", "black"), TuplesKt.to("hide_status_bar", "0"), TuplesKt.to("hide_nav_bar", ProfileManager.VERSION), TuplesKt.to("web_bg_color", "#FFFFFFFF"), TuplesKt.to("height_percent", "100"), TuplesKt.to("enable_preload", "main"))), TuplesKt.to("5", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "popup"), TuplesKt.to("gravity", "bottom"), TuplesKt.to("rate_height", "593"), TuplesKt.to("radius", "12"), TuplesKt.to("disable_input_scroll", ProfileManager.VERSION)))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1487760oi3(Map<String, ? extends Map<String, String>> map) {
        this.LIZ = map;
    }
}
