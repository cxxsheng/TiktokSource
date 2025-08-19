package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zx9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919960zx9 {

    @SerializedName("background")
    public final C1920000zxD LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<C404820FnJ> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919960zx9)) {
            return false;
        }
        C1919960zx9 c1919960zx9 = (C1919960zx9) obj;
        return Intrinsics.areEqual(this.LIZ, c1919960zx9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919960zx9.LIZIZ);
    }

    public final int hashCode() {
        C1920000zxD c1920000zxD = this.LIZ;
        int iHashCode = (c1920000zxD == null ? 0 : c1920000zxD.hashCode()) * 31;
        List<C404820FnJ> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NormalUiData(background=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1920000zxD LIZ() {
        return this.LIZ;
    }

    public final List<C404820FnJ> LIZIZ() {
        return this.LIZIZ;
    }

    public C1919960zx9() {
        this(null, CollectionsKt__CollectionsKt.emptyList());
    }

    public C1919960zx9(C1920000zxD c1920000zxD, List<C404820FnJ> list) {
        this.LIZ = c1920000zxD;
        this.LIZIZ = list;
    }
}
