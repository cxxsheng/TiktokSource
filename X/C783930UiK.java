package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UiK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783930UiK {

    @SerializedName("shopping_widget")
    public final C784010UiS LIZ;

    @SerializedName("preload_conf")
    public final C0UXZ LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C783930UiK)) {
            return false;
        }
        C783930UiK c783930UiK = (C783930UiK) obj;
        return Intrinsics.areEqual(this.LIZ, c783930UiK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c783930UiK.LIZIZ);
    }

    public final int hashCode() {
        C784010UiS c784010UiS = this.LIZ;
        int iHashCode = (c784010UiS == null ? 0 : c784010UiS.hashCode()) * 31;
        C0UXZ c0uxz = this.LIZIZ;
        return iHashCode + (c0uxz != null ? c0uxz.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarketingWidgetConfigModel(shoppingWidgetConfigModel=");
        sb.append(this.LIZ);
        sb.append(", preloadConf=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C784010UiS LIZ() {
        return this.LIZ;
    }

    public C783930UiK() {
        this(null, null);
    }

    public C783930UiK(C784010UiS c784010UiS, C0UXZ c0uxz) {
        this.LIZ = c784010UiS;
        this.LIZIZ = c0uxz;
    }
}
