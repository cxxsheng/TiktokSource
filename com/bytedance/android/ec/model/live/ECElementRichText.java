package com.bytedance.android.ec.model.live;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ECElementRichText {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<ECCustomizedElement> LIZ;

    @SerializedName("max_width")
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECElementRichText)) {
            return false;
        }
        ECElementRichText eCElementRichText = (ECElementRichText) obj;
        return Intrinsics.areEqual(this.LIZ, eCElementRichText.LIZ) && this.LIZIZ == eCElementRichText.LIZIZ;
    }

    public final int hashCode() {
        List<ECCustomizedElement> list = this.LIZ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECElementRichText(content=");
        sb.append(this.LIZ);
        sb.append(", maxWidth=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ECCustomizedElement> getContent() {
        return this.LIZ;
    }

    public final long getMaxWidth() {
        return this.LIZIZ;
    }

    public ECElementRichText() {
        this(null, 0L);
    }

    public ECElementRichText(List<ECCustomizedElement> list, long j) {
        this.LIZ = list;
        this.LIZIZ = j;
    }
}
