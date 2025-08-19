package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.VisualSearchStructV3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0haY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214030haY {

    @SerializedName("has_vision_search")
    public boolean LIZ;

    @SerializedName("popover_animation")
    public boolean LIZIZ;

    @SerializedName("use_intent")
    public boolean LIZJ;

    @SerializedName("default_text")
    public String LIZLLL;

    @SerializedName("intent_text")
    public C1214050haa LJ;

    @SerializedName("animation_count")
    public int LJFF;

    @SerializedName("animation_time")
    public int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1214030haY)) {
            return false;
        }
        C1214030haY c1214030haY = (C1214030haY) obj;
        return this.LIZ == c1214030haY.LIZ && this.LIZIZ == c1214030haY.LIZIZ && this.LIZJ == c1214030haY.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1214030haY.LIZLLL) && Intrinsics.areEqual(this.LJ, c1214030haY.LJ) && this.LJFF == c1214030haY.LJFF && this.LJI == c1214030haY.LJI;
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1214050haa c1214050haa = this.LJ;
        return ((((iHashCode + (c1214050haa != null ? c1214050haa.hashCode() : 0)) * 31) + this.LJFF) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSearchPureModeStrategy(open=");
        sb.append(this.LIZ);
        sb.append(", enableTextAndAnim=");
        sb.append(this.LIZIZ);
        sb.append(", useIntent=");
        sb.append(this.LIZJ);
        sb.append(", defaultText=");
        sb.append(this.LIZLLL);
        sb.append(", intentText=");
        sb.append(this.LJ);
        sb.append(", animCount=");
        sb.append(this.LJFF);
        sb.append(", animTime=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public C1214030haY() {
        this(false, false, false, null, null, 0, 0);
    }

    public final String LJ(Aweme aweme) {
        VisualSearchStructV3 visualSearchStructV3;
        if (!this.LIZJ) {
            return null;
        }
        if (aweme != null) {
            String desc = aweme.getDesc();
            if (desc != null && (StringsKt__StringsKt.contains$default((CharSequence) desc, (CharSequence) "壁纸", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) desc, (CharSequence) "头像", false, 2, (Object) null))) {
                return "图片";
            }
            if (aweme != null && (visualSearchStructV3 = aweme.visualSearchInfo) != null && visualSearchStructV3.isEcomImg) {
                return "电商";
            }
            return "其他";
        }
        return "其他";
    }

    public final String LIZLLL(Aweme aweme) {
        VisualSearchStructV3 visualSearchStructV3;
        if (!this.LIZJ) {
            return this.LIZLLL;
        }
        if (aweme != null) {
            String desc = aweme.getDesc();
            if (desc != null) {
                if (StringsKt__StringsKt.contains$default((CharSequence) desc, (CharSequence) "壁纸", false, 2, (Object) null)) {
                    C1214050haa c1214050haa = this.LJ;
                    if (c1214050haa == null) {
                        return null;
                    }
                    return c1214050haa.LIZJ();
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) desc, (CharSequence) "头像", false, 2, (Object) null)) {
                    C1214050haa c1214050haa2 = this.LJ;
                    if (c1214050haa2 == null) {
                        return null;
                    }
                    return c1214050haa2.LIZ();
                }
            }
            if (aweme != null && (visualSearchStructV3 = aweme.visualSearchInfo) != null && visualSearchStructV3.isEcomImg) {
                C1214050haa c1214050haa3 = this.LJ;
                if (c1214050haa3 == null) {
                    return null;
                }
                return c1214050haa3.LIZIZ();
            }
        }
        return this.LIZLLL;
    }

    public C1214030haY(boolean z, boolean z2, boolean z3, String str, C1214050haa c1214050haa, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = str;
        this.LJ = c1214050haa;
        this.LJFF = i;
        this.LJI = i2;
    }
}
