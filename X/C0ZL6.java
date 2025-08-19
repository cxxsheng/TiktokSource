package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZL6, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZL6 {

    @SerializedName("sei_opt")
    public boolean LIZ;

    @SerializedName("overdraw_opt")
    public boolean LIZIZ;

    @SerializedName("setting_value_opt")
    public boolean LIZJ;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RevenueJankOptConfig{");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("seiOpt=");
        sb2.append(this.LIZ);
        sb2.append(',');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("overdrawOpt=");
        sb3.append(this.LIZIZ);
        sb3.append(',');
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("settingValueOpt=");
        sb4.append(this.LIZJ);
        sb.append(StringBuilderCache.release(sb4));
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
