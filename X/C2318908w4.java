package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.InteractCardWord;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08w4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2318908w4 {

    @SerializedName("biz_info")
    public String LIZ;

    @SerializedName("word")
    public InteractCardWord LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2318908w4)) {
            return false;
        }
        C2318908w4 c2318908w4 = (C2318908w4) obj;
        return Intrinsics.areEqual(this.LIZ, c2318908w4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2318908w4.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        InteractCardWord interactCardWord = this.LIZIZ;
        return iHashCode + (interactCardWord != null ? interactCardWord.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractCardOperationReq(bizInfo=");
        sb.append(this.LIZ);
        sb.append(", cardWord=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2318908w4() {
        this(null, null);
    }

    public C2318908w4(String str, InteractCardWord interactCardWord) {
        this.LIZ = str;
        this.LIZIZ = interactCardWord;
    }
}
