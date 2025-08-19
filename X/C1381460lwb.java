package X;

import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.location.LocationResult;

/* renamed from: X.0lwb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381460lwb {
    public static final TokenCert LIZ;
    public static LocationResult LIZIZ;
    public static long LIZJ;
    public static boolean LIZLLL;

    static {
        TokenCert.Companion companion = TokenCert.Companion;
        TokenCert tokenCertWith = companion.with("bpea-familiar_face_to_face_getLocationCache");
        LIZ = companion.with("bpea-familiar_face_to_face_tryToLocate");
        LIZIZ = C15MB.LIZ(tokenCertWith);
    }
}
