package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04sm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1279304sm {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("text")
    public final List<String> LIZIZ;

    @SerializedName("button")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1279304sm)) {
            return false;
        }
        C1279304sm c1279304sm = (C1279304sm) obj;
        return Intrinsics.areEqual(this.LIZ, c1279304sm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1279304sm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1279304sm.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECPromotionAskExplainPopInfo(title=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", button=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1279304sm() {
        this(null, null, null);
    }

    public C1279304sm(String str, List<String> list, String str2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
    }
}
