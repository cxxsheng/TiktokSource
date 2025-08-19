package com.bytedance.android.ec.model.live;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECJump {

    @SerializedName("show_small_window")
    public final boolean LIZ;

    @SerializedName("link_url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECJump)) {
            return false;
        }
        ECJump eCJump = (ECJump) obj;
        return this.LIZ == eCJump.LIZ && Intrinsics.areEqual(this.LIZIZ, eCJump.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECJump(showSmallWindow=");
        sb.append(this.LIZ);
        sb.append(", linkUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLinkUrl() {
        return this.LIZIZ;
    }

    public final boolean getShowSmallWindow() {
        return this.LIZ;
    }

    public ECJump() {
        this(false, null);
    }

    public ECJump(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
