package X;

import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.Marker;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.Polyline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1A1I, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A1I {
    public Marker LIZJ;
    public Marker LIZLLL;
    public LatLng LJ;
    public LatLng LJFF;
    public AMap LJI;
    public final List<Marker> LIZ = new ArrayList();
    public final List<Polyline> LIZIZ = new ArrayList();
    public boolean LJII = true;

    public final void LIZ() {
        AMap aMap = this.LJI;
        MarkerOptions markerOptions = new MarkerOptions();
        markerOptions.position(this.LJ);
        Marker markerAddMarker = aMap.addMarker(markerOptions);
        this.LIZJ = markerAddMarker;
        markerAddMarker.hideInfoWindow();
        this.LIZJ.setVisible(false);
        AMap aMap2 = this.LJI;
        MarkerOptions markerOptions2 = new MarkerOptions();
        markerOptions2.position(this.LJFF);
        Marker markerAddMarker2 = aMap2.addMarker(markerOptions2);
        this.LIZLLL = markerAddMarker2;
        markerAddMarker2.hideInfoWindow();
        this.LIZLLL.setVisible(false);
    }

    public void LIZIZ() {
        Marker marker = this.LIZJ;
        if (marker != null) {
            marker.remove();
        }
        Marker marker2 = this.LIZLLL;
        if (marker2 != null) {
            marker2.remove();
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((Marker) it.next()).remove();
        }
        Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
        while (it2.hasNext()) {
            ((Polyline) it2.next()).remove();
        }
    }
}
