package Y;

import com.amap.api.services.route.RouteSearch;
import java.util.concurrent.Callable;

/* loaded from: classes41.dex */
public class ACallableS138S0200000_45 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS138S0200000_45 aCallableS138S0200000_45) {
        return ((RouteSearch) aCallableS138S0200000_45.l1).calculateWalkRoute(new RouteSearch.WalkRouteQuery((RouteSearch.FromAndTo) aCallableS138S0200000_45.l0, 0));
    }

    public static final Object call$1(ACallableS138S0200000_45 aCallableS138S0200000_45) {
        return ((RouteSearch) aCallableS138S0200000_45.l1).calculateDriveRoute(new RouteSearch.DriveRouteQuery((RouteSearch.FromAndTo) aCallableS138S0200000_45.l0, 0, null, null, ""));
    }

    public static final Object call$2(ACallableS138S0200000_45 aCallableS138S0200000_45) {
        return ((RouteSearch) aCallableS138S0200000_45.l1).calculateRideRoute(new RouteSearch.RideRouteQuery((RouteSearch.FromAndTo) aCallableS138S0200000_45.l0));
    }

    public ACallableS138S0200000_45(RouteSearch.FromAndTo fromAndTo, RouteSearch routeSearch, int i) {
        this.$t = i;
        this.l0 = fromAndTo;
        this.l1 = routeSearch;
    }
}
