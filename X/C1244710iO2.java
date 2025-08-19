package X;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.scene.ScenesDetector;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0iO2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244710iO2 {
    public static final /* synthetic */ int LIZ = 0;

    public static C1244760iO7 LIZ(Cert cert, Function0 function0) {
        int iLIZ;
        String strCertToken = cert.certToken();
        if (strCertToken == null) {
            strCertToken = "";
        }
        C1244730iO4 c1244730iO4 = C1244740iO5.LIZJ;
        if (c1244730iO4 != null && ((c1244730iO4.LIZJ() | C1244740iO5.LIZJ(strCertToken).LJ()) & 1) != 0) {
            return new C1244760iO7(false, "disable fastPass", strCertToken, 0);
        }
        if (C1244740iO5.LJI(strCertToken)) {
            return new C1244760iO7(true, "token was Expired", strCertToken, -6000);
        }
        boolean z = ScenesDetector.LIZ;
        if (!ScenesDetector.LJI()) {
            return new C1244760iO7(true, "Can't read clipboard before  agreed   privacy policy.", strCertToken, -6002);
        }
        boolean z2 = TMEnv.LIZ;
        if (!((Boolean) function0.invoke()).booleanValue()) {
            return new C1244760iO7(true, "Can't read clipboard when clipboard content is empty", strCertToken, -6001);
        }
        if (ScenesDetector.LJII()) {
            long jLIZ = ScenesDetector.LIZ();
            C1244730iO4 c1244730iO42 = C1244740iO5.LIZJ;
            if (c1244730iO42 != null) {
                iLIZ = c1244730iO42.LIZ();
            } else {
                iLIZ = 30000;
            }
            if (jLIZ > iLIZ) {
                return new C1244760iO7(true, "Can't read clipboard in background", strCertToken, -6003);
            }
        }
        return new C1244760iO7(false, "read fastPass check pass", strCertToken, 0);
    }
}
