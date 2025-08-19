package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.01d4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C417501d4 {

    @SerializedName("code")
    public int LIZ;

    @SerializedName("desc")
    public String LIZIZ = "";

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameStickerInvisibleCode(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
