package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UiL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783940UiL {

    @SerializedName("marketing_widget_config")
    public final C783930UiK LIZ;

    @SerializedName("shopping_icon_config")
    public final C783990UiQ LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C783940UiL)) {
            return false;
        }
        C783940UiL c783940UiL = (C783940UiL) obj;
        return Intrinsics.areEqual(this.LIZ, c783940UiL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c783940UiL.LIZIZ);
    }

    public final int hashCode() {
        C783930UiK c783930UiK = this.LIZ;
        int iHashCode = (c783930UiK == null ? 0 : c783930UiK.hashCode()) * 31;
        C783990UiQ c783990UiQ = this.LIZIZ;
        return iHashCode + (c783990UiQ != null ? c783990UiQ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarketingSettingConfigModel(marketingWidgetConfigModel=");
        sb.append(this.LIZ);
        sb.append(", shoppingConfigModel=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C783930UiK LIZ() {
        return this.LIZ;
    }

    public final C783990UiQ LIZIZ() {
        return this.LIZIZ;
    }

    public C783940UiL() {
        this(null, null);
    }

    public C783940UiL(C783930UiK c783930UiK, C783990UiQ c783990UiQ) {
        this.LIZ = c783930UiK;
        this.LIZIZ = c783990UiQ;
    }
}
