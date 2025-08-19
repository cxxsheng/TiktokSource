package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wc9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831060Wc9 {

    @SerializedName("collection_type")
    public final int LIZ;

    @SerializedName("card_data")
    public final Aweme LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C831060Wc9)) {
            return false;
        }
        C831060Wc9 c831060Wc9 = (C831060Wc9) obj;
        return this.LIZ == c831060Wc9.LIZ && Intrinsics.areEqual(this.LIZIZ, c831060Wc9.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Aweme aweme = this.LIZIZ;
        return i + (aweme == null ? 0 : aweme.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MyCollectDataBean(dataType=");
        sb.append(this.LIZ);
        sb.append(", cardData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C831060Wc9(int i, Aweme aweme) {
        this.LIZ = i;
        this.LIZIZ = aweme;
    }
}
