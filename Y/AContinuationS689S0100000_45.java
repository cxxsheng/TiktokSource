package Y;

import bolts.Continuation;
import bolts.Task;
import com.amap.api.services.route.BusPath;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.DrivePath;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.RidePath;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.WalkPath;
import com.amap.api.services.route.WalkRouteResult;
import com.bytedane.aweme.map.api.OnRoutePlannedListener;
import com.bytedane.aweme.map.api.data.RouteData;
import com.bytedane.aweme.map.api.data.RoutePlan;
import com.ss.android.ugc.aweme.map.impl.compat.GDMap2DStrategyImpl;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes41.dex */
public class AContinuationS689S0100000_45 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            default:
                return null;
        }
    }

    public AContinuationS689S0100000_45(GDMap2DStrategyImpl gDMap2DStrategyImpl, int i) {
        this.$t = i;
        this.l0 = gDMap2DStrategyImpl;
    }

    public static final Object then$0(AContinuationS689S0100000_45 aContinuationS689S0100000_45, Task task) {
        WalkPath walkPath;
        int duration;
        List<WalkPath> paths;
        GDMap2DStrategyImpl gDMap2DStrategyImpl = (GDMap2DStrategyImpl) aContinuationS689S0100000_45.l0;
        WalkRouteResult walkRouteResult = (WalkRouteResult) task.getResult();
        if (walkRouteResult != null && (paths = walkRouteResult.getPaths()) != null) {
            walkPath = (WalkPath) CollectionsKt___CollectionsKt.firstOrNull((List) paths);
        } else {
            walkPath = null;
        }
        gDMap2DStrategyImpl.f11175t = walkPath;
        WalkPath walkPath2 = ((GDMap2DStrategyImpl) aContinuationS689S0100000_45.l0).f11175t;
        if (walkPath2 != null) {
            duration = (int) walkPath2.getDuration();
        } else {
            duration = -1;
        }
        OnRoutePlannedListener onRoutePlannedListener = ((GDMap2DStrategyImpl) aContinuationS689S0100000_45.l0).w;
        if (onRoutePlannedListener != null) {
            onRoutePlannedListener.onRoutePlanned(RoutePlan.RouteWalk, duration);
        }
        return new RouteData(RoutePlan.RouteWalk, duration);
    }

    public static final Object then$1(AContinuationS689S0100000_45 aContinuationS689S0100000_45, Task task) {
        DrivePath drivePath;
        int duration;
        List<DrivePath> paths;
        GDMap2DStrategyImpl gDMap2DStrategyImpl = (GDMap2DStrategyImpl) aContinuationS689S0100000_45.l0;
        DriveRouteResult driveRouteResult = (DriveRouteResult) task.getResult();
        if (driveRouteResult != null && (paths = driveRouteResult.getPaths()) != null) {
            drivePath = (DrivePath) CollectionsKt___CollectionsKt.firstOrNull((List) paths);
        } else {
            drivePath = null;
        }
        gDMap2DStrategyImpl.s = drivePath;
        DrivePath drivePath2 = ((GDMap2DStrategyImpl) aContinuationS689S0100000_45.l0).s;
        if (drivePath2 != null) {
            duration = (int) drivePath2.getDuration();
        } else {
            duration = -1;
        }
        OnRoutePlannedListener onRoutePlannedListener = ((GDMap2DStrategyImpl) aContinuationS689S0100000_45.l0).w;
        if (onRoutePlannedListener != null) {
            onRoutePlannedListener.onRoutePlanned(RoutePlan.RouteDrive, duration);
        }
        return new RouteData(RoutePlan.RouteDrive, duration);
    }

    public static final Object then$2(AContinuationS689S0100000_45 aContinuationS689S0100000_45, Task task) {
        BusPath busPath;
        int duration;
        List<BusPath> paths;
        GDMap2DStrategyImpl gDMap2DStrategyImpl = (GDMap2DStrategyImpl) aContinuationS689S0100000_45.l0;
        BusRouteResult busRouteResult = (BusRouteResult) task.getResult();
        if (busRouteResult != null && (paths = busRouteResult.getPaths()) != null) {
            busPath = (BusPath) CollectionsKt___CollectionsKt.firstOrNull((List) paths);
        } else {
            busPath = null;
        }
        gDMap2DStrategyImpl.v = busPath;
        BusPath busPath2 = ((GDMap2DStrategyImpl) aContinuationS689S0100000_45.l0).v;
        if (busPath2 != null) {
            duration = (int) busPath2.getDuration();
        } else {
            duration = -1;
        }
        OnRoutePlannedListener onRoutePlannedListener = ((GDMap2DStrategyImpl) aContinuationS689S0100000_45.l0).w;
        if (onRoutePlannedListener != null) {
            onRoutePlannedListener.onRoutePlanned(RoutePlan.RouteBus, duration);
        }
        return new RouteData(RoutePlan.RouteBus, duration);
    }

    public static final Object then$3(AContinuationS689S0100000_45 aContinuationS689S0100000_45, Task task) {
        RidePath ridePath;
        int duration;
        List<RidePath> paths;
        GDMap2DStrategyImpl gDMap2DStrategyImpl = (GDMap2DStrategyImpl) aContinuationS689S0100000_45.l0;
        RideRouteResult rideRouteResult = (RideRouteResult) task.getResult();
        if (rideRouteResult != null && (paths = rideRouteResult.getPaths()) != null) {
            ridePath = (RidePath) CollectionsKt___CollectionsKt.firstOrNull((List) paths);
        } else {
            ridePath = null;
        }
        gDMap2DStrategyImpl.u = ridePath;
        RidePath ridePath2 = ((GDMap2DStrategyImpl) aContinuationS689S0100000_45.l0).u;
        if (ridePath2 != null) {
            duration = (int) ridePath2.getDuration();
        } else {
            duration = -1;
        }
        OnRoutePlannedListener onRoutePlannedListener = ((GDMap2DStrategyImpl) aContinuationS689S0100000_45.l0).w;
        if (onRoutePlannedListener != null) {
            onRoutePlannedListener.onRoutePlanned(RoutePlan.RouteRide, duration);
        }
        return new RouteData(RoutePlan.RouteRide, duration);
    }
}
