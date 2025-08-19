package X;

import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.location.CJLocationService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11SH, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11SH implements CJLocationService {
    public final String a = "CJLocationServiceImpl";

    @Override // com.bytedance.caijing.sdk.infra.base.api.location.CJLocationService
    public final void tryToLocate(String token, String auth, final CJLocationService.LocationCallback locationCallback) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(auth, "auth");
        CJHelper.LIZJ().i(this.a, "tryToLocate begin");
        SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
        TokenCert tokenCertWith = TokenCert.Companion.with(token);
        tokenCertWith.auth(auth);
        instance.tryToLocate(tokenCertWith, new LocationCallback() { // from class: X.11Gn
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                Intrinsics.checkNotNullParameter(locationException, "locationException");
                ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                String str = this.a.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryToLocate: onLocationError, exception=");
                sb.append(locationException);
                aLogServiceLIZJ.e(str, StringBuilderCache.release(sb));
                CJLocationService.LocationCallback locationCallback2 = locationCallback;
                if (locationCallback2 != null) {
                    locationCallback2.onLocateFail(locationException.getCode(), locationException.getDetailMessage());
                }
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                String string;
                if (locationResult != null) {
                    string = locationResult.toString();
                } else {
                    string = null;
                }
                ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                String str = this.a.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryToLocate: onLocationSuccess, ");
                sb.append(string);
                aLogServiceLIZJ.i(str, StringBuilderCache.release(sb));
                CJLocationService.LocationCallback locationCallback2 = locationCallback;
                if (locationCallback2 != null) {
                    locationCallback2.onLocateSuccess(string);
                }
            }
        });
    }
}
