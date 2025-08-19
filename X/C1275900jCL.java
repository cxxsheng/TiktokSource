package X;

import com.bytedance.common.jato.JatoXL;
import com.ss.android.ugc.aweme.gc.GcOptV1AB;

/* renamed from: X.0jCL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275900jCL {
    public static void LIZ(int i) {
        long jLIZ;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    jLIZ = ((C1275910jCM) GcOptV1AB.LIZIZ.getValue()).LIZIZ();
                } else {
                    return;
                }
            } else {
                jLIZ = ((C1275910jCM) GcOptV1AB.LIZIZ.getValue()).LIZJ();
            }
        } else {
            jLIZ = ((C1275910jCM) GcOptV1AB.LIZIZ.getValue()).LIZ();
        }
        if (jLIZ > 0 && jLIZ < 5000) {
            if (jLIZ < 1000) {
                boolean z = C1275880jCJ.LIZ;
                JatoXL.requestBlockGc(1000L);
            } else {
                boolean z2 = C1275880jCJ.LIZ;
                JatoXL.requestBlockGc(jLIZ);
            }
        }
    }
}
