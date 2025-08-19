package X;

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bytedance.map.api.IMapService;
import com.bytedance.map.api.MapInitConfig;
import com.bytedance.map.api.listener.MapActionListener;
import com.bytedance.map.api.listener.MarkerActionListener;
import com.bytedance.map.api.model.BDLatLng;
import com.bytedance.map.api.model.BDMarkerOptions;
import com.bytedance.map.api.model.IMarker;
import com.bytedance.map.api.model.IPolygon;
import com.bytedance.map.api.monitor.MapMonitorUtil;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1I7W, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I7W implements MapActionListener, MarkerActionListener {
    public final IMapService a;
    public final C1I7V b;
    public final long c;

    @Override // com.bytedance.map.api.listener.MapActionListener
    public final void onMapClick(BDLatLng bDLatLng) {
    }

    @Override // com.bytedance.map.api.listener.MapActionListener
    public final void onMapLoad() {
    }

    @Override // com.bytedance.map.api.listener.MapActionListener
    public final void onMapMove(BDLatLng bDLatLng) {
    }

    @Override // com.bytedance.map.api.listener.MapActionListener
    public final void onMapZoom(float f) {
    }

    public final BDLatLng LIZIZ() {
        IMapService iMapService = this.a;
        if (iMapService == null) {
            return null;
        }
        return iMapService.getCenter();
    }

    public final int LIZJ() {
        IMapService iMapService = this.a;
        if (iMapService == null) {
            return -1;
        }
        return iMapService.getMapType();
    }

    public final float LIZLLL() {
        IMapService iMapService = this.a;
        if (iMapService == null) {
            return 0.0f;
        }
        return iMapService.getZoom();
    }

    public final void LJ() throws JSONException {
        IMapService iMapService = this.a;
        if (iMapService == null) {
            return;
        }
        iMapService.onDestroy();
        MapMonitorUtil.LIZ("destroy", null, null);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.c;
        JSONObject jSONObject = new JSONObject();
        C920300Zwn.LIZJ(jSONObject, jElapsedRealtime);
        MapMonitorUtil.LIZ("display_total_time", null, jSONObject);
    }

    @Override // com.bytedance.map.api.listener.MapActionListener
    public final void onMapMoveEnd(BDLatLng bDLatLng) {
        MapMonitorUtil.LIZ("user_move_map", null, null);
    }

    @Override // com.bytedance.map.api.listener.MapActionListener
    public final void onMapTouch(MotionEvent motionEvent) {
        C1I7V c1i7v = this.b;
        if (c1i7v != null) {
            c1i7v.onTouchEvent(motionEvent);
        }
    }

    @Override // com.bytedance.map.api.listener.MapActionListener
    public final void onMapZoomEnd(float f) {
        MapMonitorUtil.LIZ("user_zoom_map", null, null);
    }

    public final IMarker LIZ(BDMarkerOptions bDMarkerOptions) {
        IMapService iMapService = this.a;
        if (iMapService == null) {
            return null;
        }
        return iMapService.addMarker(bDMarkerOptions);
    }

    public final Point LJII(BDLatLng bDLatLng) {
        IMapService iMapService = this.a;
        if (iMapService == null) {
            return null;
        }
        return iMapService.transLatLngToPoint(bDLatLng);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2 == (-1)) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        if (((com.bytedance.map.api.model.BDLatLng) ((java.util.ArrayList) r3.LJIILLIIL).get(r2)).LIZJ != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
    
        r3.LIZLLL(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0043, code lost:
    
        return;
     */
    @Override // com.bytedance.map.api.listener.MarkerActionListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMarkerClick(com.bytedance.map.api.model.IMarker r5) {
        /*
            r4 = this;
            r1 = 0
            java.lang.String r0 = "user_tap_annotation"
            com.bytedance.map.api.monitor.MapMonitorUtil.LIZ(r0, r1, r1)
            X.1I7V r3 = r4.b
            if (r3 == 0) goto Le
            monitor-enter(r3)
            if (r5 != 0) goto Lf
            monitor-exit(r3)
        Le:
            return
        Lf:
            r2 = 0
        L10:
            java.util.List<com.bytedance.map.api.model.IMarker> r0 = r3.LJIJ     // Catch: java.lang.Throwable -> L46
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L46
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L46
            r1 = -1
            if (r2 >= r0) goto L44
            java.util.List<com.bytedance.map.api.model.IMarker> r0 = r3.LJIJ     // Catch: java.lang.Throwable -> L46
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L46
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L46
            boolean r0 = r5.equals(r0)     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L2a
            goto L2d
        L2a:
            int r2 = r2 + 1
            goto L10
        L2d:
            if (r2 == r1) goto L44
            java.util.List<com.bytedance.map.api.model.BDLatLng> r0 = r3.LJIILLIIL     // Catch: java.lang.Throwable -> L46
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L46
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L46
            com.bytedance.map.api.model.BDLatLng r0 = (com.bytedance.map.api.model.BDLatLng) r0     // Catch: java.lang.Throwable -> L46
            boolean r0 = r0.LIZJ     // Catch: java.lang.Throwable -> L46
            if (r0 != 0) goto L3f
            monitor-exit(r3)
            return
        L3f:
            r3.LIZLLL(r2)     // Catch: java.lang.Throwable -> L46
            monitor-exit(r3)
            return
        L44:
            monitor-exit(r3)
            return
        L46:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1I7W.onMarkerClick(com.bytedance.map.api.model.IMarker):void");
    }

    public C1I7W(MapInitConfig mapInitConfig) {
        Context context = mapInitConfig.getContext();
        C2270881Dnn c2270881Dnn = new C2270881Dnn(context);
        InterfaceC2270901Dnp interfaceC2270901Dnp = c2270881Dnn.LIZIZ;
        if (interfaceC2270901Dnp != null && !C2270881Dnn.LIZLLL) {
            if (interfaceC2270901Dnp.isPluginNeedUpgrade(c2270881Dnn.LIZJ)) {
                c2270881Dnn.LIZIZ.installPlugin(context, c2270881Dnn.LIZJ, true, new C2270891Dno(c2270881Dnn));
            } else {
                c2270881Dnn.LIZIZ.loadLocalPlugin(context, c2270881Dnn.LIZJ);
                C2270881Dnn.LIZLLL = true;
            }
        }
        int i = mapInitConfig.LIZIZ;
        C14TB c14tb = new C14TB(context);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        c14tb.a = C14TB.LIZ("com.bytedance.gmap_static.GMapStaticServiceImpl");
                    }
                } else {
                    c14tb.a = C14TB.LIZ("com.bytedance.gmap.GMapServiceImpl");
                }
            } else {
                c14tb.a = C14TB.LIZ("com.bytedance.amap.AMapServiceImpl");
            }
        } else {
            c14tb.a = C14TB.LIZ("com.bytedance.amap2d.AMap2DServiceImpl");
        }
        if (c14tb.a == null) {
            c14tb.a = C14TB.LIZ("com.bytedance.gmap.GMapServiceImpl");
        }
        if (c14tb.a == null) {
            c14tb.a = C14TB.LIZ("com.bytedance.amap2d.AMap2DServiceImpl");
        }
        IMapService iMapService = c14tb.a;
        if (iMapService == null || !iMapService.isAvailable(context)) {
            c14tb.a = C14TB.LIZ("com.bytedance.gmap_static.GMapStaticServiceImpl");
        }
        IMapService iMapService2 = c14tb.a;
        this.a = iMapService2;
        this.b = new C1I7V(context, this);
        if (iMapService2 != null) {
            this.c = SystemClock.elapsedRealtime();
            iMapService2.initMap(mapInitConfig);
            iMapService2.addMapActionListener(this);
            iMapService2.addMarkerActionListener(this);
        }
    }

    public final void LJI(IPolygon iPolygon) {
        boolean zIsRotateGesturesEnabled;
        boolean zIsZoomGesturesEnabled;
        boolean zIsScrollGesturesEnabled;
        C1I7V c1i7v = this.b;
        if (c1i7v != null && iPolygon != null && !iPolygon.equals(c1i7v.LJIILL)) {
            c1i7v.LJIIIIZZ(c1i7v.LJIILL);
            c1i7v.LJIILL = iPolygon;
            List<BDLatLng> points = iPolygon.getPoints();
            int size = points.size();
            boolean zIsTiltGesturesEnabled = false;
            int i = 0;
            while (i < size) {
                BDLatLng bDLatLng = points.get(i);
                i++;
                BDLatLng bDLatLngLIZIZ = c1i7v.LIZIZ(bDLatLng, points.get(i % size));
                ((ArrayList) c1i7v.LJIJ).add(c1i7v.LIZ(bDLatLng, LayoutInflater.from(c1i7v.LIZ).inflate(R.layout.__res_0x7f0d23b1, (ViewGroup) null)));
                ((ArrayList) c1i7v.LJIJ).add(c1i7v.LIZ(bDLatLngLIZIZ, c1i7v.LIZJ()));
                ((ArrayList) c1i7v.LJIILLIIL).add(new BDLatLng(bDLatLng, true));
                ((ArrayList) c1i7v.LJIILLIIL).add(new BDLatLng(bDLatLngLIZIZ, false));
            }
            IMapService iMapService = c1i7v.LIZIZ.a;
            if (iMapService == null) {
                zIsRotateGesturesEnabled = false;
            } else {
                zIsRotateGesturesEnabled = iMapService.isRotateGesturesEnabled();
            }
            c1i7v.LIZLLL = zIsRotateGesturesEnabled;
            IMapService iMapService2 = c1i7v.LIZIZ.a;
            if (iMapService2 == null) {
                zIsZoomGesturesEnabled = false;
            } else {
                zIsZoomGesturesEnabled = iMapService2.isZoomGesturesEnabled();
            }
            c1i7v.LJ = zIsZoomGesturesEnabled;
            IMapService iMapService3 = c1i7v.LIZIZ.a;
            if (iMapService3 == null) {
                zIsScrollGesturesEnabled = false;
            } else {
                zIsScrollGesturesEnabled = iMapService3.isScrollGesturesEnabled();
            }
            c1i7v.LJFF = zIsScrollGesturesEnabled;
            IMapService iMapService4 = c1i7v.LIZIZ.a;
            if (iMapService4 != null) {
                zIsTiltGesturesEnabled = iMapService4.isTiltGesturesEnabled();
            }
            c1i7v.LJI = zIsTiltGesturesEnabled;
        }
    }

    public final void LJFF(List<BDLatLng> list, int i, int i2, int i3, int i4, boolean z) {
        IMapService iMapService = this.a;
        if (iMapService == null) {
            return;
        }
        iMapService.setBound(list, i, i2, i3, i4, z);
    }
}
