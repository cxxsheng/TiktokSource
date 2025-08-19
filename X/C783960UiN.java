package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UiN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783960UiN {

    @SerializedName("marketing_widget_config")
    public final C783950UiM LIZ;

    @SerializedName("shopping_icon_config")
    public final C783980UiP LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C783960UiN)) {
            return false;
        }
        C783960UiN c783960UiN = (C783960UiN) obj;
        return Intrinsics.areEqual(this.LIZ, c783960UiN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c783960UiN.LIZIZ);
    }

    public final int hashCode() {
        C783950UiM c783950UiM = this.LIZ;
        int iHashCode = (c783950UiM == null ? 0 : c783950UiM.hashCode()) * 31;
        C783980UiP c783980UiP = this.LIZIZ;
        return iHashCode + (c783980UiP != null ? c783980UiP.hashCode() : 0);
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

    public final C783980UiP LIZ() {
        return this.LIZIZ;
    }

    public C783960UiN() {
        this(null, null);
    }

    public C783960UiN(C783950UiM c783950UiM, C783980UiP c783980UiP) {
        this.LIZ = c783950UiM;
        this.LIZIZ = c783980UiP;
    }
}
