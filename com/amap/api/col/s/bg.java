package com.amap.api.col.s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.s.bt;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IRouteSearchV2;
import com.amap.api.services.route.DriveRouteResultV2;
import com.amap.api.services.route.RouteSearchV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes41.dex */
public final class bg implements IRouteSearchV2 {
    public RouteSearchV2.OnRouteSearchListener a;
    public Context b;
    public Handler c;

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final void setRouteSearchListener(RouteSearchV2.OnRouteSearchListener onRouteSearchListener) {
        this.a = onRouteSearchListener;
    }

    public static boolean a(RouteSearchV2.FromAndTo fromAndTo) {
        if (fromAndTo == null || fromAndTo.getFrom() == null || fromAndTo.getTo() == null) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final void calculateDriveRouteAsyn(final RouteSearchV2.DriveRouteQuery driveRouteQuery) {
        try {
            ao.a().a(new Runnable() { // from class: com.amap.api.col.s.bg.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = t.a().obtainMessage();
                    messageObtainMessage.what = 101;
                    messageObtainMessage.arg1 = 101;
                    Bundle bundle = new Bundle();
                    DriveRouteResultV2 driveRouteResultV2CalculateDriveRoute = null;
                    try {
                        try {
                            driveRouteResultV2CalculateDriveRoute = bg.this.calculateDriveRoute(driveRouteQuery);
                            bundle.putInt("errorCode", 1000);
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                        }
                    } finally {
                        messageObtainMessage.obj = bg.this.a;
                        bundle.putParcelable("result", driveRouteResultV2CalculateDriveRoute);
                        messageObtainMessage.setData(bundle);
                        bg.this.c.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            i.a(th, "RouteSearch", "calculateDriveRouteAsyn");
        }
    }

    public bg(Context context) throws AMapException {
        bu buVarA = bt.a(context, h.a(false));
        if (buVarA.a == bt.c.SuccessCode) {
            this.b = context.getApplicationContext();
            this.c = t.a();
        } else {
            String str = buVarA.b;
            throw new AMapException(str, 1, str, buVarA.a.a());
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final DriveRouteResultV2 calculateDriveRoute(RouteSearchV2.DriveRouteQuery driveRouteQuery) throws AMapException, CloneNotSupportedException {
        try {
            r.a(this.b);
            if (driveRouteQuery != null) {
                if (a(driveRouteQuery.getFromAndTo())) {
                    ah.a().a(driveRouteQuery.getPassedByPoints());
                    ah.a().b(driveRouteQuery.getAvoidpolygons());
                    RouteSearchV2.DriveRouteQuery driveRouteQueryM209clone = driveRouteQuery.m209clone();
                    DriveRouteResultV2 driveRouteResultV2B = new n(this.b, driveRouteQueryM209clone).b();
                    if (driveRouteResultV2B != null) {
                        driveRouteResultV2B.setDriveQuery(driveRouteQueryM209clone);
                    }
                    return driveRouteResultV2B;
                }
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (AMapException e) {
            i.a(e, "RouteSearch", "calculateDriveRoute");
            throw e;
        }
    }
}
