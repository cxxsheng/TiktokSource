package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C390301Ww {

    @SerializedName("upload_sticker_list")
    public final List<C1739580vGD> LIZ;

    @SerializedName("async_mode")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C390301Ww)) {
            return false;
        }
        C390301Ww c390301Ww = (C390301Ww) obj;
        return Intrinsics.areEqual(this.LIZ, c390301Ww.LIZ) && this.LIZIZ == c390301Ww.LIZIZ;
    }

    public final int hashCode() {
        List<C1739580vGD> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmojiUploadRequestBody(uploadEmojiList=");
        sb.append(this.LIZ);
        sb.append(", asyncMode=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C390301Ww() {
        this(null, false);
    }

    public C390301Ww(List<C1739580vGD> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
