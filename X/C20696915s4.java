package X;

import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15s4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20696915s4 {
    public static final Map<Integer, TokenCert> LIZ;
    public static final Map<Integer, TokenCert> LIZIZ;

    static {
        UGPermissionsCert uGPermissionsCert = UGPermissionsCert.LIZ;
        uGPermissionsCert.getClass();
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(-1, UGPermissionsCert.LJ), TuplesKt.to(1, UGPermissionsCert.LJIIJ), TuplesKt.to(11, UGPermissionsCert.LJIIL), TuplesKt.to(12, UGPermissionsCert.LJIILL), TuplesKt.to(20, UGPermissionsCert.LJIILLIIL), TuplesKt.to(4, UGPermissionsCert.LJIILJJIL));
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(-1, UGPermissionsCert.LJIIZILJ), TuplesKt.to(11, UGPermissionsCert.LJIJJLI), TuplesKt.to(12, UGPermissionsCert.LJJ), TuplesKt.to(20, UGPermissionsCert.LJIL), TuplesKt.to(1, uGPermissionsCert.getProviderQrcodeCert()));
    }

    public static TokenCert LIZ(Integer num) {
        TokenCert tokenCert = LIZIZ.get(num);
        if (tokenCert == null) {
            UGPermissionsCert.LIZ.getClass();
            return UGPermissionsCert.LJIIZILJ;
        }
        return tokenCert;
    }

    public static TokenCert LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!C1086910eHW.LIZIZ(aweme) && aweme.getAwemeType() != 68) {
            UGPermissionsCert.LIZ.getClass();
            return UGPermissionsCert.LJIILIIL;
        }
        UGPermissionsCert.LIZ.getClass();
        return UGPermissionsCert.LJIIJJI;
    }
}
