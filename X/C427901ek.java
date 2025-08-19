package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C427901ek {

    @SerializedName("accounts")
    public final List<C802290VSm> LIZ;

    @SerializedName("base_resp")
    public final C427801ej LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C427901ek)) {
            return false;
        }
        C427901ek c427901ek = (C427901ek) obj;
        return Intrinsics.areEqual(this.LIZ, c427901ek.LIZ) && Intrinsics.areEqual(this.LIZIZ, c427901ek.LIZIZ);
    }

    public final int hashCode() {
        List<C802290VSm> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThirdGameAccountListData(platformBindList=");
        sb.append(this.LIZ);
        sb.append(", baseResp=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C802290VSm> LIZ() {
        return this.LIZ;
    }

    public C427901ek() {
        this(CollectionsKt__CollectionsKt.emptyList(), new C427801ej(null, null, null));
    }

    public C427901ek(List<C802290VSm> list, C427801ej baseResp) {
        Intrinsics.checkNotNullParameter(baseResp, "baseResp");
        this.LIZ = list;
        this.LIZIZ = baseResp;
    }
}
