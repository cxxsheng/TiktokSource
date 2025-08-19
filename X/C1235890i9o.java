package X;

import com.bytedance.squirtle.security.route.api.RouteLogType;

/* renamed from: X.0i9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class C1235890i9o {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[RouteLogType.values().length];
        LIZ = iArr;
        RouteLogType routeLogType = RouteLogType.InternalCheckin;
        iArr[routeLogType.ordinal()] = 1;
        RouteLogType routeLogType2 = RouteLogType.InternalCheckout;
        iArr[routeLogType2.ordinal()] = 2;
        RouteLogType routeLogType3 = RouteLogType.External;
        iArr[routeLogType3.ordinal()] = 3;
        RouteLogType routeLogType4 = RouteLogType.Hybrid;
        iArr[routeLogType4.ordinal()] = 4;
        RouteLogType routeLogType5 = RouteLogType.Empty;
        iArr[routeLogType5.ordinal()] = 5;
        int[] iArr2 = new int[RouteLogType.values().length];
        LIZIZ = iArr2;
        iArr2[routeLogType.ordinal()] = 1;
        iArr2[routeLogType2.ordinal()] = 2;
        iArr2[routeLogType3.ordinal()] = 3;
        iArr2[routeLogType4.ordinal()] = 4;
        iArr2[routeLogType5.ordinal()] = 5;
    }
}
