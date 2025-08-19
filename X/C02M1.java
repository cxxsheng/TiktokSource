package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02M1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02M1 {

    @SerializedName("apis")
    public List<C02IA> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C02M1) && Intrinsics.areEqual(this.LIZ, ((C02M1) obj).LIZ);
    }

    public final int hashCode() {
        List<C02IA> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotSkyLightConfig(apis=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C02IA> LIZ() {
        return this.LIZ;
    }

    public C02M1() {
        this(null);
    }

    public C02M1(List<C02IA> list) {
        this.LIZ = list;
    }
}
