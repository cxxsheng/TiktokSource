package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FfD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399800FfD {

    @SerializedName("stickers")
    public final List<C1DDE> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C399800FfD) && Intrinsics.areEqual(this.LIZ, ((C399800FfD) obj).LIZ);
    }

    public final int hashCode() {
        List<C1DDE> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddAIEmojiRequestBody(stickers=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C399800FfD() {
        this(null);
    }

    public C399800FfD(List<C1DDE> list) {
        this.LIZ = list;
    }
}
