package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedane.aweme.map.api.data.SimpleLatLng;
import com.bytedane.aweme.map.api.service.CameraChangeListener;
import com.bytedane.aweme.map.api.service.IMapStrategy;
import com.bytedane.aweme.map.api.service.MapLoadedListener;
import com.bytedane.aweme.map.api.strategy.tile.ITileBridge;
import com.bytedane.aweme.map.api.strategy.tile.ITileFeatureHandler;
import com.bytedane.aweme.map.api.strategy.tile.TileConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Do0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271011Do0<T> implements ITileBridge<T>, CameraChangeListener, MapLoadedListener {
    public final TileConfig LIZ;
    public final ITileFeatureHandler<T> LIZIZ;
    public final IMapStrategy LIZJ;
    public float LIZLLL;
    public final float LJ;
    public final Map<Integer, Map<C1920290zxg, T>> LJFF;
    public C1920290zxg LJI;
    public C1920290zxg LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public final TransmitHandler LJIIJ;
    public final C1886140z4b LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public volatile boolean LJIILLIIL;

    @Override // com.bytedane.aweme.map.api.service.CameraChangeListener
    public final void onMove(SimpleLatLng center) {
        Intrinsics.checkNotNullParameter(center, "center");
    }

    @Override // com.bytedane.aweme.map.api.service.CameraChangeListener
    public final boolean getWithGcj02() {
        return CameraChangeListener.DefaultImpls.getWithGcj02(this);
    }

    @Override // com.bytedane.aweme.map.api.service.MapLoadedListener
    public final void onMapLoaded() {
        this.LIZJ.setRotateGesturesEnabled(false);
        LIZJ();
        C1920290zxg c1920290zxg = this.LJII;
        Intrinsics.checkNotNull(c1920290zxg);
        LIZLLL(c1920290zxg, null, this.LJIIL);
    }

    @Override // com.bytedane.aweme.map.api.strategy.tile.ITileBridge
    public final void clearAllData() {
        if (this.LIZJ.getZoom() > this.LIZJ.getMaxZoomLevel()) {
            return;
        }
        ((LinkedBlockingQueue) this.LJIIJJI.LIZIZ).clear();
        this.LIZIZ.onDataClear();
        ((LinkedHashMap) this.LJFF).clear();
        this.LJIILLIIL = true;
    }

    public final void LIZJ() {
        SimpleLatLng cornerLatLng;
        SimpleLatLng cornerLatLng2 = this.LIZJ.getCornerLatLng(0);
        if (cornerLatLng2 == null || (cornerLatLng = this.LIZJ.getCornerLatLng(3)) == null) {
            return;
        }
        C1920290zxg c1920290zxgLIZ = C2271001Dnz.LIZ(cornerLatLng2);
        C1920290zxg c1920290zxgLIZ2 = C2271001Dnz.LIZ(cornerLatLng);
        this.LJIIIIZZ = c1920290zxgLIZ2.LIZIZ - c1920290zxgLIZ.LIZIZ;
        this.LJIIIZ = c1920290zxgLIZ.LIZ - c1920290zxgLIZ2.LIZ;
        this.LIZLLL = this.LIZJ.getZoom();
        C1920290zxg c1920290zxgLIZ3 = C2271001Dnz.LIZ(this.LIZJ.getCenter());
        this.LJI = c1920290zxgLIZ3;
        this.LJII = LIZIZ(c1920290zxgLIZ3);
    }

    @Override // com.bytedane.aweme.map.api.strategy.tile.ITileBridge
    public final Set<T> getValidDataSet() {
        Object obj;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C1920290zxg c1920290zxg = this.LJII;
        if (c1920290zxg == null) {
            return linkedHashSet;
        }
        Set<C1920290zxg> setLIZ = LIZ(c1920290zxg, true);
        ArrayList arrayList = new ArrayList();
        for (C1920290zxg c1920290zxg2 : setLIZ) {
            Map map = (Map) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(this.LJIIL));
            if (map != null && map.get(c1920290zxg2) != null) {
                arrayList.add(c1920290zxg2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Map map2 = (Map) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(this.LJIIL));
            if (map2 != null) {
                obj = map2.get(next);
            } else {
                obj = null;
            }
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }

    @Override // com.bytedane.aweme.map.api.strategy.tile.ITileBridge
    public final void setType(int i) {
        this.LJIIL = i;
    }

    @Override // com.bytedane.aweme.map.api.strategy.tile.ITileBridge
    public final void requestData(int i) {
        this.LJIIL = i;
        C1920290zxg c1920290zxg = this.LJII;
        if (c1920290zxg != null) {
            LIZLLL(c1920290zxg, null, i);
        }
    }

    @Override // com.bytedane.aweme.map.api.strategy.tile.ITileBridge
    public final SimpleLatLng getTileCenter(SimpleLatLng point) {
        Intrinsics.checkNotNullParameter(point, "point");
        C1920290zxg c1920290zxgLIZIZ = LIZIZ(C2271001Dnz.LIZ(point));
        Intrinsics.checkNotNull(c1920290zxgLIZIZ);
        return C2271001Dnz.LIZIZ(c1920290zxgLIZIZ);
    }

    @Override // com.bytedane.aweme.map.api.service.CameraChangeListener
    public final void onMoveFinish(SimpleLatLng center) {
        Intrinsics.checkNotNullParameter(center, "center");
        C1920290zxg c1920290zxgLIZIZ = LIZIZ(C2271001Dnz.LIZ(center));
        if (c1920290zxgLIZIZ == null) {
            return;
        }
        LIZLLL(c1920290zxgLIZIZ, this.LJII, this.LJIIL);
        this.LJII = c1920290zxgLIZIZ;
    }

    @Override // com.bytedane.aweme.map.api.service.CameraChangeListener
    public final void onZoom(float f) {
        if (Math.abs(this.LIZLLL - f) >= this.LJ || f < this.LIZ.getMinZoomLevel()) {
            clearAllData();
            this.LJIILIIL = true;
        }
    }

    @Override // com.bytedane.aweme.map.api.service.CameraChangeListener
    public final void onZoomFinish(float f) {
        if (Math.abs(this.LIZLLL - f) >= this.LJ || f < this.LIZ.getMinZoomLevel() || this.LJFF.isEmpty() || this.LJIILIIL) {
            this.LJIILIIL = false;
            clearAllData();
            LIZJ();
            C1920290zxg c1920290zxg = this.LJII;
            Intrinsics.checkNotNull(c1920290zxg);
            LIZLLL(c1920290zxg, null, this.LJIIL);
        }
    }

    public final C1920290zxg LIZIZ(C1920290zxg c1920290zxg) {
        long j;
        long j2;
        C1920290zxg c1920290zxg2 = this.LJI;
        if (c1920290zxg2 == null) {
            return null;
        }
        long j3 = c1920290zxg.LIZIZ;
        Intrinsics.checkNotNull(c1920290zxg2);
        long j4 = j3 - c1920290zxg2.LIZIZ;
        long j5 = c1920290zxg.LIZIZ;
        C1920290zxg c1920290zxg3 = this.LJI;
        Intrinsics.checkNotNull(c1920290zxg3);
        long j6 = c1920290zxg3.LIZIZ;
        long j7 = this.LJIIIIZZ;
        if (j5 > j6) {
            j = j7;
        } else {
            j = -j7;
        }
        long j8 = 2;
        long j9 = ((int) ((j4 + (j / j8)) / j7)) * j7;
        C1920290zxg c1920290zxg4 = this.LJI;
        Intrinsics.checkNotNull(c1920290zxg4);
        long j10 = j9 + c1920290zxg4.LIZIZ;
        long j11 = c1920290zxg.LIZ;
        C1920290zxg c1920290zxg5 = this.LJI;
        Intrinsics.checkNotNull(c1920290zxg5);
        long j12 = j11 - c1920290zxg5.LIZ;
        long j13 = c1920290zxg.LIZ;
        C1920290zxg c1920290zxg6 = this.LJI;
        Intrinsics.checkNotNull(c1920290zxg6);
        long j14 = c1920290zxg6.LIZ;
        long j15 = this.LJIIIZ;
        if (j13 > j14) {
            j2 = j15;
        } else {
            j2 = -j15;
        }
        long j16 = ((int) ((j12 + (j2 / j8)) / j15)) * j15;
        C1920290zxg c1920290zxg7 = this.LJI;
        Intrinsics.checkNotNull(c1920290zxg7);
        return new C1920290zxg(j16 + c1920290zxg7.LIZ, j10);
    }

    @Override // com.bytedane.aweme.map.api.strategy.tile.ITileBridge
    public final T getData(SimpleLatLng point, int i) {
        Intrinsics.checkNotNullParameter(point, "point");
        Map map = (Map) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(i));
        if (map != null) {
            return (T) map.get(C2271001Dnz.LIZ(getTileCenter(point)));
        }
        return null;
    }

    @Override // com.bytedane.aweme.map.api.strategy.tile.ITileBridge
    public final boolean hasData(SimpleLatLng point, int i) {
        Intrinsics.checkNotNullParameter(point, "point");
        Map map = (Map) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(i));
        if (map != null && map.get(C2271001Dnz.LIZ(getTileCenter(point))) != null) {
            return true;
        }
        return false;
    }

    public final Set<C1920290zxg> LIZ(C1920290zxg c1920290zxg, boolean z) {
        if (c1920290zxg == null) {
            return new LinkedHashSet();
        }
        int preloadRadiusX = this.LIZ.getPreloadRadiusX();
        int preloadRadiusY = this.LIZ.getPreloadRadiusY();
        if (z) {
            preloadRadiusX = Math.max(preloadRadiusX, 1);
            preloadRadiusY = Math.max(preloadRadiusY, 1);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = -preloadRadiusY;
        if (i <= preloadRadiusY) {
            while (true) {
                int i2 = -preloadRadiusX;
                if (i2 <= preloadRadiusX) {
                    while (true) {
                        linkedHashSet.add(new C1920290zxg(c1920290zxg.LIZ + (i * this.LJIIIZ), c1920290zxg.LIZIZ + (i2 * this.LJIIIIZZ)));
                        if (i2 == preloadRadiusX) {
                            break;
                        }
                        i2++;
                    }
                }
                if (i == preloadRadiusY) {
                    break;
                }
                i++;
            }
        }
        return linkedHashSet;
    }

    public C2271011Do0(IMapStrategy map, TileConfig mConfig, ITileFeatureHandler mFeatureHandler) {
        Intrinsics.checkNotNullParameter(mConfig, "mConfig");
        Intrinsics.checkNotNullParameter(mFeatureHandler, "mFeatureHandler");
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = mConfig;
        this.LIZIZ = mFeatureHandler;
        this.LIZJ = map;
        this.LIZLLL = 16.0f;
        this.LJ = mConfig.getZoomStep();
        this.LJFF = new LinkedHashMap();
        this.LJIIIIZZ = 1L;
        this.LJIIIZ = 1L;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TileMapBridgeImpl_<init>_handler");
        this.LJIIJ = transmitHandler;
        this.LJIIJJI = new C1886140z4b();
        this.LJIILJJIL = Math.max(1, mConfig.getPreloadRadiusX());
        this.LJIILL = Math.max(1, mConfig.getPreloadRadiusY());
        map.addCameraChangeListener(this);
        map.addOnMapLoadedListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(C1920290zxg c1920290zxg, C1920290zxg c1920290zxg2, final int i) {
        Object obj;
        if (this.LIZLLL >= this.LIZ.getMinZoomLevel()) {
            final C1920290zxg c1920290zxg3 = c1920290zxg;
            if (!Intrinsics.areEqual(c1920290zxg2, c1920290zxg3)) {
                ((LinkedBlockingQueue) this.LJIIJJI.LIZIZ).clear();
                this.LJIILLIIL = false;
                Set<C1920290zxg> setLIZ = LIZ(c1920290zxg2, true);
                ArrayList arrayList = new ArrayList();
                for (C1920290zxg c1920290zxg4 : setLIZ) {
                    Map map = (Map) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(this.LJIIL));
                    if (map != null && map.get(c1920290zxg4) != null) {
                        arrayList.add(c1920290zxg4);
                    }
                }
                Set<C1920290zxg> setLIZ2 = LIZ(c1920290zxg3, true);
                Set<C1920290zxg> setLIZ3 = LIZ(c1920290zxg3, false);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C1920290zxg c1920290zxg5 = (C1920290zxg) it.next();
                    if (!setLIZ2.contains(c1920290zxg5)) {
                        ITileFeatureHandler<T> iTileFeatureHandler = this.LIZIZ;
                        SimpleLatLng simpleLatLngLIZIZ = C2271001Dnz.LIZIZ(c1920290zxg5);
                        Object obj2 = ((LinkedHashMap) this.LJFF).get(Integer.valueOf(i));
                        Intrinsics.checkNotNull(obj2);
                        Object obj3 = ((Map) obj2).get(c1920290zxg5);
                        Intrinsics.checkNotNull(obj3);
                        iTileFeatureHandler.onDataExpired(simpleLatLngLIZIZ, obj3);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (C1920290zxg c1920290zxg6 : setLIZ3) {
                    C1920290zxg c1920290zxg7 = c1920290zxg6;
                    if (!arrayList.contains(c1920290zxg7)) {
                        Map map2 = (Map) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(i));
                        if (map2 != null && map2.containsKey(c1920290zxg7)) {
                            ITileFeatureHandler<T> iTileFeatureHandler2 = this.LIZIZ;
                            SimpleLatLng simpleLatLngLIZIZ2 = C2271001Dnz.LIZIZ(c1920290zxg7);
                            float f = this.LIZLLL;
                            Map map3 = (Map) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(i));
                            if (map3 != null) {
                                obj = map3.get(c1920290zxg7);
                            } else {
                                obj = null;
                            }
                            iTileFeatureHandler2.onDataReady(simpleLatLngLIZIZ2, f, obj, i, Intrinsics.areEqual(c1920290zxg7, c1920290zxg3));
                        } else {
                            arrayList2.add(c1920290zxg6);
                        }
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    final C1920290zxg c1920290zxg8 = (C1920290zxg) it2.next();
                    final float f2 = this.LIZLLL;
                    long j = c1920290zxg8.LIZ;
                    long j2 = 2;
                    long j3 = this.LJIIIZ / j2;
                    long j4 = j3 + j;
                    long j5 = c1920290zxg8.LIZIZ;
                    long j6 = this.LJIIIIZZ / j2;
                    long j7 = j5 - j6;
                    C1920290zxg c1920290zxg9 = new C1920290zxg(j4, j7);
                    long j8 = j - j3;
                    long j9 = j5 + j6;
                    C1920290zxg c1920290zxg10 = new C1920290zxg(j8, j9);
                    final C1920290zxg c1920290zxg11 = new C1920290zxg((j4 + j8) / j2, (j7 + j9) / j2);
                    final SimpleLatLng simpleLatLngLIZIZ3 = C2271001Dnz.LIZIZ(c1920290zxg9);
                    final SimpleLatLng simpleLatLngLIZIZ4 = C2271001Dnz.LIZIZ(c1920290zxg10);
                    C1886140z4b c1886140z4b = this.LJIIJJI;
                    c1920290zxg3 = c1920290zxg3;
                    Runnable runnable = new Runnable(this) { // from class: X.1Do2
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ C2271011Do0<T> a;

                        {
                            this.a = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            final Object data = this.a.LIZIZ.getData(simpleLatLngLIZIZ3, simpleLatLngLIZIZ4, f2, i, Intrinsics.areEqual(c1920290zxg11, c1920290zxg3));
                            final C2271011Do0<T> c2271011Do0 = this.a;
                            TransmitHandler transmitHandler = c2271011Do0.LJIIJ;
                            final float f3 = f2;
                            final int i2 = i;
                            final C1920290zxg c1920290zxg12 = c1920290zxg8;
                            final C1920290zxg c1920290zxg13 = c1920290zxg11;
                            final C1920290zxg c1920290zxg14 = c1920290zxg3;
                            transmitHandler.post(new Runnable() { // from class: X.1Do1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    float f4 = f3;
                                    C2271011Do0<T> c2271011Do02 = c2271011Do0;
                                    if (f4 == c2271011Do02.LIZLLL && c2271011Do02.LJII != null) {
                                        if (c2271011Do02.LJFF.containsKey(Integer.valueOf(i2))) {
                                            Map map4 = (Map) ((LinkedHashMap) c2271011Do0.LJFF).get(Integer.valueOf(i2));
                                            if (map4 != null && map4.containsKey(c1920290zxg12)) {
                                                return;
                                            }
                                        }
                                        if (c2271011Do0.LJIILLIIL) {
                                            return;
                                        }
                                        if (!c2271011Do0.LJFF.containsKey(Integer.valueOf(i2))) {
                                            c2271011Do0.LJFF.put(Integer.valueOf(i2), new LinkedHashMap());
                                        }
                                        Map map5 = (Map) ((LinkedHashMap) c2271011Do0.LJFF).get(Integer.valueOf(i2));
                                        if (map5 != null) {
                                            map5.put(c1920290zxg13, data);
                                        }
                                        long j10 = c1920290zxg13.LIZ;
                                        C1920290zxg c1920290zxg15 = c2271011Do0.LJII;
                                        Intrinsics.checkNotNull(c1920290zxg15);
                                        long jAbs = Math.abs(j10 - c1920290zxg15.LIZ);
                                        C2271011Do0<T> c2271011Do03 = c2271011Do0;
                                        if (jAbs > c2271011Do03.LJIIIZ * c2271011Do03.LJIILL) {
                                            return;
                                        }
                                        long j11 = c1920290zxg13.LIZIZ;
                                        C1920290zxg c1920290zxg16 = c2271011Do03.LJII;
                                        Intrinsics.checkNotNull(c1920290zxg16);
                                        long jAbs2 = Math.abs(j11 - c1920290zxg16.LIZIZ);
                                        C2271011Do0<T> c2271011Do04 = c2271011Do0;
                                        if (jAbs2 > c2271011Do04.LJIIIIZZ * c2271011Do04.LJIILJJIL) {
                                            return;
                                        }
                                        c2271011Do04.LIZIZ.onDataReady(C2271001Dnz.LIZIZ(c1920290zxg13), c2271011Do0.LIZLLL, data, i2, Intrinsics.areEqual(c1920290zxg13, c1920290zxg14));
                                    }
                                }
                            });
                        }
                    };
                    c1886140z4b.getClass();
                    c1886140z4b.LIZ.execute(runnable);
                }
            }
        }
    }

    @Override // com.bytedane.aweme.map.api.strategy.tile.ITileBridge
    public final boolean isDataValid(SimpleLatLng center, float f, T t2, int i) {
        Intrinsics.checkNotNullParameter(center, "center");
        C1920290zxg c1920290zxgLIZ = C2271001Dnz.LIZ(center);
        long j = c1920290zxgLIZ.LIZ;
        C1920290zxg c1920290zxg = this.LJII;
        Intrinsics.checkNotNull(c1920290zxg);
        if (Math.abs(j - c1920290zxg.LIZ) <= this.LJIIIZ * this.LJIILL) {
            long j2 = c1920290zxgLIZ.LIZIZ;
            C1920290zxg c1920290zxg2 = this.LJII;
            Intrinsics.checkNotNull(c1920290zxg2);
            if (Math.abs(j2 - c1920290zxg2.LIZIZ) <= this.LJIIIIZZ * this.LJIILJJIL && f == this.LIZLLL && this.LJFF.containsKey(Integer.valueOf(i))) {
                Object obj = ((LinkedHashMap) this.LJFF).get(Integer.valueOf(i));
                Intrinsics.checkNotNull(obj);
                return Intrinsics.areEqual(((Map) obj).get(c1920290zxgLIZ), t2);
            }
        }
        return false;
    }
}
