package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;

@ABKey("follow_feed_detect_update")
/* renamed from: X.13js, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20136513js {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final int LIZLLL;

    static {
        int iLIZIZ;
        boolean z;
        boolean z2;
        int iLIZ;
        C20136613jt c20136613jt = (C20136613jt) ABManager.getInstance().getValueSafely(true, "follow_feed_detect_update", 31744, C20136613jt.class, new Object() { // from class: X.13jt

            @SerializedName("plan")
            public int LIZ;

            @SerializedName("manual_detect_interval_time")
            public int LIZIZ = 60000;

            public final int LIZ() {
                return this.LIZIZ;
            }

            public final int LIZIZ() {
                return this.LIZ;
            }
        });
        boolean z3 = false;
        if (c20136613jt != null) {
            iLIZIZ = c20136613jt.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        if (iLIZIZ > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (c20136613jt != null && c20136613jt.LIZIZ() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZIZ = z2;
        if (c20136613jt != null && c20136613jt.LIZIZ() == 2) {
            z3 = true;
        }
        LIZJ = z3;
        if (c20136613jt != null) {
            iLIZ = c20136613jt.LIZ();
        } else {
            iLIZ = 60000;
        }
        LIZLLL = iLIZ;
    }
}
