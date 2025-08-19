package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489790J2o {

    @SerializedName("use_loading_style_v2")
    public final boolean LIZ;

    @SerializedName("default_menu_button_style")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C489790J2o)) {
            return false;
        }
        C489790J2o c489790J2o = (C489790J2o) obj;
        return this.LIZ == c489790J2o.LIZ && Intrinsics.areEqual(this.LIZIZ, c489790J2o.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniGameUIModel(isLoadingViewExpOpen=");
        sb.append(this.LIZ);
        sb.append(", defaultMenuButtonStyle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C489790J2o() {
        this(false, "dark");
    }

    public C489790J2o(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
