package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DDZ {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("feedback_groups")
    public final List<C339700DDh> LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DDZ)) {
            return false;
        }
        C0DDZ c0ddz = (C0DDZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0ddz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ddz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ddz.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C339700DDh> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackBoard(title=");
        sb.append(this.LIZ);
        sb.append(", feedbackGroups=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZJ;
    }

    public final List<C339700DDh> LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C0DDZ() {
        this(null, null, null);
    }

    public C0DDZ(String str, List<C339700DDh> list, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = map;
    }
}
