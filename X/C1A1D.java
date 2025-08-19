package X;

import com.GlobalProxyLancet;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.Marker;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.PolylineOptions;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.route.DrivePath;
import com.amap.api.services.route.DriveStep;
import com.amap.api.services.route.TMC;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1A1D, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A1D extends C1A1I {
    public final DrivePath LJIIIIZZ;
    public final List<LatLonPoint> LJIIIZ;
    public List<TMC> LJIIL;
    public PolylineOptions LJIILIIL;
    public PolylineOptions LJIILJJIL;
    public List<LatLng> LJIIZILJ;
    public final List<Marker> LJIIJ = new ArrayList();
    public final boolean LJIIJJI = true;
    public boolean LJIILL = true;
    public final float LJIILLIIL = 25.0f;

    @Override // X.C1A1I
    public final void LIZIZ() {
        try {
            super.LIZIZ();
            List<Marker> list = this.LJIIJ;
            if (list != null && ((ArrayList) list).size() > 0) {
                for (int i = 0; i < ((ArrayList) this.LJIIJ).size(); i++) {
                    ((Marker) ((ArrayList) this.LJIIJ).get(i)).remove();
                }
                ((ArrayList) this.LJIIJ).clear();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.se.plu1.map1.am.map2.ov.dri", "remfma", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.printStacktrace(th);
        }
    }

    public final LatLngBounds LJFF() {
        LatLngBounds.Builder builder = LatLngBounds.builder();
        LatLng latLng = this.LJ;
        builder.include(new LatLng(latLng.latitude, latLng.longitude));
        LatLng latLng2 = this.LJFF;
        builder.include(new LatLng(latLng2.latitude, latLng2.longitude));
        List<LatLonPoint> list = this.LJIIIZ;
        if (list != null && list.size() > 0) {
            for (int i = 0; i < this.LJIIIZ.size(); i++) {
                builder.include(new LatLng(this.LJIIIZ.get(i).getLatitude(), this.LJIIIZ.get(i).getLongitude()));
            }
        }
        return builder.build();
    }

    public final void LIZLLL() {
        List<LatLonPoint> list = this.LJIIIZ;
        if (list != null && list.size() > 0) {
            for (int i = 0; i < this.LJIIIZ.size(); i++) {
                LatLonPoint latLonPoint = this.LJIIIZ.get(i);
                if (latLonPoint != null) {
                    try {
                        List<Marker> list2 = this.LJIIJ;
                        AMap aMap = this.LJI;
                        MarkerOptions markerOptions = new MarkerOptions();
                        markerOptions.position(new LatLng(latLonPoint.getLatitude(), latLonPoint.getLongitude()));
                        markerOptions.visible(this.LJIIJJI);
                        markerOptions.icon(BitmapDescriptorFactory.fromResource(R.drawable.__res_0x7f0806fd));
                        markerOptions.title("途经点");
                        ((ArrayList) list2).add(aMap.addMarker(markerOptions));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.ov.dri", "addThroughPointMarker", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("addThroughPointMarker error ");
                        sb.append(e.getMessage());
                        BdpLogger.e("DrivingRouteOverlay", StringBuilderCache.release(sb));
                    }
                }
            }
        }
    }

    public final void LJ(List<TMC> list) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (this.LJI != null && list != null && list.size() > 0) {
            this.LJIILJJIL = null;
            PolylineOptions polylineOptions = new PolylineOptions();
            this.LJIILJJIL = polylineOptions;
            polylineOptions.width(this.LJIILLIIL);
            ArrayList arrayList = new ArrayList();
            this.LJIILJJIL.add(this.LJ);
            this.LJIILJJIL.add(C2176591A0g.LIZ(list.get(0).getPolyline().get(0)));
            arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2a90d7")));
            for (int i = 0; i < list.size(); i++) {
                TMC tmc = list.get(i);
                String status = tmc.getStatus();
                if ("畅通".equals(status)) {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -16711936;
                } else if ("缓行".equals(status)) {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -256;
                } else if ("拥堵".equals(status)) {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -65536;
                } else if ("严重拥堵".equals(status)) {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#990033");
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#537edc");
                }
                List<LatLonPoint> polyline = tmc.getPolyline();
                for (int i2 = 1; i2 < polyline.size(); i2++) {
                    this.LJIILJJIL.add(C2176591A0g.LIZ(polyline.get(i2)));
                    arrayList.add(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor));
                }
            }
            this.LJIILJJIL.add(this.LJFF);
            arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2a90d7")));
            this.LJIILJJIL.color(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2a90d7"));
        }
    }

    public final void LIZJ(DriveStep driveStep, LatLng latLng) {
        MarkerOptions markerOptions = new MarkerOptions();
        markerOptions.position(latLng);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("方向:");
        sb.append(driveStep.getAction());
        sb.append("\n道路:");
        sb.append(driveStep.getRoad());
        markerOptions.title(StringBuilderCache.release(sb));
        markerOptions.snippet(driveStep.getInstruction());
        markerOptions.visible(this.LJII);
        markerOptions.anchor(0.5f, 0.5f);
        markerOptions.icon(BitmapDescriptorFactory.fromResource(R.drawable.__res_0x7f0806fb));
        Marker markerAddMarker = this.LJI.addMarker(markerOptions);
        if (markerAddMarker != null) {
            ((ArrayList) this.LIZ).add(markerAddMarker);
        }
    }

    public C1A1D(AMap aMap, DrivePath drivePath, LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
        this.LJI = aMap;
        this.LJIIIIZZ = drivePath;
        this.LJ = C2176591A0g.LIZ(latLonPoint);
        this.LJFF = C2176591A0g.LIZ(latLonPoint2);
        this.LJIIIZ = null;
    }
}
