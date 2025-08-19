package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C371201Pn {

    @SerializedName("card_config")
    public List<C589120Mwt> LIZ;

    @SerializedName("preload_opportunity")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C371201Pn)) {
            return false;
        }
        C371201Pn c371201Pn = (C371201Pn) obj;
        return Intrinsics.areEqual(this.LIZ, c371201Pn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c371201Pn.LIZIZ);
    }

    public final int hashCode() {
        List<C589120Mwt> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreCreateLynxSetting(config=");
        sb.append(this.LIZ);
        sb.append(", loadOpportunity=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C589120Mwt> LIZ() {
        return this.LIZ;
    }

    public C371201Pn() {
        this(null, null);
    }

    public C371201Pn(List<C589120Mwt> list, Integer num) {
        this.LIZ = list;
        this.LIZIZ = num;
    }
}
