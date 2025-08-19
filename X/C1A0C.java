package X;

import com.bytedance.bpea.basics.Cert;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationResult;
import org.json.JSONObject;

/* renamed from: X.1A0C, reason: invalid class name */
/* loaded from: classes41.dex */
public interface C1A0C {
    void LIZ(Cert cert, String str, JSONObject jSONObject);

    void LIZIZ(Cert cert, boolean z, C1251710iZK c1251710iZK, C1014360cOV c1014360cOV);

    boolean LIZJ();

    void LIZLLL(Cert cert, LocationCallback locationCallback);

    LocationResult LJ(Cert cert, boolean z);

    void LJFF(boolean z);

    boolean LJI();

    void LJII();

    void LJIIIIZZ(Cert cert, boolean z);

    void LJIIIZ(Cert cert);

    void LJIIJ(Cert cert, LocationCallback locationCallback, boolean z);

    LocationResult LJIIJJI(Cert cert);

    void stopScanTask();
}
