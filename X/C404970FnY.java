package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404970FnY {

    @SerializedName("pitaya_enable")
    public final boolean LIZ;

    @SerializedName("bizcode_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404970FnY)) {
            return false;
        }
        C404970FnY c404970FnY = (C404970FnY) obj;
        return this.LIZ == c404970FnY.LIZ && Intrinsics.areEqual(this.LIZIZ, c404970FnY.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiShelfPreloadModel(pitayaEnable=");
        sb.append(this.LIZ);
        sb.append(", bizcodeList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C404970FnY() {
        this(false, new ArrayList());
    }

    public C404970FnY(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
