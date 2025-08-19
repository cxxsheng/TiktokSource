package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.TabActivityBgStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963710b4o {

    @SerializedName("tab_bg_img")
    public final TabActivityBgStruct LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963710b4o) && Intrinsics.areEqual(this.LIZ, ((C963710b4o) obj).LIZ);
    }

    public final int hashCode() {
        TabActivityBgStruct tabActivityBgStruct = this.LIZ;
        if (tabActivityBgStruct == null) {
            return 0;
        }
        return tabActivityBgStruct.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponBackgroundNodeInfo(tabBgImg=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TabActivityBgStruct LIZ() {
        return this.LIZ;
    }

    public C963710b4o() {
        this(null);
    }

    public C963710b4o(TabActivityBgStruct tabActivityBgStruct) {
        this.LIZ = tabActivityBgStruct;
    }
}
