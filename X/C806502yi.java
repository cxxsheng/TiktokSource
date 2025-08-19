package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C806502yi {

    @SerializedName("sticker_info_map")
    public final Map<String, Emoji> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C806502yi) && Intrinsics.areEqual(this.LIZ, ((C806502yi) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, Emoji> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmojiUploadResponse(stickers=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Emoji> LIZ() {
        return this.LIZ;
    }

    public C806502yi() {
        this(null);
    }

    public C806502yi(Map<String, Emoji> map) {
        this.LIZ = map;
    }
}
