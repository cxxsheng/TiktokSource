package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G9H, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G9H {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("albums")
    public final C19244910Aq LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G9H)) {
            return false;
        }
        C0G9H c0g9h = (C0G9H) obj;
        return Intrinsics.areEqual(this.LIZ, c0g9h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0g9h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0g9h.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0g9h.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C19244910Aq c19244910Aq = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c19244910Aq == null ? 0 : c19244910Aq.hashCode())) * 31;
        Extra extra = this.LIZLLL;
        return iHashCode3 + (extra != null ? extra.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkyContentResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", section=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Extra LIZ() {
        return this.LIZLLL;
    }

    public final C19244910Aq LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C0G9H() {
        this(null, null, null, null);
    }

    public C0G9H(Integer num, String str, C19244910Aq c19244910Aq, Extra extra) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = c19244910Aq;
        this.LIZLLL = extra;
    }
}
