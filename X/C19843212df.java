package X;

import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12df, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19843212df {
    public static final TokenCert LIZ = TokenCert.Companion.with("bpea-bpea-poi_quick_request_location_permission");
    public static boolean LIZIZ;

    public static void LIZ() {
        SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-poi_detail_page_try_locate_after_user_granted");
        tokenCertWith.auth("wwac");
        instance.tryToLocate(tokenCertWith, new LocationCallback() { // from class: X.11Go
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                Intrinsics.checkNotNullParameter(locationException, "locationException");
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
            }
        });
    }
}
