package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15MZ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15MZ implements LocationCallback {
    public final /* synthetic */ C16BO a;

    public C15MZ(C16BO c16bo) {
        this.a = c16bo;
    }

    @Override // com.ss.android.ugc.aweme.location.LocationCallback
    public final void onLocationSuccess(LocationResult locationResult) {
        LIZ(locationResult, null);
    }

    @Override // com.ss.android.ugc.aweme.location.LocationCallback
    public final void onLocationError(LocationException locationException) {
        Intrinsics.checkNotNullParameter(locationException, "locationException");
        LIZ(null, locationException);
    }

    public final void LIZ(LocationResult locationResult, LocationException locationException) {
        if (locationResult != null && locationResult.isValid()) {
            this.a.LJ(locationResult, 1, null);
            return;
        }
        C16BO c16bo = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exception = ");
        sb.append(locationException);
        sb.append(" | result = ");
        sb.append(locationResult);
        c16bo.LJ(locationResult, 0, StringBuilderCache.release(sb));
    }
}
