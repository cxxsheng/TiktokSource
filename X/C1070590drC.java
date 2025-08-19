package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

@ABKey("comment_prediction_opt_exp")
/* renamed from: X.0drC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070590drC {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object obj = new Object() { // from class: X.0drD

            @SerializedName("video_threshold")
            public int LIZ = 20000;

            @SerializedName("short_video_interval")
            public int LIZIZ = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

            @SerializedName("long_video_n")
            public int LIZJ = 10;

            @SerializedName("max_predict_times")
            public int LIZLLL;

            public final int LIZ() {
                return this.LIZJ;
            }

            public final int LIZIZ() {
                return this.LIZLLL;
            }

            public final int LIZJ() {
                return this.LIZIZ;
            }

            public final int LIZLLL() {
                return this.LIZ;
            }
        };
        C1070600drD c1070600drD = (C1070600drD) ABManager.getInstance().getValueSafely(true, "comment_prediction_opt_exp", 31744, C1070600drD.class, obj);
        C1070600drD c1070600drD2 = obj;
        if (c1070600drD != null) {
            c1070600drD2 = c1070600drD;
        }
        LIZ = c1070600drD2.LIZLLL();
        LIZIZ = c1070600drD2.LIZJ();
        LIZJ = c1070600drD2.LIZ();
        LIZLLL = c1070600drD2.LIZIZ();
    }
}
