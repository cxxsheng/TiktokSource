package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedane.aweme.map.api.data.SimpleLatLng;
import com.bytedane.aweme.map.api.service.CameraChangeListener;
import com.bytedane.aweme.map.api.service.IMapStrategy;
import com.bytedane.aweme.map.api.service.MapLoadedListener;
import com.bytedane.aweme.map.api.strategy.heatmap.HeatMapBridgeConfig;
import com.bytedane.aweme.map.api.strategy.heatmap.IHeatMapBridge;
import com.bytedane.aweme.map.api.strategy.heatmap.IHeatMapFeatureHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dnw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270971Dnw<T> implements IHeatMapBridge<T>, MapLoadedListener, CameraChangeListener {
    public final IMapStrategy LIZ;
    public final HeatMapBridgeConfig LIZIZ;
    public final IHeatMapFeatureHandler<T> LIZJ;
    public float LIZLLL;
    public final Map<C1758720vl5, T> LJ;
    public C1758720vl5 LJFF;
    public C1758720vl5 LJI;
    public long LJII;
    public long LJIIIIZZ;
    public final C1886140z4b LJIIIZ;
    public final TransmitHandler LJIIJ;

    @Override // com.bytedane.aweme.map.api.service.CameraChangeListener
    public final void onMove(SimpleLatLng center) {
        Intrinsics.checkNotNullParameter(center, "center");
    }

    @Override // com.bytedane.aweme.map.api.service.CameraChangeListener
    public final void onZoom(float f) {
    }

    @Override // com.bytedane.aweme.map.api.service.CameraChangeListener
    public final boolean getWithGcj02() {
        return CameraChangeListener.DefaultImpls.getWithGcj02(this);
    }

    @Override // com.bytedane.aweme.map.api.strategy.heatmap.IHeatMapBridge
    public final void clearAllData() {
        ((LinkedHashMap) this.LJ).clear();
        this.LIZJ.onDataClear();
    }

    @Override // com.bytedane.aweme.map.api.service.MapLoadedListener
    public final void onMapLoaded() {
        this.LIZ.setRotateGesturesEnabled(false);
        LIZJ();
        LJ();
    }

    public final void LIZJ() {
        SimpleLatLng cornerLatLng;
        SimpleLatLng cornerLatLng2 = this.LIZ.getCornerLatLng(0);
        if (cornerLatLng2 == null || (cornerLatLng = this.LIZ.getCornerLatLng(3)) == null) {
            return;
        }
        C1758720vl5 c1758720vl5LIZLLL = LIZLLL(cornerLatLng2);
        C1758720vl5 c1758720vl5LIZLLL2 = LIZLLL(cornerLatLng);
        this.LJII = (long) ((c1758720vl5LIZLLL2.LIZIZ - c1758720vl5LIZLLL.LIZIZ) * this.LIZIZ.getTime());
        this.LJIIIIZZ = (long) ((c1758720vl5LIZLLL.LIZ - c1758720vl5LIZLLL2.LIZ) * this.LIZIZ.getTime());
        this.LIZLLL = this.LIZ.getZoom();
        C1758720vl5 c1758720vl5LIZLLL3 = LIZLLL(this.LIZ.getCenter());
        this.LJFF = c1758720vl5LIZLLL3;
        this.LJI = LIZ(c1758720vl5LIZLLL3);
    }

    public final void LJ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C1758720vl5 c1758720vl5 = this.LJI;
        if (c1758720vl5 == null) {
            return;
        }
        if (!this.LJ.containsKey(c1758720vl5)) {
            linkedHashSet.add(this.LJI);
        }
        long j = c1758720vl5.LIZ;
        long j2 = 2;
        long j3 = this.LJIIIIZZ / j2;
        long j4 = j3 + j;
        long j5 = j - j3;
        long j6 = c1758720vl5.LIZIZ;
        long j7 = this.LJII / j2;
        long j8 = j6 - j7;
        long j9 = j6 + j7;
        SimpleLatLng cornerLatLng = this.LIZ.getCornerLatLng(0);
        if (cornerLatLng == null) {
            return;
        }
        C1758720vl5 c1758720vl5LIZLLL = LIZLLL(cornerLatLng);
        SimpleLatLng cornerLatLng2 = this.LIZ.getCornerLatLng(3);
        if (cornerLatLng2 == null) {
            return;
        }
        C1758720vl5 c1758720vl5LIZLLL2 = LIZLLL(cornerLatLng2);
        long j10 = c1758720vl5LIZLLL.LIZIZ - j8;
        long j11 = c1758720vl5LIZLLL2.LIZIZ;
        long j12 = j9 - j11;
        long j13 = j4 - c1758720vl5LIZLLL.LIZ;
        long j14 = j11 - j5;
        long threshold = (long) ((j11 - r2) * this.LIZIZ.getThreshold());
        long threshold2 = (long) ((c1758720vl5LIZLLL.LIZ - c1758720vl5LIZLLL2.LIZ) * this.LIZIZ.getThreshold());
        if (j10 < threshold) {
            linkedHashSet.add(new C1758720vl5(c1758720vl5.LIZ, c1758720vl5.LIZIZ - this.LJII));
        }
        if (j12 < threshold) {
            linkedHashSet.add(new C1758720vl5(c1758720vl5.LIZ, c1758720vl5.LIZIZ + this.LJII));
        }
        if (j13 < threshold2) {
            linkedHashSet.add(new C1758720vl5(c1758720vl5.LIZ + this.LJIIIIZZ, c1758720vl5.LIZIZ));
        }
        if (j14 < threshold2) {
            linkedHashSet.add(new C1758720vl5(c1758720vl5.LIZ - this.LJIIIIZZ, c1758720vl5.LIZIZ));
        }
        if (j10 < threshold && j13 < threshold2) {
            linkedHashSet.add(new C1758720vl5(c1758720vl5.LIZ + this.LJIIIIZZ, c1758720vl5.LIZIZ - this.LJII));
        }
        if (j12 < threshold && j13 < threshold2) {
            linkedHashSet.add(new C1758720vl5(c1758720vl5.LIZ + this.LJIIIIZZ, c1758720vl5.LIZIZ + this.LJII));
        }
        if (j10 < threshold && j14 < threshold2) {
            linkedHashSet.add(new C1758720vl5(c1758720vl5.LIZ - this.LJIIIIZZ, c1758720vl5.LIZIZ - this.LJII));
        }
        if (j12 < threshold && j14 < threshold2) {
            linkedHashSet.add(new C1758720vl5(c1758720vl5.LIZ - this.LJIIIIZZ, c1758720vl5.LIZIZ + this.LJII));
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            final C1758720vl5 c1758720vl52 = (C1758720vl5) it.next();
            if (c1758720vl52 != null && !this.LJ.containsKey(c1758720vl52)) {
                final SimpleLatLng simpleLatLngLIZIZ = LIZIZ(new C1758720vl5(c1758720vl52.LIZ + (this.LJIIIIZZ / j2), c1758720vl52.LIZIZ - (this.LJII / j2)));
                final SimpleLatLng simpleLatLngLIZIZ2 = LIZIZ(new C1758720vl5(c1758720vl52.LIZ - (this.LJIIIIZZ / j2), c1758720vl52.LIZIZ + (this.LJII / j2)));
                C1886140z4b c1886140z4b = this.LJIIIZ;
                Runnable runnable = new Runnable(this) { // from class: X.1Dnx
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ C2270971Dnw<T> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2270971Dnw<T> c2270971Dnw = this.a;
                        final Object data = c2270971Dnw.LIZJ.getData(simpleLatLngLIZIZ, simpleLatLngLIZIZ2, c2270971Dnw.LIZ.getZoom());
                        final C2270971Dnw<T> c2270971Dnw2 = this.a;
                        TransmitHandler transmitHandler = c2270971Dnw2.LJIIJ;
                        final C1758720vl5 c1758720vl53 = c1758720vl52;
                        transmitHandler.post(new Runnable() { // from class: X.1Dny
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c2270971Dnw2.LJ.put(c1758720vl53, data);
                                c2270971Dnw2.LIZJ.onDataReady(data);
                            }
                        });
                    }
                };
                c1886140z4b.getClass();
                c1886140z4b.LIZ.execute(runnable);
            }
        }
    }

    @Override // com.bytedane.aweme.map.api.service.CameraChangeListener
    public final void onMoveFinish(SimpleLatLng center) {
        Intrinsics.checkNotNullParameter(center, "center");
        C1758720vl5 c1758720vl5LIZ = LIZ(LIZLLL(center));
        if (c1758720vl5LIZ == null) {
            return;
        }
        this.LJI = c1758720vl5LIZ;
        LJ();
    }

    @Override // com.bytedane.aweme.map.api.service.CameraChangeListener
    public final void onZoomFinish(float f) {
        if (this.LIZJ.needReloadOnZoom(this.LIZLLL, f)) {
            clearAllData();
            LIZJ();
            LJ();
        }
    }

    public static SimpleLatLng LIZIZ(C1758720vl5 c1758720vl5) {
        double d = 10000000;
        return new SimpleLatLng(new BigDecimal(c1758720vl5.LIZ / d).setScale(7, 4).doubleValue(), new BigDecimal(c1758720vl5.LIZIZ / d).setScale(7, 4).doubleValue());
    }

    public static C1758720vl5 LIZLLL(SimpleLatLng simpleLatLng) {
        double d = 10000000;
        return new C1758720vl5(new BigDecimal(simpleLatLng.lat * d).setScale(0, 4).longValue(), new BigDecimal(simpleLatLng.lng * d).setScale(0, 4).longValue());
    }

    public final C1758720vl5 LIZ(C1758720vl5 c1758720vl5) {
        long j;
        long j2;
        C1758720vl5 c1758720vl52 = this.LJFF;
        if (c1758720vl52 == null) {
            return null;
        }
        long j3 = c1758720vl5.LIZIZ;
        long j4 = c1758720vl52.LIZIZ;
        long j5 = j3 - j4;
        long j6 = this.LJII;
        if (j3 > j4) {
            j = j6;
        } else {
            j = -j6;
        }
        long j7 = 2;
        long j8 = (((int) ((j5 + (j / j7)) / j6)) * j6) + j4;
        long j9 = c1758720vl5.LIZ;
        long j10 = c1758720vl52.LIZ;
        long j11 = j9 - j10;
        long j12 = this.LJIIIIZZ;
        if (j9 > j10) {
            j2 = j12;
        } else {
            j2 = -j12;
        }
        return new C1758720vl5((((int) ((j11 + (j2 / j7)) / j12)) * j12) + j10, j8);
    }

    public C2270971Dnw(IMapStrategy map, HeatMapBridgeConfig config, IHeatMapFeatureHandler<T> featureHandler) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(featureHandler, "featureHandler");
        this.LIZ = map;
        this.LIZIZ = config;
        this.LIZJ = featureHandler;
        this.LIZLLL = 16.0f;
        this.LJ = new LinkedHashMap();
        this.LJII = 1L;
        this.LJIIIIZZ = 1L;
        this.LJIIIZ = new C1886140z4b();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HeatMapBridgeImpl_<init>_handler");
        this.LJIIJ = transmitHandler;
        map.addOnMapLoadedListener(this);
        map.addCameraChangeListener(this);
    }
}
