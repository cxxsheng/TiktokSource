package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091360eOh {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("lpp_function_config_scene_list")
    public final String[] LIZIZ;

    @SerializedName("lpp_clean_interaction")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1091360eOh)) {
            return false;
        }
        C1091360eOh c1091360eOh = (C1091360eOh) obj;
        return this.LIZ == c1091360eOh.LIZ && Intrinsics.areEqual(this.LIZIZ, c1091360eOh.LIZIZ) && this.LIZJ == c1091360eOh.LIZJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String[] strArr = this.LIZIZ;
        return ((i + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LPPFunctionConfigDataV2(enable=");
        sb.append(this.LIZ);
        sb.append(", lppFunctionConfigSceneList=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", enableRightMenuCleanMode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final String[] LIZJ() {
        return this.LIZIZ;
    }

    public C1091360eOh() {
        this(false, new String[0], false);
    }

    public C1091360eOh(boolean z, String[] strArr, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = strArr;
        this.LIZJ = z2;
    }
}
