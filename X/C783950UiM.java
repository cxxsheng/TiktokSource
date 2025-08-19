package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783950UiM {

    @SerializedName("shopping_widget")
    public final C784000UiR LIZ;

    @SerializedName("preload_conf")
    public final C0UXY LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C783950UiM)) {
            return false;
        }
        C783950UiM c783950UiM = (C783950UiM) obj;
        return Intrinsics.areEqual(this.LIZ, c783950UiM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c783950UiM.LIZIZ);
    }

    public final int hashCode() {
        C784000UiR c784000UiR = this.LIZ;
        int iHashCode = (c784000UiR == null ? 0 : c784000UiR.hashCode()) * 31;
        C0UXY c0uxy = this.LIZIZ;
        return iHashCode + (c0uxy != null ? c0uxy.hashCode() : 0);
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

    public C783950UiM() {
        this(null, null);
    }

    public C783950UiM(C784000UiR c784000UiR, C0UXY c0uxy) {
        this.LIZ = c784000UiR;
        this.LIZIZ = c0uxy;
    }
}
