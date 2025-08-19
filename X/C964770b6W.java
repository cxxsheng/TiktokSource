package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964770b6W {

    @SerializedName("type")
    public final Integer LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("route_path")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964770b6W)) {
            return false;
        }
        C964770b6W c964770b6W = (C964770b6W) obj;
        return Intrinsics.areEqual(this.LIZ, c964770b6W.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964770b6W.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964770b6W.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewMomentTutorialButton(type=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", routePath=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C964770b6W() {
        this(null, null, null);
    }

    public C964770b6W(Integer num, String str, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
