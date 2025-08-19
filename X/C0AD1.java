package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AD1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AD1 {

    @SerializedName("networks")
    public final List<C0CW4> LIZ;

    @SerializedName("need_update")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AD1)) {
            return false;
        }
        C0AD1 c0ad1 = (C0AD1) obj;
        return Intrinsics.areEqual(this.LIZ, c0ad1.LIZ) && this.LIZIZ == c0ad1.LIZIZ;
    }

    public final int hashCode() {
        List<C0CW4> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSocialNetworkCreateGroupInfo(socialNetworkInfo=");
        sb.append(this.LIZ);
        sb.append(", needUpdate=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final List<C0CW4> LIZIZ() {
        return this.LIZ;
    }

    public C0AD1() {
        this(null, true);
    }

    public C0AD1(List<C0CW4> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
