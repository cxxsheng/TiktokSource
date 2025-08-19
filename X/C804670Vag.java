package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804670Vag {

    @SerializedName("default")
    public final C804660Vaf LIZ;

    @SerializedName("custom")
    public final List<C804660Vaf> LIZIZ;

    public final C804660Vaf LIZ() {
        return this.LIZ;
    }

    public final List<C804660Vaf> LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C804670Vag)) {
            return false;
        }
        C804670Vag c804670Vag = (C804670Vag) obj;
        return Intrinsics.areEqual(this.LIZ, c804670Vag.LIZ) && Intrinsics.areEqual(this.LIZIZ, c804670Vag.LIZIZ);
    }

    public final int hashCode() {
        C804660Vaf c804660Vaf = this.LIZ;
        int iHashCode = (c804660Vaf == null ? 0 : c804660Vaf.hashCode()) * 31;
        List<C804660Vaf> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderParamConfigSetting(default=");
        sb.append(this.LIZ);
        sb.append(", custom=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C804670Vag() {
        this(null, null);
    }

    public C804670Vag(C804660Vaf c804660Vaf, List<C804660Vaf> list) {
        this.LIZ = c804660Vaf;
        this.LIZIZ = list;
    }
}
