package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.InteractCardWord;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0308, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0308 {

    @SerializedName("card_req")
    public List<InteractCardWord> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnonymousClass0308) && Intrinsics.areEqual(this.LIZ, ((AnonymousClass0308) obj).LIZ);
    }

    public final int hashCode() {
        List<InteractCardWord> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractCardShowReq(cardWord=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass0308() {
        this(null);
    }

    public AnonymousClass0308(List<InteractCardWord> list) {
        this.LIZ = list;
    }
}
