package com.byted.mgl.merge.dep.privacy.location;

import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.location.IPrivacyLocation;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PrivacyLocationImpl implements IPrivacyLocation {
    public static final PrivacyLocationImpl INSTANCE = new PrivacyLocationImpl();

    @Override // com.byted.mgl.merge.service.api.privacy.location.IPrivacyLocation
    public void requestLocationUpdates(LocationManager locationManager, String provider, long j, float f, LocationListener listener, Looper looper, String token) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestLocationUpdates() called with token = ");
        sb.append(token);
        BdpLogger.d("privacy.def.location", StringBuilderCache.release(sb));
        if (locationManager != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_requestLocationUpdates(locationManager, provider, j, f, listener, looper);
        }
    }
}
