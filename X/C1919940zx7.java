package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919940zx7 {

    @SerializedName("background")
    public final List<C1920000zxD> LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<C404820FnJ> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919940zx7)) {
            return false;
        }
        C1919940zx7 c1919940zx7 = (C1919940zx7) obj;
        return Intrinsics.areEqual(this.LIZ, c1919940zx7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919940zx7.LIZIZ);
    }

    public final int hashCode() {
        List<C1920000zxD> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C404820FnJ> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraUiData(background=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1920000zxD> LIZ() {
        return this.LIZ;
    }

    public final List<C404820FnJ> LIZIZ() {
        return this.LIZIZ;
    }

    public C1919940zx7() {
        this(null, null);
    }

    public C1919940zx7(List<C1920000zxD> list, List<C404820FnJ> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
