package X;

import com.bytedance.bpea.cert.token.TokenCert;

/* renamed from: X.0c1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000400c1z {
    public static final TokenCert LIZ;
    public static final TokenCert LIZIZ;
    public static final TokenCert LIZJ;
    public static final TokenCert LIZLLL;
    public static final TokenCert LJ;

    static {
        TokenCert.Companion companion = TokenCert.Companion;
        LIZ = companion.with("bpea-nearby_tab_refresh_registe_notification_listener");
        LIZIZ = companion.with("bpea-nearby_tab_location_refresh");
        TokenCert tokenCertWith = companion.with("bpea-nearby_tab_location_refresh_real_time");
        tokenCertWith.auth("sktk");
        LIZJ = tokenCertWith;
        LIZLLL = companion.with("bpea-nearby_location_dialog_try_to_locate");
        LJ = companion.with("bpea-nearby_location_interceptor_get_location_from_cache");
        companion.with("bpea-nearby_life_service_get_loction_from_cache");
    }
}
