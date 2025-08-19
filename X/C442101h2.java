package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01h2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C442101h2 {

    @SerializedName("enter_from")
    public final String LIZ;

    @SerializedName("enter_method_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C442101h2)) {
            return false;
        }
        C442101h2 c442101h2 = (C442101h2) obj;
        return Intrinsics.areEqual(this.LIZ, c442101h2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c442101h2.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiFullPageSettingConfig(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", enterMethodList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C442101h2() {
        this(null, new ArrayList());
    }

    public C442101h2(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
