package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.087A, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087A {

    @SerializedName("affect_hand")
    public int LIZJ;

    @SerializedName("affect_scene")
    public String LIZ = "";

    @SerializedName("affect_vv_index")
    public int LIZIZ = -1;

    @SerializedName("slide_array")
    public float[] LIZLLL = {1.0f, 1.0f, 0.57f, 0.5f};

    public final void LIZJ() {
        this.LIZJ = 1;
    }

    public final float[] LIZ() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        float[] fArr = this.LIZLLL;
        if (fArr == null || fArr.length != 4) {
            return false;
        }
        return true;
    }

    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlideDegreeConfig(affectScene=");
        sb.append(this.LIZ);
        sb.append(", affectVVIndex=");
        sb.append(this.LIZIZ);
        sb.append(", affectHand=");
        sb.append(this.LIZJ);
        sb.append(", slideArray=");
        float[] fArr = this.LIZLLL;
        if (fArr != null) {
            string = Arrays.toString(fArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(String str) {
        this.LIZ = str;
    }

    public final void LJ(int i) {
        this.LIZIZ = i;
    }

    public final void LJFF(float[] fArr) {
        this.LIZLLL = fArr;
    }

    public final boolean LIZIZ(int i, int i2, String eventType) {
        String str;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!StringsKt__StringsJVMKt.equals$default(this.LIZ, "all", false, 2, null) && ((str = this.LIZ) == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) eventType, false, 2, (Object) null))) {
            return false;
        }
        int i3 = this.LIZIZ;
        if (i3 != -1 && i3 != i) {
            return false;
        }
        int i4 = this.LIZJ;
        if (i4 != 0 && i4 != i2) {
            return false;
        }
        return true;
    }
}
