package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FyE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411590FyE {

    @SerializedName("enable_theme_list")
    public final List<C0VJ5> LIZ;

    @SerializedName("guide_max_count_limit")
    public final int LIZIZ;

    @SerializedName("guide_limit_reset_period")
    public final int LIZJ;

    @SerializedName("theme_reset_period")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C411590FyE)) {
            return false;
        }
        C411590FyE c411590FyE = (C411590FyE) obj;
        return Intrinsics.areEqual(this.LIZ, c411590FyE.LIZ) && this.LIZIZ == c411590FyE.LIZIZ && this.LIZJ == c411590FyE.LIZJ && this.LIZLLL == c411590FyE.LIZLLL;
    }

    public final int hashCode() {
        List<C0VJ5> list = this.LIZ;
        return ((((((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoginThemeData(enableThemeList=");
        sb.append(this.LIZ);
        sb.append(", guideMaxCountLimit=");
        sb.append(this.LIZIZ);
        sb.append(", guideLimitResetPeriod=");
        sb.append(this.LIZJ);
        sb.append(", themeResetPeriod=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0VJ5> LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public C411590FyE() {
        this(null, 6, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE);
    }

    public C411590FyE(List<C0VJ5> list, int i, int i2, int i3) {
        this.LIZ = list;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
