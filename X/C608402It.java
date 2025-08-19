package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02It, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C608402It {

    @SerializedName("aweme_enhance_info_map")
    public final HashMap<String, C032B> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C608402It) && Intrinsics.areEqual(this.LIZ, ((C608402It) obj).LIZ);
    }

    public final int hashCode() {
        HashMap<String, C032B> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnhanceInfoResponse(enhanceInfos=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashMap<String, C032B> LIZ() {
        return this.LIZ;
    }

    public C608402It() {
        this(null);
    }

    public C608402It(HashMap<String, C032B> map) {
        this.LIZ = map;
    }
}
