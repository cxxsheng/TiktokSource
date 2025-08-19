package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.RouteSearch;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public final class l extends b<RouteSearch.DrivePlanQuery, DriveRoutePlanResult> {
    @Override // com.amap.api.col.s.df
    public final String h() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(h.b());
        sb.append("/etd/driving?");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        StringBuffer stringBuffer = new StringBuffer("key=");
        stringBuffer.append(bk.f(((a) this).e));
        if (((RouteSearch.DrivePlanQuery) ((a) this).b).getFromAndTo() != null) {
            stringBuffer.append("&origin=");
            stringBuffer.append(i.a(((RouteSearch.DrivePlanQuery) ((a) this).b).getFromAndTo().getFrom()));
            if (!q.g(((RouteSearch.DrivePlanQuery) ((a) this).b).getFromAndTo().getStartPoiID())) {
                stringBuffer.append("&originid=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) ((a) this).b).getFromAndTo().getStartPoiID());
            }
            stringBuffer.append("&destination=");
            stringBuffer.append(i.a(((RouteSearch.DrivePlanQuery) ((a) this).b).getFromAndTo().getTo()));
            if (!q.g(((RouteSearch.DrivePlanQuery) ((a) this).b).getFromAndTo().getDestinationPoiID())) {
                stringBuffer.append("&destinationid=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) ((a) this).b).getFromAndTo().getDestinationPoiID());
            }
            if (!q.g(((RouteSearch.DrivePlanQuery) ((a) this).b).getFromAndTo().getOriginType())) {
                stringBuffer.append("&origintype=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) ((a) this).b).getFromAndTo().getOriginType());
            }
            if (!q.g(((RouteSearch.DrivePlanQuery) ((a) this).b).getFromAndTo().getDestinationType())) {
                stringBuffer.append("&destinationtype=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) ((a) this).b).getFromAndTo().getDestinationType());
            }
            if (!q.g(((RouteSearch.DrivePlanQuery) ((a) this).b).getFromAndTo().getPlateProvince())) {
                stringBuffer.append("&province=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) ((a) this).b).getFromAndTo().getPlateProvince());
            }
            if (!q.g(((RouteSearch.DrivePlanQuery) ((a) this).b).getFromAndTo().getPlateNumber())) {
                stringBuffer.append("&number=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) ((a) this).b).getFromAndTo().getPlateNumber());
            }
        }
        if (((RouteSearch.DrivePlanQuery) ((a) this).b).getDestParentPoiID() != null) {
            stringBuffer.append("&parentid=");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((RouteSearch.DrivePlanQuery) ((a) this).b).getDestParentPoiID());
            stringBuffer.append(StringBuilderCache.release(sb));
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(((RouteSearch.DrivePlanQuery) ((a) this).b).getMode());
        stringBuffer.append(StringBuilderCache.release(sb2));
        stringBuffer.append("&cartype=");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(((RouteSearch.DrivePlanQuery) ((a) this).b).getCarType());
        stringBuffer.append(StringBuilderCache.release(sb3));
        stringBuffer.append("&firsttime=");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(((RouteSearch.DrivePlanQuery) ((a) this).b).getFirstTime());
        stringBuffer.append(StringBuilderCache.release(sb4));
        stringBuffer.append("&interval=");
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(((RouteSearch.DrivePlanQuery) ((a) this).b).getInterval());
        stringBuffer.append(StringBuilderCache.release(sb5));
        stringBuffer.append("&count=");
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(((RouteSearch.DrivePlanQuery) ((a) this).b).getCount());
        stringBuffer.append(StringBuilderCache.release(sb6));
        return stringBuffer.toString();
    }

    public static DriveRoutePlanResult c(String str) {
        return q.k(str);
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) {
        return c(str);
    }

    public l(Context context, RouteSearch.DrivePlanQuery drivePlanQuery) {
        super(context, drivePlanQuery);
    }
}
