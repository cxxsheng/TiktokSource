package X;

import com.amap.api.maps2d.model.LatLng;
import com.amap.api.services.core.LatLonPoint;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19yw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21758719yw {
    public static LatLng LIZ(LatLonPoint latLonPoint) {
        Intrinsics.checkNotNullParameter(latLonPoint, "latLonPoint");
        return new LatLng(latLonPoint.getLatitude(), latLonPoint.getLongitude());
    }
}
