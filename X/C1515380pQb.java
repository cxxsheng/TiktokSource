package X;

import com.bytedance.ies.android.base.runtime.depend.IPointDepend;
import com.bytedance.ies.android.base.runtime.depend.PointModel;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0pQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515380pQb extends AbstractC1513890pOC {
    public final String b = "getCurrentLocation";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        PointModel currentPoint;
        IPointDepend iPointDepend = C1544500qBZ.LJIIIZ;
        if (iPointDepend != null && (currentPoint = iPointDepend.getCurrentPoint()) != null) {
            XCoreBridgeMethod.onSuccess$default(this, callback, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("longitude", Double.valueOf(currentPoint.getPx())), TuplesKt.to("latitude", Double.valueOf(currentPoint.getPy()))), null, 4, null);
        } else {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "point null", null, 8, null);
        }
    }
}
