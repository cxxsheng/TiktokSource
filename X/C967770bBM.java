package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.model.GifSmallEmojiInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967770bBM {

    @SerializedName("android_emoji_id")
    public final long LIZ;

    @SerializedName("animate_resource_url")
    public final String LIZIZ;

    @SerializedName("animate_version")
    public final int LIZJ;

    @SerializedName("animate_url_map")
    public final Map<String, GifSmallEmojiInfo> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967770bBM)) {
            return false;
        }
        C967770bBM c967770bBM = (C967770bBM) obj;
        return this.LIZ == c967770bBM.LIZ && Intrinsics.areEqual(this.LIZIZ, c967770bBM.LIZIZ) && this.LIZJ == c967770bBM.LIZJ && Intrinsics.areEqual(this.LIZLLL, c967770bBM.LIZLLL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        Map<String, GifSmallEmojiInfo> map = this.LIZLLL;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimateSmallEmojiResource(smallEmojiId=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", version=");
        sb.append(this.LIZJ);
        sb.append(", map=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, GifSmallEmojiInfo> LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C967770bBM() {
        this(-1L, null, -1, null);
    }

    public C967770bBM(long j, String str, int i, Map<String, GifSmallEmojiInfo> map) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = map;
    }
}
