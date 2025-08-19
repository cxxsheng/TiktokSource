package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Kr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C358601Kr {

    @SerializedName("lottie_resources")
    public final List<C1133030fTu> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C358601Kr) && Intrinsics.areEqual(this.LIZ, ((C358601Kr) obj).LIZ);
    }

    public final int hashCode() {
        List<C1133030fTu> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieResources(lottieResources=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C358601Kr() {
        this(null);
    }

    public C358601Kr(List<C1133030fTu> list) {
        this.LIZ = list;
    }
}
