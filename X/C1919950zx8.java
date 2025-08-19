package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zx8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919950zx8 {

    @SerializedName("background")
    public final C1919990zxC LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<C404810FnI> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919950zx8)) {
            return false;
        }
        C1919950zx8 c1919950zx8 = (C1919950zx8) obj;
        return Intrinsics.areEqual(this.LIZ, c1919950zx8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919950zx8.LIZIZ);
    }

    public final int hashCode() {
        C1919990zxC c1919990zxC = this.LIZ;
        int iHashCode = (c1919990zxC == null ? 0 : c1919990zxC.hashCode()) * 31;
        List<C404810FnI> list = this.LIZIZ;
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

    public final C1919990zxC LIZ() {
        return this.LIZ;
    }

    public final List<C404810FnI> LIZIZ() {
        return this.LIZIZ;
    }

    public C1919950zx8() {
        this(null, CollectionsKt__CollectionsKt.emptyList());
    }

    public C1919950zx8(C1919990zxC c1919990zxC, List<C404810FnI> list) {
        this.LIZ = c1919990zxC;
        this.LIZIZ = list;
    }
}
