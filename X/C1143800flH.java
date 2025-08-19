package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0flH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143800flH {

    @SerializedName("activity_status")
    public boolean LIZ;

    @SerializedName("max_income")
    public long LIZIZ;

    @SerializedName("bubble_style")
    public int LIZLLL;

    @SerializedName("show_lucky_bag_animation")
    public boolean LJ;

    @SerializedName("show_bottom_bubble")
    public String LIZJ = "";

    @SerializedName("show_duration")
    public long LJFF = 6;

    public final void LJI() {
        this.LIZ = false;
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("activity_status=");
        sb2.append(this.LIZ);
        sb2.append(',');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("max_income=");
        sb3.append(this.LIZIZ);
        sb3.append(',');
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("show_bottom_bubble=");
        sb4.append(this.LIZJ);
        sb4.append(',');
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("bubble_style=");
        sb5.append(this.LIZLLL);
        sb5.append(',');
        sb.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("show_lucky_bag_animation=");
        sb6.append(this.LJ);
        sb6.append(',');
        sb.append(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("show_duration+");
        sb7.append(this.LJFF);
        sb.append(StringBuilderCache.release(sb7));
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
