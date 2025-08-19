package X;

import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GPA, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1GPA {
    public static final /* synthetic */ int LJ = 0;

    @SerializedName("lastShowTimeMs")
    public long LIZ;

    @SerializedName("showCount")
    public long LIZIZ;

    @SerializedName("ext")
    public HashMap<String, String> LIZJ;

    @Expose
    public transient C1GP7 LIZLLL;

    public final void LIZIZ() {
        this.LIZ = System.currentTimeMillis();
        this.LIZIZ++;
        LIZJ();
    }

    public final void LIZJ() {
        String strLIZJ = C0K4F.LIZJ(this);
        if (strLIZJ != null) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            C1GP7 c1gp7 = this.LIZLLL;
            if (c1gp7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("freqModel");
                c1gp7 = null;
            }
            String key = c1gp7.getKey();
            c1754050vdYLJ.getClass();
            if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(strLIZJ)) {
                c1754050vdYLJ.LIZ.storeString(key, strLIZJ);
            }
        }
    }

    public final boolean LIZ() {
        long jLongValue;
        long jLongValue2;
        C1GP7 c1gp7 = this.LIZLLL;
        C1GP7 c1gp72 = null;
        if (c1gp7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("freqModel");
            c1gp7 = null;
        }
        Long lLIZIZ = c1gp7.LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = Long.MAX_VALUE;
        }
        if (jLongValue <= this.LIZIZ) {
            return false;
        }
        C1GP7 c1gp73 = this.LIZLLL;
        if (c1gp73 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("freqModel");
            c1gp73 = null;
        }
        TimeUnit timeUnitLIZJ = c1gp73.LIZJ();
        C1GP7 c1gp74 = this.LIZLLL;
        if (c1gp74 != null) {
            c1gp72 = c1gp74;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("freqModel");
        }
        Long lLIZ = c1gp72.LIZ();
        if (lLIZ != null) {
            jLongValue2 = lLIZ.longValue();
        } else {
            jLongValue2 = 0;
        }
        if (System.currentTimeMillis() - this.LIZ < timeUnitLIZJ.toMillis(jLongValue2)) {
            return false;
        }
        return true;
    }
}
