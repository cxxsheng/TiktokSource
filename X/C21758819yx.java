package X;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.Polyline;
import com.amap.api.maps2d.model.PolylineOptions;
import com.amap.api.services.core.LatLonPoint;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedane.aweme.map.api.data.MapBound;
import com.bytedane.aweme.map.api.mob.MapMobUtil;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19yx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21758819yx {
    public final Context LIZ;
    public final AMap LIZIZ;
    public LatLng LIZJ;
    public LatLng LIZLLL;
    public final List<Polyline> LJ = new ArrayList();
    public MapBound LJFF;

    public static int LIZJ() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#168Ef9");
    }

    public final int LIZLLL() {
        DisplayMetrics displayMetrics;
        Resources resources;
        Context context = this.LIZ;
        if (context != null && (resources = context.getResources()) != null) {
            displayMetrics = resources.getDisplayMetrics();
        } else {
            displayMetrics = null;
        }
        return (int) TypedValue.applyDimension(1, 6.0f, displayMetrics);
    }

    public final int LJ() {
        DisplayMetrics displayMetrics;
        Resources resources;
        Context context = this.LIZ;
        if (context != null && (resources = context.getResources()) != null) {
            displayMetrics = resources.getDisplayMetrics();
        } else {
            displayMetrics = null;
        }
        return (int) TypedValue.applyDimension(1, 3.0f, displayMetrics);
    }

    public final void LJII() {
        if (((ArrayList) this.LJ).isEmpty()) {
            return;
        }
        try {
            Iterator it = ((ArrayList) this.LJ).iterator();
            while (it.hasNext()) {
                ((Polyline) it.next()).remove();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.map.im.ov.gao.rou6", "remfma", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public static List LIZIZ(List shapes) {
        Intrinsics.checkNotNullParameter(shapes, "shapes");
        ArrayList arrayList = new ArrayList();
        Iterator it = shapes.iterator();
        while (it.hasNext()) {
            LatLonPoint latLonPoint = (LatLonPoint) it.next();
            Intrinsics.checkNotNull(latLonPoint);
            arrayList.add(C21758719yw.LIZ(latLonPoint));
        }
        return arrayList;
    }

    public final void LIZ(PolylineOptions polylineOptions) {
        Object objCreateFailure;
        Polyline polylineAddPolyline;
        if (polylineOptions == null) {
            return;
        }
        try {
            AMap aMap = this.LIZIZ;
            if (aMap != null && (polylineAddPolyline = aMap.addPolyline(polylineOptions)) != null) {
                ((ArrayList) this.LJ).add(polylineAddPolyline);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.ov.gao.rou6", "apol2lin1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "addPolyLine");
        }
    }

    public final void LJI(LatLonPoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        if (this.LJFF != null) {
            double latitude = point.getLatitude();
            MapBound mapBound = this.LJFF;
            Intrinsics.checkNotNull(mapBound);
            if (latitude > mapBound.getMaxLat()) {
                MapBound mapBound2 = this.LJFF;
                Intrinsics.checkNotNull(mapBound2);
                mapBound2.setMaxLat(point.getLatitude());
            }
            double latitude2 = point.getLatitude();
            MapBound mapBound3 = this.LJFF;
            Intrinsics.checkNotNull(mapBound3);
            if (latitude2 < mapBound3.getMinLat()) {
                MapBound mapBound4 = this.LJFF;
                Intrinsics.checkNotNull(mapBound4);
                mapBound4.setMinLat(point.getLatitude());
            }
            double longitude = point.getLongitude();
            MapBound mapBound5 = this.LJFF;
            Intrinsics.checkNotNull(mapBound5);
            if (longitude > mapBound5.getMaxLat()) {
                MapBound mapBound6 = this.LJFF;
                Intrinsics.checkNotNull(mapBound6);
                mapBound6.setMaxLng(point.getLongitude());
            }
            double longitude2 = point.getLongitude();
            MapBound mapBound7 = this.LJFF;
            Intrinsics.checkNotNull(mapBound7);
            if (longitude2 < mapBound7.getMinLng()) {
                MapBound mapBound8 = this.LJFF;
                Intrinsics.checkNotNull(mapBound8);
                mapBound8.setMinLng(point.getLongitude());
            }
        }
    }

    public C21758819yx(Context context, AMap aMap) {
        this.LIZ = context;
        this.LIZIZ = aMap;
    }

    public final void LJFF(LatLonPoint endPoint, LatLonPoint startPoint) {
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        if (this.LJFF == null) {
            this.LJFF = new MapBound(0.0d, 0.0d, 0.0d, 0.0d);
        }
        if (startPoint.getLatitude() > endPoint.getLatitude()) {
            MapBound mapBound = this.LJFF;
            Intrinsics.checkNotNull(mapBound);
            mapBound.setMaxLat(startPoint.getLatitude());
            MapBound mapBound2 = this.LJFF;
            Intrinsics.checkNotNull(mapBound2);
            mapBound2.setMinLat(endPoint.getLatitude());
        } else {
            MapBound mapBound3 = this.LJFF;
            Intrinsics.checkNotNull(mapBound3);
            mapBound3.setMaxLat(endPoint.getLatitude());
            MapBound mapBound4 = this.LJFF;
            Intrinsics.checkNotNull(mapBound4);
            mapBound4.setMinLat(startPoint.getLatitude());
        }
        if (startPoint.getLongitude() > endPoint.getLongitude()) {
            MapBound mapBound5 = this.LJFF;
            Intrinsics.checkNotNull(mapBound5);
            mapBound5.setMaxLat(startPoint.getLongitude());
            MapBound mapBound6 = this.LJFF;
            Intrinsics.checkNotNull(mapBound6);
            mapBound6.setMinLng(endPoint.getLongitude());
            return;
        }
        MapBound mapBound7 = this.LJFF;
        Intrinsics.checkNotNull(mapBound7);
        mapBound7.setMaxLat(endPoint.getLongitude());
        MapBound mapBound8 = this.LJFF;
        Intrinsics.checkNotNull(mapBound8);
        mapBound8.setMinLng(startPoint.getLongitude());
    }
}
