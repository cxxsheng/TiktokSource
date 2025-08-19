package X;

import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iZK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251710iZK implements LocationCallback {
    public final String a;
    public final LocationCallback b;

    @Override // com.ss.android.ugc.aweme.location.LocationCallback
    public final void onLocationSuccess(LocationResult locationResult) {
        LocationCallback locationCallback = this.b;
        if (locationCallback != null) {
            locationCallback.onLocationSuccess(locationResult);
        }
        C1251650iZE.LIZ.LIZ(this.a, null);
    }

    @Override // com.ss.android.ugc.aweme.location.LocationCallback
    public final void onLocationError(LocationException locationException) {
        Intrinsics.checkNotNullParameter(locationException, "locationException");
        LocationCallback locationCallback = this.b;
        if (locationCallback != null) {
            locationCallback.onLocationError(locationException);
        }
        C1251650iZE.LIZ.LIZ(this.a, locationException);
    }

    public C1251710iZK(String certToken, LocationCallback locationCallback) {
        Intrinsics.checkNotNullParameter(certToken, "certToken");
        this.a = certToken;
        this.b = locationCallback;
    }
}
