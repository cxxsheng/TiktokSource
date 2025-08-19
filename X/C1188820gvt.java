package X;

import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;

/* renamed from: X.0gvt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1188820gvt {
    public static long LIZ;
    public static final C1188830gvu LIZIZ = new LocationCallback() { // from class: X.0gvu
        @Override // com.ss.android.ugc.aweme.location.LocationCallback
        public final void onLocationSuccess(LocationResult locationResult) {
        }

        @Override // com.ss.android.ugc.aweme.location.LocationCallback
        public final void onLocationError(LocationException locationException) {
            LocationCallback.DefaultImpls.onLocationError(this, locationException);
        }
    };
}
