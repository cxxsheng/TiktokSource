package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Mw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C364301Mw {

    @SerializedName("convert_params")
    public final List<C549830Lac> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C364301Mw) && Intrinsics.areEqual(this.LIZ, ((C364301Mw) obj).LIZ);
    }

    public final int hashCode() {
        List<C549830Lac> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BatchBuildUrlRequestBody(buildParams=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C364301Mw() {
        this(new ArrayList());
    }

    public C364301Mw(List<C549830Lac> list) {
        this.LIZ = list;
    }
}
