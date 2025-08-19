package X;

import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OLC, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OLC {

    @SerializedName("header")
    public final C0OLD LIZ;

    @SerializedName("promotions")
    public final List<ECPromotion> LIZIZ;

    @SerializedName("event_params")
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OLC)) {
            return false;
        }
        C0OLC c0olc = (C0OLC) obj;
        return Intrinsics.areEqual(this.LIZ, c0olc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0olc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0olc.LIZJ);
    }

    public final int hashCode() {
        C0OLD c0old = this.LIZ;
        int iHashCode = (c0old == null ? 0 : c0old.hashCode()) * 31;
        List<ECPromotion> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelatedModule(header=");
        sb.append(this.LIZ);
        sb.append(", promotions=");
        sb.append(this.LIZIZ);
        sb.append(", eventParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZJ;
    }

    public final C0OLD LIZIZ() {
        return this.LIZ;
    }

    public final List<ECPromotion> LIZJ() {
        return this.LIZIZ;
    }

    public C0OLC() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0OLC(C0OLD c0old, List<? extends ECPromotion> list, Map<String, String> map) {
        this.LIZ = c0old;
        this.LIZIZ = list;
        this.LIZJ = map;
    }
}
