package X;

import com.bytedance.android.ec.host.api.location.ECLocation;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.callback.LocationSubmitNotification;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16EC, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16EC implements LocationSubmitNotification {
    @Override // com.bytedance.bdlocation.callback.LocationSubmitNotification
    public final void onSubmitListener(BDLocation location) {
        Intrinsics.checkNotNullParameter(location, "location");
        new ECLocation(location.getLatitude(), location.getLongitude());
        throw null;
    }
}
