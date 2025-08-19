package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zx6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919930zx6 {

    @SerializedName("background")
    public final List<C1919990zxC> LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<C404810FnI> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919930zx6)) {
            return false;
        }
        C1919930zx6 c1919930zx6 = (C1919930zx6) obj;
        return Intrinsics.areEqual(this.LIZ, c1919930zx6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919930zx6.LIZIZ);
    }

    public final int hashCode() {
        List<C1919990zxC> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C404810FnI> list2 = this.LIZIZ;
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

    public final List<C1919990zxC> LIZ() {
        return this.LIZ;
    }

    public final List<C404810FnI> LIZIZ() {
        return this.LIZIZ;
    }

    public C1919930zx6() {
        this(null, null);
    }

    public C1919930zx6(List<C1919990zxC> list, List<C404810FnI> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
