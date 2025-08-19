package X;

import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.LatLng;
import com.bytedance.bdp.service.plug.map.model.BdpCameraPosition;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.bdp.service.plug.map.model.BdpMap;

/* renamed from: X.1A1K, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A1K implements AMap.OnCameraChangeListener {
    public final /* synthetic */ C1A1C a;

    public C1A1K(C1A1C c1a1c) {
        this.a = c1a1c;
    }

    @Override // com.amap.api.maps2d.AMap.OnCameraChangeListener
    public final void onCameraChange(CameraPosition cameraPosition) {
        BdpMap.OnCameraChangeListener onCameraChangeListener = this.a.x;
        if (onCameraChangeListener != null) {
            BdpCameraPosition.Builder builder = BdpCameraPosition.Builder.builder();
            builder.bearing(cameraPosition.bearing);
            builder.tilt(cameraPosition.tilt);
            builder.zoom(cameraPosition.zoom);
            LatLng latLng = cameraPosition.target;
            builder.latLng(new BdpLatLng(latLng.latitude, latLng.longitude));
            builder.region(this.a.getRegion());
            onCameraChangeListener.onCameraChange(builder.build());
        }
    }

    @Override // com.amap.api.maps2d.AMap.OnCameraChangeListener
    public final void onCameraChangeFinish(CameraPosition cameraPosition) {
        this.a.q = System.currentTimeMillis();
        BdpMap.OnCameraChangeListener onCameraChangeListener = this.a.x;
        if (onCameraChangeListener != null) {
            BdpCameraPosition.Builder builder = BdpCameraPosition.Builder.builder();
            builder.bearing(cameraPosition.bearing);
            builder.tilt(cameraPosition.tilt);
            builder.zoom(cameraPosition.zoom);
            LatLng latLng = cameraPosition.target;
            builder.latLng(new BdpLatLng(latLng.latitude, latLng.longitude));
            builder.region(this.a.getRegion());
            onCameraChangeListener.onCameraChangeFinish(builder.build());
        }
    }
}
