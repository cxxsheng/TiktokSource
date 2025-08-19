package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C891703Ts {

    @SerializedName("enable_tab_id")
    public final ArrayList<String> LIZ;

    @SerializedName("tab_visible_percentage_threshold")
    public final Float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C891703Ts)) {
            return false;
        }
        C891703Ts c891703Ts = (C891703Ts) obj;
        return Intrinsics.areEqual(this.LIZ, c891703Ts.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c891703Ts.LIZIZ);
    }

    public final int hashCode() {
        ArrayList<String> arrayList = this.LIZ;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        Float f = this.LIZIZ;
        return iHashCode + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisibleTabShowBadgeConfig(enableTabIdList=");
        sb.append(this.LIZ);
        sb.append(", tabVisiblePercentageThreshold=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<String> LIZ() {
        return this.LIZ;
    }

    public final Float LIZIZ() {
        return this.LIZIZ;
    }

    public C891703Ts() {
        this(new ArrayList(), Float.valueOf(0.25f));
    }

    public C891703Ts(ArrayList<String> arrayList, Float f) {
        this.LIZ = arrayList;
        this.LIZIZ = f;
    }
}
