package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781610Uea {

    @SerializedName("strategy")
    public final int LIZ;

    @SerializedName("style")
    public final String LIZIZ;

    @SerializedName("widget_enable")
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C781610Uea) {
            return CheckNpe.checkEqual(((C781610Uea) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletAppWidgetGuideStyleV3StrategyConfig:%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C781610Uea() {
        this(0, "rank", true);
    }

    public C781610Uea(int i, String style, boolean z) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = i;
        this.LIZIZ = style;
        this.LIZJ = z;
    }
}
