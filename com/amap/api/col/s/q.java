package com.amap.api.col.s;

import android.text.TextUtils;
import com.amap.api.services.busline.BusLineItem;
import com.amap.api.services.busline.BusStationItem;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.core.SuggestionCity;
import com.amap.api.services.district.DistrictItem;
import com.amap.api.services.geocoder.AoiItem;
import com.amap.api.services.geocoder.BusinessArea;
import com.amap.api.services.geocoder.GeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeRoad;
import com.amap.api.services.geocoder.StreetNumber;
import com.amap.api.services.help.Tip;
import com.amap.api.services.poisearch.IndoorData;
import com.amap.api.services.poisearch.Photo;
import com.amap.api.services.poisearch.PoiItemExtension;
import com.amap.api.services.poisearch.SubPoiItem;
import com.amap.api.services.road.Crossroad;
import com.amap.api.services.route.BusPath;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.BusStep;
import com.amap.api.services.route.ChargeStationInfo;
import com.amap.api.services.route.Cost;
import com.amap.api.services.route.DistanceItem;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.District;
import com.amap.api.services.route.Doorway;
import com.amap.api.services.route.DrivePath;
import com.amap.api.services.route.DrivePathV2;
import com.amap.api.services.route.DrivePlanPath;
import com.amap.api.services.route.DrivePlanStep;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.DriveRouteResultV2;
import com.amap.api.services.route.DriveStep;
import com.amap.api.services.route.DriveStepV2;
import com.amap.api.services.route.ElecConsumeInfo;
import com.amap.api.services.route.Navi;
import com.amap.api.services.route.Path;
import com.amap.api.services.route.Railway;
import com.amap.api.services.route.RailwaySpace;
import com.amap.api.services.route.RailwayStationItem;
import com.amap.api.services.route.RidePath;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RideStep;
import com.amap.api.services.route.RouteBusLineItem;
import com.amap.api.services.route.RouteBusWalkItem;
import com.amap.api.services.route.RouteRailwayItem;
import com.amap.api.services.route.RouteSearchCity;
import com.amap.api.services.route.TMC;
import com.amap.api.services.route.TaxiItem;
import com.amap.api.services.route.TimeInfo;
import com.amap.api.services.route.TimeInfosElement;
import com.amap.api.services.route.TruckPath;
import com.amap.api.services.route.TruckRouteRestult;
import com.amap.api.services.route.TruckStep;
import com.amap.api.services.route.WalkPath;
import com.amap.api.services.route.WalkRouteResult;
import com.amap.api.services.route.WalkStep;
import com.amap.api.services.routepoisearch.RoutePOIItem;
import com.amap.api.services.weather.LocalDayWeatherForecast;
import com.amap.api.services.weather.LocalWeatherForecast;
import com.amap.api.services.weather.LocalWeatherLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class q {
    public static String[] a = {"010", "021", "022", "023", "1852", "1853"};

    /* JADX WARN: Removed duplicated region for block: B:18:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList<com.amap.api.services.nearby.NearbyInfo> a(org.json.JSONObject r14, boolean r15) throws java.lang.NumberFormatException {
        /*
            java.lang.String r0 = "datas"
            org.json.JSONArray r13 = r14.optJSONArray(r0)
            if (r13 == 0) goto L80
            int r0 = r13.length()
            if (r0 == 0) goto L80
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            int r11 = r13.length()
            r14 = 0
            r10 = 0
        L19:
            if (r10 >= r11) goto L7f
            org.json.JSONObject r2 = r13.optJSONObject(r10)
            java.lang.String r0 = "userid"
            java.lang.String r9 = a(r2, r0)
            java.lang.String r0 = "location"
            java.lang.String r1 = a(r2, r0)
            if (r1 == 0) goto L7a
            java.lang.String r0 = ","
            java.lang.String[] r3 = r1.split(r0)
            int r1 = r3.length
            r0 = 2
            if (r1 != r0) goto L7a
            r0 = r3[r14]
            double r6 = r(r0)
            r0 = 1
            r0 = r3[r0]
            double r4 = r(r0)
        L44:
            java.lang.String r0 = "distance"
            java.lang.String r1 = a(r2, r0)
            java.lang.String r0 = "updatetime"
            java.lang.String r0 = a(r2, r0)
            long r2 = s(r0)
            int r8 = p(r1)
            com.amap.api.services.core.LatLonPoint r1 = new com.amap.api.services.core.LatLonPoint
            r1.<init>(r4, r6)
            com.amap.api.services.nearby.NearbyInfo r0 = new com.amap.api.services.nearby.NearbyInfo
            r0.<init>()
            r0.setUserID(r9)
            r0.setTimeStamp(r2)
            r0.setPoint(r1)
            if (r15 == 0) goto L76
            r0.setDrivingDistance(r8)
        L70:
            r12.add(r0)
            int r10 = r10 + 1
            goto L19
        L76:
            r0.setDistance(r8)
            goto L70
        L7a:
            r6 = 0
            r4 = 0
            goto L44
        L7f:
            return r12
        L80:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.s.q.a(org.json.JSONObject, boolean):java.util.ArrayList");
    }

    public static ArrayList<SuggestionCity> a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<SuggestionCity> arrayList = new ArrayList<>();
        if (!jSONObject.has("cities") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("cities")) == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(new SuggestionCity(a(jSONObjectOptJSONObject, "name"), a(jSONObjectOptJSONObject, "citycode"), a(jSONObjectOptJSONObject, "adcode"), p(a(jSONObjectOptJSONObject, "num"))));
            }
        }
        return arrayList;
    }

    public static void a(JSONObject jSONObject, RegeocodeAddress regeocodeAddress) {
        regeocodeAddress.setCountry(a(jSONObject, "country"));
        regeocodeAddress.setCountryCode(a(jSONObject, "countrycode"));
        regeocodeAddress.setProvince(a(jSONObject, "province"));
        regeocodeAddress.setCity(a(jSONObject, "city"));
        regeocodeAddress.setCityCode(a(jSONObject, "citycode"));
        regeocodeAddress.setAdCode(a(jSONObject, "adcode"));
        regeocodeAddress.setDistrict(a(jSONObject, "district"));
        regeocodeAddress.setTownship(a(jSONObject, "township"));
        regeocodeAddress.setNeighborhood(a(jSONObject.optJSONObject("neighborhood"), "name"));
        regeocodeAddress.setBuilding(a(jSONObject.optJSONObject("building"), "name"));
        StreetNumber streetNumber = new StreetNumber();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("streetNumber");
        streetNumber.setStreet(a(jSONObjectOptJSONObject, "street"));
        streetNumber.setNumber(a(jSONObjectOptJSONObject, "number"));
        streetNumber.setLatLonPoint(c(jSONObjectOptJSONObject, "location"));
        streetNumber.setDirection(a(jSONObjectOptJSONObject, "direction"));
        streetNumber.setDistance(q(a(jSONObjectOptJSONObject, "distance")));
        regeocodeAddress.setStreetNumber(streetNumber);
        regeocodeAddress.setBusinessAreas(p(jSONObject));
        regeocodeAddress.setTowncode(a(jSONObject, "towncode"));
        a(regeocodeAddress);
    }

    public static void a(RegeocodeAddress regeocodeAddress) {
        if ((regeocodeAddress.getCity() == null || regeocodeAddress.getCity().length() <= 0) && l(regeocodeAddress.getCityCode())) {
            regeocodeAddress.setCity(regeocodeAddress.getProvince());
        }
    }

    public static BusRouteResult a(String str) throws AMapException {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("route")) {
                return null;
            }
            BusRouteResult busRouteResult = new BusRouteResult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("route");
            if (jSONObjectOptJSONObject == null) {
                return busRouteResult;
            }
            busRouteResult.setStartPos(c(jSONObjectOptJSONObject, "origin"));
            busRouteResult.setTargetPos(c(jSONObjectOptJSONObject, "destination"));
            busRouteResult.setTaxiCost(q(a(jSONObjectOptJSONObject, "taxi_cost")));
            if (!jSONObjectOptJSONObject.has("transits") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("transits")) == null) {
                return busRouteResult;
            }
            busRouteResult.setPaths(a(jSONArrayOptJSONArray));
            return busRouteResult;
        } catch (JSONException unused) {
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static List<BusPath> a(JSONArray jSONArray) {
        BusStep busStepQ;
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            BusPath busPath = new BusPath();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                busPath.setCost(q(a(jSONObjectOptJSONObject, "cost")));
                busPath.setDuration(s(a(jSONObjectOptJSONObject, "duration")));
                busPath.setNightBus(t(a(jSONObjectOptJSONObject, "nightflag")));
                busPath.setWalkDistance(q(a(jSONObjectOptJSONObject, "walking_distance")));
                busPath.setDistance(q(a(jSONObjectOptJSONObject, "distance")));
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("segments");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    float distance = 0.0f;
                    float distance2 = 0.0f;
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                        if (jSONObjectOptJSONObject2 != null && (busStepQ = q(jSONObjectOptJSONObject2)) != null) {
                            arrayList2.add(busStepQ);
                            if (busStepQ.getWalk() != null) {
                                distance2 += busStepQ.getWalk().getDistance();
                            }
                            if (busStepQ.getBusLines() != null && busStepQ.getBusLines().size() > 0) {
                                distance += busStepQ.getBusLines().get(0).getDistance();
                            }
                        }
                    }
                    busPath.setSteps(arrayList2);
                    busPath.setBusDistance(distance);
                    busPath.setWalkDistance(distance2);
                    arrayList.add(busPath);
                }
            }
        }
        return arrayList;
    }

    public static void a(Cost cost, JSONObject jSONObject) throws AMapException {
        try {
            cost.setTolls(q(a(jSONObject, "tolls")));
            cost.setTollDistance(q(a(jSONObject, "toll_distance")));
            cost.setTollRoad(a(jSONObject, "toll_road"));
            cost.setDuration(q(a(jSONObject, "duration")));
            cost.setTrafficLights(p(a(jSONObject, "traffic_lights")));
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseCostDetail");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static void a(PoiItem poiItem, JSONObject jSONObject) {
        List<Photo> listH = H(jSONObject.optJSONObject("deep_info"));
        if (listH.size() == 0) {
            listH = H(jSONObject);
        }
        poiItem.setPhotos(listH);
    }

    public static boolean g(String str) {
        if (str != null && !str.equals("")) {
            return false;
        }
        return true;
    }

    public static RailwaySpace D(JSONObject jSONObject) {
        return new RailwaySpace(a(jSONObject, "code"), q(a(jSONObject, "cost")));
    }

    public static ArrayList<String> b(JSONObject jSONObject) {
        ArrayList<String> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("keywords");
        if (jSONArrayOptJSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            arrayList.add(jSONArrayOptJSONArray.optString(i));
        }
        return arrayList;
    }

    public static ArrayList<LatLonPoint> m(String str) {
        ArrayList<LatLonPoint> arrayList = new ArrayList<>();
        for (String str2 : str.split(";")) {
            arrayList.add(n(str2));
        }
        return arrayList;
    }

    public static boolean o(String str) {
        if (str != null && !str.equals("") && !str.equals("0")) {
            return false;
        }
        return true;
    }

    public static Doorway t(JSONObject jSONObject) {
        Doorway doorway = new Doorway();
        doorway.setName(a(jSONObject, "name"));
        doorway.setLatLonPoint(c(jSONObject, "location"));
        return doorway;
    }

    public static List<RailwayStationItem> A(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("via_stops")) == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(z(jSONObjectOptJSONObject));
            }
        }
        return arrayList;
    }

    public static List<Railway> B(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("alters")) == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                Railway railway = new Railway();
                railway.setID(a(jSONObjectOptJSONObject, "id"));
                railway.setName(a(jSONObjectOptJSONObject, "name"));
                arrayList.add(railway);
            }
        }
        return arrayList;
    }

    public static List<RailwaySpace> C(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("spaces")) == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(D(jSONObjectOptJSONObject));
            }
        }
        return arrayList;
    }

    public static Navi G(JSONObject jSONObject) throws AMapException {
        try {
            Navi navi = new Navi();
            navi.setAction(a(jSONObject, "action"));
            navi.setAssistantAction(a(jSONObject, "assistant_action"));
            return navi;
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseNavi");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static List<Photo> H(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || !jSONObject.has("photos")) {
            return arrayList;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("photos");
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            Photo photo = new Photo();
            photo.setTitle(a(jSONObjectOptJSONObject, MiPushMessage.KEY_TITLE));
            photo.setUrl(a(jSONObjectOptJSONObject, "url"));
            arrayList.add(photo);
        }
        return arrayList;
    }

    public static RoutePOIItem I(JSONObject jSONObject) {
        RoutePOIItem routePOIItem = new RoutePOIItem();
        routePOIItem.setID(a(jSONObject, "id"));
        routePOIItem.setTitle(a(jSONObject, "name"));
        routePOIItem.setPoint(c(jSONObject, "location"));
        routePOIItem.setDistance(q(a(jSONObject, "distance")));
        routePOIItem.setDuration(q(a(jSONObject, "duration")));
        return routePOIItem;
    }

    public static boolean l(String str) {
        if (str != null && str.length() > 0) {
            for (String str2 : a) {
                if (str.trim().equals(str2.trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static LatLonPoint n(String str) throws NumberFormatException {
        if (str == null || str.equals("") || str.equals("[]")) {
            return null;
        }
        String[] strArrSplit = str.split(",| ");
        if (strArrSplit.length != 2) {
            return null;
        }
        return new LatLonPoint(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0]));
    }

    public static int p(String str) throws NumberFormatException {
        int i = 0;
        if (str != null && !str.equals("") && !str.equals("[]")) {
            try {
                i = Integer.parseInt(str);
                return i;
            } catch (NumberFormatException e) {
                i.a(e, "JSONHelper", "str2int");
            }
        }
        return i;
    }

    public static float q(String str) throws NumberFormatException {
        float f = 0.0f;
        if (str != null && !str.equals("") && !str.equals("[]")) {
            try {
                f = Float.parseFloat(str);
                return f;
            } catch (NumberFormatException e) {
                i.a(e, "JSONHelper", "str2float");
            }
        }
        return f;
    }

    public static double r(String str) throws NumberFormatException {
        double d = 0.0d;
        if (str != null && !str.equals("") && !str.equals("[]")) {
            try {
                d = Double.parseDouble(str);
                return d;
            } catch (NumberFormatException e) {
                i.a(e, "JSONHelper", "str2float");
            }
        }
        return d;
    }

    public static long s(String str) throws NumberFormatException {
        long j = 0;
        if (str != null && !str.equals("") && !str.equals("[]")) {
            try {
                j = Long.parseLong(str);
                return j;
            } catch (NumberFormatException e) {
                i.a(e, "JSONHelper", "str2long");
            }
        }
        return j;
    }

    public static boolean t(String str) {
        if (str == null || str.equals("") || str.equals("[]") || str.equals("0") || !str.equals(ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }

    public static List<BusStationItem> w(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("via_stops")) == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(x(jSONObjectOptJSONObject));
            }
        }
        return arrayList;
    }

    public static BusStationItem x(JSONObject jSONObject) {
        BusStationItem busStationItem = new BusStationItem();
        busStationItem.setBusStationName(a(jSONObject, "name"));
        busStationItem.setBusStationId(a(jSONObject, "id"));
        busStationItem.setLatLonPoint(c(jSONObject, "location"));
        return busStationItem;
    }

    public static TaxiItem E(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        TaxiItem taxiItem = new TaxiItem();
        taxiItem.setOrigin(c(jSONObject, "origin"));
        taxiItem.setDestination(c(jSONObject, "destination"));
        taxiItem.setDistance(q(a(jSONObject, "distance")));
        taxiItem.setDuration(q(a(jSONObject, "duration")));
        taxiItem.setSname(a(jSONObject, "sname"));
        taxiItem.setTname(a(jSONObject, "tname"));
        return taxiItem;
    }

    public static ElecConsumeInfo F(JSONObject jSONObject) throws AMapException {
        try {
            ElecConsumeInfo elecConsumeInfo = new ElecConsumeInfo();
            elecConsumeInfo.setRunOutPoint(c(jSONObject, "runout_point"));
            elecConsumeInfo.setRunOutStepIndex(b(jSONObject, "runout_step_index"));
            elecConsumeInfo.setConsumeEnergy(b(jSONObject, "consume_energy"));
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("left_energy");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
                }
            }
            elecConsumeInfo.setLeftEnergy(arrayList);
            return elecConsumeInfo;
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseElecConsumeInfo");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static ArrayList<PoiItem> c(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<PoiItem> arrayList = new ArrayList<>();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("pois")) != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(d(jSONObjectOptJSONObject));
                }
            }
        }
        return arrayList;
    }

    public static List<RouteSearchCity> d(JSONArray jSONArray) throws AMapException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                RouteSearchCity routeSearchCity = new RouteSearchCity();
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    routeSearchCity.setSearchCityName(a(jSONObjectOptJSONObject, "name"));
                    routeSearchCity.setSearchCitycode(a(jSONObjectOptJSONObject, "citycode"));
                    routeSearchCity.setSearchCityhAdCode(a(jSONObjectOptJSONObject, "adcode"));
                    a(routeSearchCity, jSONObjectOptJSONObject);
                    arrayList.add(routeSearchCity);
                }
            } catch (JSONException e) {
                i.a(e, "JSONHelper", "parseCrossCity");
                throw new AMapException("协议解析错误 - ProtocolException");
            }
        }
        return arrayList;
    }

    public static ArrayList<BusStationItem> e(JSONObject jSONObject) {
        ArrayList<BusStationItem> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("busstops");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(k(jSONObjectOptJSONObject));
                }
            }
        }
        return arrayList;
    }

    public static ArrayList<BusLineItem> f(JSONObject jSONObject) {
        ArrayList<BusLineItem> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buslines");
        if (jSONArrayOptJSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(n(jSONObjectOptJSONObject));
            }
        }
        return arrayList;
    }

    public static ArrayList<RoutePOIItem> i(JSONObject jSONObject) {
        ArrayList<RoutePOIItem> arrayList = new ArrayList<>();
        Object objOpt = jSONObject.opt("pois");
        if (objOpt instanceof JSONArray) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pois");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(I(jSONObjectOptJSONObject));
                    }
                }
            } else {
                return arrayList;
            }
        } else if (objOpt instanceof JSONObject) {
            arrayList.add(I(((JSONObject) objOpt).optJSONObject("poi")));
        }
        return arrayList;
    }

    public static SubPoiItem j(JSONObject jSONObject) {
        SubPoiItem subPoiItem = new SubPoiItem(a(jSONObject, "id"), c(jSONObject, "location"), a(jSONObject, "name"), a(jSONObject, "address"));
        subPoiItem.setSubName(a(jSONObject, "sname"));
        subPoiItem.setSubTypeDes(a(jSONObject, "subtype"));
        if (jSONObject.has("distance")) {
            String strA = a(jSONObject, "distance");
            if (!g(strA)) {
                try {
                    subPoiItem.setDistance((int) Float.parseFloat(strA));
                    return subPoiItem;
                } catch (NumberFormatException e) {
                    i.a(e, "JSONHelper", "parseSubPoiItem");
                    return subPoiItem;
                } catch (Exception e2) {
                    i.a(e2, "JSONHelper", "parseSubPoiItem");
                }
            }
        }
        return subPoiItem;
    }

    public static BusStationItem k(JSONObject jSONObject) {
        BusStationItem busStationItemL = l(jSONObject);
        busStationItemL.setAdCode(a(jSONObject, "adcode"));
        busStationItemL.setCityCode(a(jSONObject, "citycode"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buslines");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray == null) {
            busStationItemL.setBusLineItems(arrayList);
            return busStationItemL;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(m(jSONObjectOptJSONObject));
            }
        }
        busStationItemL.setBusLineItems(arrayList);
        return busStationItemL;
    }

    public static BusStationItem l(JSONObject jSONObject) {
        BusStationItem busStationItem = new BusStationItem();
        busStationItem.setBusStationId(a(jSONObject, "id"));
        busStationItem.setLatLonPoint(c(jSONObject, "location"));
        busStationItem.setBusStationName(a(jSONObject, "name"));
        return busStationItem;
    }

    public static BusLineItem m(JSONObject jSONObject) {
        BusLineItem busLineItem = new BusLineItem();
        busLineItem.setBusLineId(a(jSONObject, "id"));
        busLineItem.setBusLineType(a(jSONObject, "type"));
        busLineItem.setBusLineName(a(jSONObject, "name"));
        busLineItem.setDirectionsCoordinates(d(jSONObject, "polyline"));
        busLineItem.setCityCode(a(jSONObject, "citycode"));
        busLineItem.setOriginatingStation(a(jSONObject, "start_stop"));
        busLineItem.setTerminalStation(a(jSONObject, "end_stop"));
        return busLineItem;
    }

    public static DistrictItem o(JSONObject jSONObject) {
        String strOptString;
        DistrictItem districtItem = new DistrictItem();
        districtItem.setCitycode(a(jSONObject, "citycode"));
        districtItem.setAdcode(a(jSONObject, "adcode"));
        districtItem.setName(a(jSONObject, "name"));
        districtItem.setLevel(a(jSONObject, "level"));
        districtItem.setCenter(c(jSONObject, "center"));
        if (jSONObject.has("polyline") && (strOptString = jSONObject.optString("polyline")) != null && strOptString.length() > 0) {
            districtItem.setDistrictBoundary(strOptString.split("\\|"));
        }
        a(jSONObject.optJSONArray("districts"), new ArrayList(), districtItem);
        return districtItem;
    }

    public static List<BusinessArea> p(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("businessAreas");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                BusinessArea businessArea = new BusinessArea();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    businessArea.setCenterPoint(c(jSONObjectOptJSONObject, "location"));
                    businessArea.setName(a(jSONObjectOptJSONObject, "name"));
                    arrayList.add(businessArea);
                }
            }
        }
        return arrayList;
    }

    public static RouteBusWalkItem r(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null) {
            return null;
        }
        RouteBusWalkItem routeBusWalkItem = new RouteBusWalkItem();
        routeBusWalkItem.setOrigin(c(jSONObject, "origin"));
        routeBusWalkItem.setDestination(c(jSONObject, "destination"));
        routeBusWalkItem.setDistance(q(a(jSONObject, "distance")));
        routeBusWalkItem.setDuration(s(a(jSONObject, "duration")));
        if (!jSONObject.has("steps") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("steps")) == null) {
            return routeBusWalkItem;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(u(jSONObjectOptJSONObject));
            }
        }
        routeBusWalkItem.setSteps(arrayList);
        a(routeBusWalkItem, arrayList);
        return routeBusWalkItem;
    }

    public static List<RouteBusLineItem> s(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("buslines")) == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(v(jSONObjectOptJSONObject));
            }
        }
        return arrayList;
    }

    public static WalkStep u(JSONObject jSONObject) {
        WalkStep walkStep = new WalkStep();
        walkStep.setInstruction(a(jSONObject, "instruction"));
        walkStep.setOrientation(a(jSONObject, "orientation"));
        walkStep.setRoad(a(jSONObject, "road"));
        walkStep.setDistance(q(a(jSONObject, "distance")));
        walkStep.setDuration(q(a(jSONObject, "duration")));
        walkStep.setPolyline(d(jSONObject, "polyline"));
        walkStep.setAction(a(jSONObject, "action"));
        walkStep.setAssistantAction(a(jSONObject, "assistant_action"));
        return walkStep;
    }

    public static RouteRailwayItem y(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("id") || !jSONObject.has("name")) {
            return null;
        }
        RouteRailwayItem routeRailwayItem = new RouteRailwayItem();
        routeRailwayItem.setID(a(jSONObject, "id"));
        routeRailwayItem.setName(a(jSONObject, "name"));
        routeRailwayItem.setTime(a(jSONObject, "time"));
        routeRailwayItem.setTrip(a(jSONObject, "trip"));
        routeRailwayItem.setDistance(q(a(jSONObject, "distance")));
        routeRailwayItem.setType(a(jSONObject, "type"));
        routeRailwayItem.setDeparturestop(z(jSONObject.optJSONObject("departure_stop")));
        routeRailwayItem.setArrivalstop(z(jSONObject.optJSONObject("arrival_stop")));
        routeRailwayItem.setViastops(A(jSONObject));
        routeRailwayItem.setAlters(B(jSONObject));
        routeRailwayItem.setSpaces(C(jSONObject));
        return routeRailwayItem;
    }

    public static RailwayStationItem z(JSONObject jSONObject) {
        RailwayStationItem railwayStationItem = new RailwayStationItem();
        railwayStationItem.setID(a(jSONObject, "id"));
        railwayStationItem.setName(a(jSONObject, "name"));
        railwayStationItem.setLocation(c(jSONObject, "location"));
        railwayStationItem.setAdcode(a(jSONObject, "adcode"));
        railwayStationItem.setTime(a(jSONObject, "time"));
        railwayStationItem.setisStart(t(a(jSONObject, "start")));
        railwayStationItem.setisEnd(t(a(jSONObject, "end")));
        railwayStationItem.setWait(q(a(jSONObject, "wait")));
        return railwayStationItem;
    }

    public static RidePath J(JSONObject jSONObject) throws AMapException {
        RidePath ridePath = new RidePath();
        if (jSONObject == null) {
            return null;
        }
        try {
            ridePath.setDistance(q(a(jSONObject, "distance")));
            ridePath.setDuration(s(a(jSONObject, "duration")));
            if (jSONObject.has("steps")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("steps");
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray == null) {
                    return null;
                }
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    RideStep rideStep = new RideStep();
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        rideStep.setInstruction(a(jSONObjectOptJSONObject, "instruction"));
                        rideStep.setOrientation(a(jSONObjectOptJSONObject, "orientation"));
                        rideStep.setRoad(a(jSONObjectOptJSONObject, "road"));
                        rideStep.setDistance(q(a(jSONObjectOptJSONObject, "distance")));
                        rideStep.setDuration(q(a(jSONObjectOptJSONObject, "duration")));
                        rideStep.setPolyline(d(jSONObjectOptJSONObject, "polyline"));
                        rideStep.setAction(a(jSONObjectOptJSONObject, "action"));
                        rideStep.setAssistantAction(a(jSONObjectOptJSONObject, "assistant_action"));
                        arrayList.add(rideStep);
                    }
                }
                ridePath.setSteps(arrayList);
                d(ridePath, arrayList);
            }
            return ridePath;
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseRidePath");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static List<ChargeStationInfo> b(JSONArray jSONArray) throws AMapException {
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                ChargeStationInfo chargeStationInfo = new ChargeStationInfo();
                chargeStationInfo.setName(a(jSONObject, "name"));
                chargeStationInfo.setPoiId(a(jSONObject, "poiid"));
                chargeStationInfo.setBrandName(a(jSONObject, "brand_name"));
                chargeStationInfo.setShowPoint(c(jSONObject, "show_point"));
                chargeStationInfo.setProjectivePoint(c(jSONObject, "projective_point"));
                chargeStationInfo.setMaxPower(b(jSONObject, "max_power"));
                chargeStationInfo.setChargePercent(b(jSONObject, "charge_percent"));
                chargeStationInfo.setChargeTime(b(jSONObject, "charge_time"));
                chargeStationInfo.setRemainingCapacity(b(jSONObject, "remaining_capacity"));
                chargeStationInfo.setVoltage(b(jSONObject, "voltage"));
                chargeStationInfo.setAmperage(b(jSONObject, "amperage"));
                chargeStationInfo.setStepIndex(b(jSONObject, "step_index"));
                arrayList.add(chargeStationInfo);
            }
            return arrayList;
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseChargeStationInfo");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static LocalWeatherLive e(String str) throws AMapException {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("lives")) {
                return null;
            }
            LocalWeatherLive localWeatherLive = new LocalWeatherLive();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("lives");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                return localWeatherLive;
            }
            localWeatherLive.setAdCode(a(jSONObjectOptJSONObject, "adcode"));
            localWeatherLive.setProvince(a(jSONObjectOptJSONObject, "province"));
            localWeatherLive.setCity(a(jSONObjectOptJSONObject, "city"));
            localWeatherLive.setWeather(a(jSONObjectOptJSONObject, "weather"));
            localWeatherLive.setTemperature(a(jSONObjectOptJSONObject, "temperature"));
            localWeatherLive.setWindDirection(a(jSONObjectOptJSONObject, "winddirection"));
            localWeatherLive.setWindPower(a(jSONObjectOptJSONObject, "windpower"));
            localWeatherLive.setHumidity(a(jSONObjectOptJSONObject, "humidity"));
            localWeatherLive.setReportTime(a(jSONObjectOptJSONObject, "reporttime"));
            return localWeatherLive;
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "WeatherForecastResult");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static LocalWeatherForecast f(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("forecasts")) {
                return null;
            }
            LocalWeatherForecast localWeatherForecast = new LocalWeatherForecast();
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "forecasts");
            if (jSONArray != null && jSONArray.length() > 0) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(0);
                if (jSONObjectOptJSONObject == null) {
                    return localWeatherForecast;
                }
                localWeatherForecast.setCity(a(jSONObjectOptJSONObject, "city"));
                localWeatherForecast.setAdCode(a(jSONObjectOptJSONObject, "adcode"));
                localWeatherForecast.setProvince(a(jSONObjectOptJSONObject, "province"));
                localWeatherForecast.setReportTime(a(jSONObjectOptJSONObject, "reporttime"));
                if (!jSONObjectOptJSONObject.has("casts")) {
                    return localWeatherForecast;
                }
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("casts");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    localWeatherForecast.setWeatherForecast(arrayList);
                    return localWeatherForecast;
                }
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    LocalDayWeatherForecast localDayWeatherForecast = new LocalDayWeatherForecast();
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject2 != null) {
                        localDayWeatherForecast.setDate(a(jSONObjectOptJSONObject2, "date"));
                        localDayWeatherForecast.setWeek(a(jSONObjectOptJSONObject2, "week"));
                        localDayWeatherForecast.setDayWeather(a(jSONObjectOptJSONObject2, "dayweather"));
                        localDayWeatherForecast.setNightWeather(a(jSONObjectOptJSONObject2, "nightweather"));
                        localDayWeatherForecast.setDayTemp(a(jSONObjectOptJSONObject2, "daytemp"));
                        localDayWeatherForecast.setNightTemp(a(jSONObjectOptJSONObject2, "nighttemp"));
                        localDayWeatherForecast.setDayWindDirection(a(jSONObjectOptJSONObject2, "daywind"));
                        localDayWeatherForecast.setNightWindDirection(a(jSONObjectOptJSONObject2, "nightwind"));
                        localDayWeatherForecast.setDayWindPower(a(jSONObjectOptJSONObject2, "daypower"));
                        localDayWeatherForecast.setNightWindPower(a(jSONObjectOptJSONObject2, "nightpower"));
                        arrayList.add(localDayWeatherForecast);
                    }
                }
                localWeatherForecast.setWeatherForecast(arrayList);
                return localWeatherForecast;
            }
            return localWeatherForecast;
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "WeatherForecastResult");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static ArrayList<GeocodeAddress> g(JSONObject jSONObject) {
        ArrayList<GeocodeAddress> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("geocodes");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    GeocodeAddress geocodeAddress = new GeocodeAddress();
                    geocodeAddress.setFormatAddress(a(jSONObjectOptJSONObject, "formatted_address"));
                    geocodeAddress.setProvince(a(jSONObjectOptJSONObject, "province"));
                    geocodeAddress.setCity(a(jSONObjectOptJSONObject, "city"));
                    geocodeAddress.setDistrict(a(jSONObjectOptJSONObject, "district"));
                    geocodeAddress.setTownship(a(jSONObjectOptJSONObject, "township"));
                    geocodeAddress.setNeighborhood(a(jSONObjectOptJSONObject.optJSONObject("neighborhood"), "name"));
                    geocodeAddress.setBuilding(a(jSONObjectOptJSONObject.optJSONObject("building"), "name"));
                    geocodeAddress.setAdcode(a(jSONObjectOptJSONObject, "adcode"));
                    geocodeAddress.setLatLonPoint(c(jSONObjectOptJSONObject, "location"));
                    geocodeAddress.setLevel(a(jSONObjectOptJSONObject, "level"));
                    geocodeAddress.setCountry(a(jSONObjectOptJSONObject, "country"));
                    geocodeAddress.setPostcode(a(jSONObjectOptJSONObject, "postcode"));
                    arrayList.add(geocodeAddress);
                }
            }
        }
        return arrayList;
    }

    public static RideRouteResult h(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("data")) {
                return null;
            }
            RideRouteResult rideRouteResult = new RideRouteResult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            rideRouteResult.setStartPos(c(jSONObjectOptJSONObject, "origin"));
            rideRouteResult.setTargetPos(c(jSONObjectOptJSONObject, "destination"));
            ArrayList arrayList = new ArrayList();
            Object objOpt = jSONObjectOptJSONObject.opt("paths");
            if (objOpt == null) {
                rideRouteResult.setPaths(arrayList);
                return rideRouteResult;
            }
            if (objOpt instanceof JSONArray) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths");
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    RidePath ridePathJ = J(jSONArrayOptJSONArray.optJSONObject(i));
                    if (ridePathJ != null) {
                        arrayList.add(ridePathJ);
                    }
                }
            } else if (objOpt instanceof JSONObject) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("paths");
                if (!jSONObjectOptJSONObject2.has(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) {
                    rideRouteResult.setPaths(arrayList);
                    return rideRouteResult;
                }
                RidePath ridePathJ2 = J(jSONObjectOptJSONObject2.optJSONObject(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH));
                if (ridePathJ2 != null) {
                    arrayList.add(ridePathJ2);
                }
            }
            rideRouteResult.setPaths(arrayList);
            return rideRouteResult;
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseRideRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static DistanceResult i(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("results")) {
                return null;
            }
            DistanceResult distanceResult = new DistanceResult();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("results");
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                DistanceItem distanceItem = new DistanceItem();
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                distanceItem.setOriginId(p(a(jSONObject2, "origin_id")));
                distanceItem.setDestId(p(a(jSONObject2, "dest_id")));
                distanceItem.setDistance(q(a(jSONObject2, "distance")));
                distanceItem.setDuration(q(a(jSONObject2, "duration")));
                String strA = a(jSONObject2, "info");
                if (!TextUtils.isEmpty(strA)) {
                    distanceItem.setErrorInfo(strA);
                    distanceItem.setErrorCode(p(a(jSONObject2, "code")));
                }
                arrayList.add(distanceItem);
            }
            distanceResult.setDistanceResults(arrayList);
            return distanceResult;
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseRouteDistance");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static BusLineItem n(JSONObject jSONObject) {
        BusLineItem busLineItemM = m(jSONObject);
        busLineItemM.setFirstBusTime(i.d(a(jSONObject, "start_time")));
        busLineItemM.setLastBusTime(i.d(a(jSONObject, "end_time")));
        busLineItemM.setBusCompany(a(jSONObject, "company"));
        busLineItemM.setDistance(q(a(jSONObject, "distance")));
        busLineItemM.setBasicPrice(q(a(jSONObject, "basic_price")));
        busLineItemM.setTotalPrice(q(a(jSONObject, "total_price")));
        busLineItemM.setBounds(d(jSONObject, "bounds"));
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("busstops");
        if (jSONArrayOptJSONArray == null) {
            busLineItemM.setBusStations(arrayList);
            return busLineItemM;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(l(jSONObjectOptJSONObject));
            }
        }
        busLineItemM.setBusStations(arrayList);
        return busLineItemM;
    }

    public static BusStep q(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        BusStep busStep = new BusStep();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("walking");
        if (jSONObjectOptJSONObject != null) {
            busStep.setWalk(r(jSONObjectOptJSONObject));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bus");
        if (jSONObjectOptJSONObject2 != null) {
            busStep.setBusLines(s(jSONObjectOptJSONObject2));
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("entrance");
        if (jSONObjectOptJSONObject3 != null) {
            busStep.setEntrance(t(jSONObjectOptJSONObject3));
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("exit");
        if (jSONObjectOptJSONObject4 != null) {
            busStep.setExit(t(jSONObjectOptJSONObject4));
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("railway");
        if (jSONObjectOptJSONObject5 != null) {
            busStep.setRailway(y(jSONObjectOptJSONObject5));
        }
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("taxi");
        if (jSONObjectOptJSONObject6 != null) {
            busStep.setTaxi(E(jSONObjectOptJSONObject6));
        }
        if ((busStep.getWalk() == null || busStep.getWalk().getSteps().size() == 0) && busStep.getBusLines().size() == 0 && busStep.getRailway() == null && busStep.getTaxi() == null) {
            return null;
        }
        return busStep;
    }

    public static RouteBusLineItem v(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        RouteBusLineItem routeBusLineItem = new RouteBusLineItem();
        routeBusLineItem.setDepartureBusStation(x(jSONObject.optJSONObject("departure_stop")));
        routeBusLineItem.setArrivalBusStation(x(jSONObject.optJSONObject("arrival_stop")));
        routeBusLineItem.setBusLineName(a(jSONObject, "name"));
        routeBusLineItem.setBusLineId(a(jSONObject, "id"));
        routeBusLineItem.setBusLineType(a(jSONObject, "type"));
        routeBusLineItem.setDistance(q(a(jSONObject, "distance")));
        routeBusLineItem.setDuration(q(a(jSONObject, "duration")));
        routeBusLineItem.setPolyline(d(jSONObject, "polyline"));
        routeBusLineItem.setFirstBusTime(i.d(a(jSONObject, "start_time")));
        routeBusLineItem.setLastBusTime(i.d(a(jSONObject, "end_time")));
        routeBusLineItem.setPassStationNum(p(a(jSONObject, "via_num")));
        routeBusLineItem.setPassStations(w(jSONObject));
        return routeBusLineItem;
    }

    public static List<TMC> c(JSONArray jSONArray) throws AMapException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                TMC tmc = new TMC();
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    tmc.setDistance(p(a(jSONObjectOptJSONObject, "tmc_distance")));
                    tmc.setStatus(a(jSONObjectOptJSONObject, "tmc_status"));
                    tmc.setPolyline(d(jSONObjectOptJSONObject, "tmc_polyline"));
                    arrayList.add(tmc);
                }
            } catch (JSONException e) {
                i.a(e, "JSONHelper", "parseTMCsV5");
                throw new AMapException("协议解析错误 - ProtocolException");
            }
        }
        return arrayList;
    }

    public static PoiItem d(JSONObject jSONObject) {
        PoiItem poiItem = new PoiItem(a(jSONObject, "id"), c(jSONObject, "location"), a(jSONObject, "name"), a(jSONObject, "address"));
        poiItem.setAdCode(a(jSONObject, "adcode"));
        poiItem.setProvinceName(a(jSONObject, "pname"));
        poiItem.setCityName(a(jSONObject, "cityname"));
        poiItem.setAdName(a(jSONObject, "adname"));
        poiItem.setCityCode(a(jSONObject, "citycode"));
        poiItem.setProvinceCode(a(jSONObject, "pcode"));
        poiItem.setDirection(a(jSONObject, "direction"));
        if (jSONObject.has("distance")) {
            String strA = a(jSONObject, "distance");
            if (!g(strA)) {
                try {
                    poiItem.setDistance((int) Float.parseFloat(strA));
                } catch (NumberFormatException e) {
                    i.a(e, "JSONHelper", "parseBasePoi");
                } catch (Exception e2) {
                    i.a(e2, "JSONHelper", "parseBasePoi");
                }
            }
        }
        poiItem.setTel(a(jSONObject, "tel"));
        poiItem.setTypeDes(a(jSONObject, "type"));
        poiItem.setEnter(c(jSONObject, "entr_location"));
        poiItem.setExit(c(jSONObject, "exit_location"));
        poiItem.setWebsite(a(jSONObject, "website"));
        poiItem.setPostcode(a(jSONObject, "postcode"));
        String strA2 = a(jSONObject, "business_area");
        if (g(strA2)) {
            strA2 = a(jSONObject, "businessarea");
        }
        poiItem.setBusinessArea(strA2);
        poiItem.setEmail(a(jSONObject, "email"));
        if (o(a(jSONObject, "indoor_map"))) {
            poiItem.setIndoorMap(false);
        } else {
            poiItem.setIndoorMap(true);
        }
        poiItem.setParkingType(a(jSONObject, "parking_type"));
        ArrayList arrayList = new ArrayList();
        if (jSONObject.has("children")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(j(jSONObjectOptJSONObject));
                    }
                }
            }
            poiItem.setSubPois(arrayList);
        }
        poiItem.setIndoorDate(e(jSONObject, "indoor_data"));
        poiItem.setPoiExtension(f(jSONObject, "biz_ext"));
        poiItem.setTypeCode(a(jSONObject, "typecode"));
        poiItem.setShopID(a(jSONObject, "shopid"));
        a(poiItem, jSONObject);
        return poiItem;
    }

    public static ArrayList<Tip> h(JSONObject jSONObject) {
        ArrayList<Tip> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tips");
        if (jSONArrayOptJSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            Tip tip = new Tip();
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                tip.setName(a(jSONObjectOptJSONObject, "name"));
                tip.setDistrict(a(jSONObjectOptJSONObject, "district"));
                tip.setAdcode(a(jSONObjectOptJSONObject, "adcode"));
                tip.setID(a(jSONObjectOptJSONObject, "id"));
                tip.setAddress(a(jSONObjectOptJSONObject, "address"));
                tip.setTypeCode(a(jSONObjectOptJSONObject, "typecode"));
                String strA = a(jSONObjectOptJSONObject, "location");
                if (!TextUtils.isEmpty(strA)) {
                    String[] strArrSplit = strA.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length == 2) {
                        tip.setPostion(new LatLonPoint(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0])));
                    }
                }
                arrayList.add(tip);
            }
        }
        return arrayList;
    }

    public static TruckRouteRestult j(String str) throws AMapException {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("data")) {
                return null;
            }
            TruckRouteRestult truckRouteRestult = new TruckRouteRestult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data").optJSONObject("route");
            truckRouteRestult.setStartPos(c(jSONObjectOptJSONObject, "origin"));
            truckRouteRestult.setTargetPos(c(jSONObjectOptJSONObject, "destination"));
            if (!jSONObjectOptJSONObject.has("paths") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths")) == null) {
                return truckRouteRestult;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                TruckPath truckPath = new TruckPath();
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                truckPath.setDistance(q(a(jSONObject2, "distance")));
                truckPath.setDuration(s(a(jSONObject2, "duration")));
                truckPath.setStrategy(a(jSONObject2, "strategy"));
                truckPath.setTolls(q(a(jSONObject2, "tolls")));
                truckPath.setTollDistance(q(a(jSONObject2, "toll_distance")));
                truckPath.setTotalTrafficlights(p(a(jSONObject2, "traffic_lights")));
                truckPath.setRestriction(p(a(jSONObject2, "restriction")));
                JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("steps");
                if (jSONArrayOptJSONArray2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        TruckStep truckStep = new TruckStep();
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                        if (jSONObjectOptJSONObject2 != null) {
                            truckStep.setInstruction(a(jSONObjectOptJSONObject2, "instruction"));
                            truckStep.setOrientation(a(jSONObjectOptJSONObject2, "orientation"));
                            truckStep.setRoad(a(jSONObjectOptJSONObject2, "road"));
                            truckStep.setDistance(q(a(jSONObjectOptJSONObject2, "distance")));
                            truckStep.setTolls(q(a(jSONObjectOptJSONObject2, "tolls")));
                            truckStep.setTollDistance(q(a(jSONObjectOptJSONObject2, "toll_distance")));
                            truckStep.setTollRoad(a(jSONObjectOptJSONObject2, "toll_road"));
                            truckStep.setDuration(q(a(jSONObjectOptJSONObject2, "duration")));
                            truckStep.setPolyline(d(jSONObjectOptJSONObject2, "polyline"));
                            truckStep.setAction(a(jSONObjectOptJSONObject2, "action"));
                            truckStep.setAssistantAction(a(jSONObjectOptJSONObject2, "assistant_action"));
                            a(truckStep, jSONObjectOptJSONObject2);
                            b(truckStep, jSONObjectOptJSONObject2);
                            arrayList2.add(truckStep);
                        }
                    }
                    truckPath.setSteps(arrayList2);
                    arrayList.add(truckPath);
                }
            }
            truckRouteRestult.setPaths(arrayList);
            return truckRouteRestult;
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseTruckRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static DriveRouteResultV2 c(String str) throws AMapException {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("route")) {
                return null;
            }
            DriveRouteResultV2 driveRouteResultV2 = new DriveRouteResultV2();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("route");
            if (jSONObjectOptJSONObject == null) {
                return driveRouteResultV2;
            }
            driveRouteResultV2.setStartPos(c(jSONObjectOptJSONObject, "origin"));
            driveRouteResultV2.setTargetPos(c(jSONObjectOptJSONObject, "destination"));
            driveRouteResultV2.setTaxiCost(q(a(jSONObjectOptJSONObject, "taxi_cost")));
            if (!jSONObjectOptJSONObject.has("paths") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths")) == null) {
                return driveRouteResultV2;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                DrivePathV2 drivePathV2 = new DrivePathV2();
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    drivePathV2.setDistance(q(a(jSONObjectOptJSONObject2, "distance")));
                    drivePathV2.setStrategy(a(jSONObjectOptJSONObject2, "strategy"));
                    drivePathV2.setRestriction(p(a(jSONObjectOptJSONObject2, "restriction")));
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("cost");
                    if (jSONObjectOptJSONObject3 != null) {
                        Cost cost = new Cost();
                        a(cost, jSONObjectOptJSONObject3);
                        drivePathV2.setCost(cost);
                    }
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("elec_consume_info");
                    if (jSONObjectOptJSONObject4 != null) {
                        drivePathV2.setElecConsumeInfo(F(jSONObjectOptJSONObject4));
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("charge_station_info");
                    if (jSONArrayOptJSONArray2 != null) {
                        drivePathV2.setChargeStationInfo(b(jSONArrayOptJSONArray2));
                    }
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("steps");
                    if (jSONArrayOptJSONArray3 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray3.length(); i2++) {
                            DriveStepV2 driveStepV2 = new DriveStepV2();
                            JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray3.optJSONObject(i2);
                            if (jSONObjectOptJSONObject5 != null) {
                                driveStepV2.setInstruction(a(jSONObjectOptJSONObject5, "instruction"));
                                driveStepV2.setOrientation(a(jSONObjectOptJSONObject5, "orientation"));
                                driveStepV2.setStepDistance(p(a(jSONObjectOptJSONObject5, "step_distance")));
                                driveStepV2.setRoad(a(jSONObjectOptJSONObject5, "road_name"));
                                driveStepV2.setPolyline(d(jSONObjectOptJSONObject5, "polyline"));
                                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("cost");
                                if (jSONObjectOptJSONObject6 != null) {
                                    Cost cost2 = new Cost();
                                    a(cost2, jSONObjectOptJSONObject6);
                                    driveStepV2.setCostDetail(cost2);
                                }
                                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject5.optJSONObject("navi");
                                if (jSONObjectOptJSONObject7 != null) {
                                    driveStepV2.setNavi(G(jSONObjectOptJSONObject7));
                                }
                                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject5.optJSONArray("cities");
                                if (jSONArrayOptJSONArray4 != null) {
                                    driveStepV2.setRouteSearchCityList(d(jSONArrayOptJSONArray4));
                                }
                                JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject5.optJSONArray("tmcs");
                                if (jSONArrayOptJSONArray5 != null) {
                                    driveStepV2.setTMCs(c(jSONArrayOptJSONArray5));
                                }
                                arrayList2.add(driveStepV2);
                            }
                        }
                        drivePathV2.setSteps(arrayList2);
                        c(drivePathV2, arrayList2);
                        arrayList.add(drivePathV2);
                    }
                }
            }
            driveRouteResultV2.setPaths(arrayList);
            return driveRouteResultV2;
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseDriveRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        } catch (Throwable th) {
            i.a(th, "JSONHelper", "parseDriveRouteThrowable");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static WalkRouteResult d(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("route")) {
                return null;
            }
            WalkRouteResult walkRouteResult = new WalkRouteResult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("route");
            walkRouteResult.setStartPos(c(jSONObjectOptJSONObject, "origin"));
            walkRouteResult.setTargetPos(c(jSONObjectOptJSONObject, "destination"));
            if (!jSONObjectOptJSONObject.has("paths")) {
                return walkRouteResult;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths");
            if (jSONArrayOptJSONArray == null) {
                walkRouteResult.setPaths(arrayList);
                return walkRouteResult;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                WalkPath walkPath = new WalkPath();
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    walkPath.setDistance(q(a(jSONObjectOptJSONObject2, "distance")));
                    walkPath.setDuration(s(a(jSONObjectOptJSONObject2, "duration")));
                    if (jSONObjectOptJSONObject2.has("steps")) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("steps");
                        ArrayList arrayList2 = new ArrayList();
                        if (jSONArrayOptJSONArray2 != null) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                WalkStep walkStep = new WalkStep();
                                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i2);
                                if (jSONObjectOptJSONObject3 != null) {
                                    walkStep.setInstruction(a(jSONObjectOptJSONObject3, "instruction"));
                                    walkStep.setOrientation(a(jSONObjectOptJSONObject3, "orientation"));
                                    walkStep.setRoad(a(jSONObjectOptJSONObject3, "road"));
                                    walkStep.setDistance(q(a(jSONObjectOptJSONObject3, "distance")));
                                    walkStep.setDuration(q(a(jSONObjectOptJSONObject3, "duration")));
                                    walkStep.setPolyline(d(jSONObjectOptJSONObject3, "polyline"));
                                    walkStep.setAction(a(jSONObjectOptJSONObject3, "action"));
                                    walkStep.setAssistantAction(a(jSONObjectOptJSONObject3, "assistant_action"));
                                    arrayList2.add(walkStep);
                                }
                            }
                            walkPath.setSteps(arrayList2);
                            a(walkPath, arrayList2);
                            arrayList.add(walkPath);
                        }
                    } else {
                        arrayList.add(walkPath);
                    }
                }
            }
            walkRouteResult.setPaths(arrayList);
            return walkRouteResult;
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseWalkRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static DriveRoutePlanResult k(String str) throws AMapException {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        int i;
        boolean z;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errcode")) {
                jSONObject.optInt("errcode");
                jSONObject.optString("errmsg");
                jSONObject.optString("errdetail");
            }
            if (!jSONObject.has("data")) {
                return null;
            }
            DriveRoutePlanResult driveRoutePlanResult = new DriveRoutePlanResult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("paths") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths")) == null) {
                return driveRoutePlanResult;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                DrivePlanPath drivePlanPath = new DrivePlanPath();
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject2 != null) {
                    drivePlanPath.setDistance(q(a(jSONObjectOptJSONObject2, "distance")));
                    drivePlanPath.setTrafficLights(p(a(jSONObjectOptJSONObject2, "traffic_lights")));
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("steps");
                    if (jSONArrayOptJSONArray3 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                            DrivePlanStep drivePlanStep = new DrivePlanStep();
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(i3);
                            if (jSONObjectOptJSONObject3 != null) {
                                drivePlanStep.setAdCode(a(jSONObjectOptJSONObject3, "adcode"));
                                drivePlanStep.setRoad(a(jSONObjectOptJSONObject3, "road"));
                                drivePlanStep.setDistance(q(a(jSONObjectOptJSONObject3, "distance")));
                                if (p(a(jSONObjectOptJSONObject3, "toll")) == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                try {
                                    drivePlanStep.setToll(z);
                                    drivePlanStep.setPolyline(d(jSONObjectOptJSONObject3, "polyline"));
                                    arrayList2.add(drivePlanStep);
                                } catch (JSONException e) {
                                    e = e;
                                    i.a(e, "JSONHelper", "parseDriveRoute");
                                    throw new AMapException("协议解析错误 - ProtocolException");
                                } catch (Throwable th) {
                                    th = th;
                                    i.a(th, "JSONHelper", "parseDriveRouteThrowable");
                                    throw new AMapException("协议解析错误 - ProtocolException");
                                }
                            }
                        }
                        drivePlanPath.setSteps(arrayList2);
                        arrayList.add(drivePlanPath);
                    }
                }
            }
            driveRoutePlanResult.setPaths(arrayList);
            if (!jSONObjectOptJSONObject.has("time_infos") || (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("time_infos")) == null) {
                return driveRoutePlanResult;
            }
            ArrayList arrayList3 = new ArrayList();
            for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                TimeInfo timeInfo = new TimeInfo();
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i4);
                if (jSONObjectOptJSONObject4 != null) {
                    if (jSONObjectOptJSONObject4.has("starttime")) {
                        timeInfo.setStartTime(s(a(jSONObjectOptJSONObject4, "starttime")));
                        JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject4.optJSONArray("elements");
                        if (jSONArrayOptJSONArray4 != null) {
                            ArrayList arrayList4 = new ArrayList();
                            for (int i5 = 0; i5 < jSONArrayOptJSONArray4.length(); i5++) {
                                TimeInfosElement timeInfosElement = new TimeInfosElement();
                                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray4.optJSONObject(i5);
                                if (jSONObjectOptJSONObject5 != null) {
                                    timeInfosElement.setPathindex(p(a(jSONObjectOptJSONObject5, "pathindex")));
                                    timeInfosElement.setDuration(q(a(jSONObjectOptJSONObject5, "duration")));
                                    timeInfosElement.setTolls(q(a(jSONObjectOptJSONObject5, "tolls")));
                                    int iP = p(a(jSONObjectOptJSONObject5, "restriction"));
                                    if (iP != 2 && iP != -1) {
                                        i = 1;
                                    } else {
                                        i = 0;
                                    }
                                    timeInfosElement.setRestriction(i);
                                    JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject5.optJSONArray("tmcs");
                                    if (jSONArrayOptJSONArray5 != null) {
                                        ArrayList arrayList5 = new ArrayList();
                                        for (int i6 = 0; i6 < jSONArrayOptJSONArray5.length(); i6++) {
                                            TMC tmc = new TMC();
                                            JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray5.optJSONObject(i6);
                                            if (jSONObjectOptJSONObject6 != null) {
                                                tmc.setStatus(a(jSONObjectOptJSONObject6, "status"));
                                                tmc.setDistance(p(a(jSONObjectOptJSONObject6, "distance")));
                                                tmc.setPolyline(d(jSONObjectOptJSONObject6, "polyline"));
                                                arrayList5.add(tmc);
                                            }
                                        }
                                        timeInfosElement.setTMCs(arrayList5);
                                        arrayList4.add(timeInfosElement);
                                    }
                                }
                            }
                            timeInfo.setElements(arrayList4);
                            arrayList3.add(timeInfo);
                        }
                    } else {
                        return driveRoutePlanResult;
                    }
                }
            }
            driveRoutePlanResult.setTimeInfos(arrayList3);
            return driveRoutePlanResult;
        } catch (JSONException e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static DriveRouteResult b(String str) throws AMapException {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("route")) {
                return null;
            }
            DriveRouteResult driveRouteResult = new DriveRouteResult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("route");
            if (jSONObjectOptJSONObject == null) {
                return driveRouteResult;
            }
            driveRouteResult.setStartPos(c(jSONObjectOptJSONObject, "origin"));
            driveRouteResult.setTargetPos(c(jSONObjectOptJSONObject, "destination"));
            driveRouteResult.setTaxiCost(q(a(jSONObjectOptJSONObject, "taxi_cost")));
            if (!jSONObjectOptJSONObject.has("paths") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths")) == null) {
                return driveRouteResult;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                DrivePath drivePath = new DrivePath();
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    drivePath.setDistance(q(a(jSONObjectOptJSONObject2, "distance")));
                    drivePath.setDuration(s(a(jSONObjectOptJSONObject2, "duration")));
                    drivePath.setStrategy(a(jSONObjectOptJSONObject2, "strategy"));
                    drivePath.setTolls(q(a(jSONObjectOptJSONObject2, "tolls")));
                    drivePath.setTollDistance(q(a(jSONObjectOptJSONObject2, "toll_distance")));
                    drivePath.setTotalTrafficlights(p(a(jSONObjectOptJSONObject2, "traffic_lights")));
                    drivePath.setRestriction(p(a(jSONObjectOptJSONObject2, "restriction")));
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("steps");
                    if (jSONArrayOptJSONArray2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                            DriveStep driveStep = new DriveStep();
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i2);
                            if (jSONObjectOptJSONObject3 != null) {
                                driveStep.setInstruction(a(jSONObjectOptJSONObject3, "instruction"));
                                driveStep.setOrientation(a(jSONObjectOptJSONObject3, "orientation"));
                                driveStep.setRoad(a(jSONObjectOptJSONObject3, "road"));
                                driveStep.setDistance(q(a(jSONObjectOptJSONObject3, "distance")));
                                driveStep.setTolls(q(a(jSONObjectOptJSONObject3, "tolls")));
                                driveStep.setTollDistance(q(a(jSONObjectOptJSONObject3, "toll_distance")));
                                driveStep.setTollRoad(a(jSONObjectOptJSONObject3, "toll_road"));
                                driveStep.setDuration(q(a(jSONObjectOptJSONObject3, "duration")));
                                driveStep.setPolyline(d(jSONObjectOptJSONObject3, "polyline"));
                                driveStep.setAction(a(jSONObjectOptJSONObject3, "action"));
                                driveStep.setAssistantAction(a(jSONObjectOptJSONObject3, "assistant_action"));
                                b(driveStep, jSONObjectOptJSONObject3);
                                a(driveStep, jSONObjectOptJSONObject3);
                                arrayList2.add(driveStep);
                            }
                        }
                        drivePath.setSteps(arrayList2);
                        b(drivePath, arrayList2);
                        arrayList.add(drivePath);
                    }
                }
            }
            driveRouteResult.setPaths(arrayList);
            return driveRouteResult;
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseDriveRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        } catch (Throwable th) {
            i.a(th, "JSONHelper", "parseDriveRouteThrowable");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static int b(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return -1;
        }
        return jSONObject.optInt(str);
    }

    public static String a(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has(str) || jSONObject.optString(str).equals("[]")) {
            return "";
        }
        return jSONObject.optString(str).trim();
    }

    public static LatLonPoint c(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return null;
        }
        return n(jSONObject.optString(str));
    }

    public static ArrayList<LatLonPoint> d(JSONObject jSONObject, String str) {
        if (jSONObject.has(str)) {
            return m(jSONObject.optString(str));
        }
        return null;
    }

    public static void a(Path path, List<WalkStep> list) {
        List<LatLonPoint> polyline = path.getPolyline();
        if (polyline == null) {
            polyline = new ArrayList<>();
        }
        for (WalkStep walkStep : list) {
            if (walkStep != null && walkStep.getPolyline() != null) {
                polyline.addAll(walkStep.getPolyline());
            }
        }
        path.setPolyline(polyline);
    }

    public static void b(Path path, List<DriveStep> list) {
        List<LatLonPoint> polyline = path.getPolyline();
        if (polyline == null) {
            polyline = new ArrayList<>();
        }
        for (DriveStep driveStep : list) {
            if (driveStep != null && driveStep.getPolyline() != null) {
                polyline.addAll(driveStep.getPolyline());
            }
        }
        path.setPolyline(polyline);
    }

    public static void c(Path path, List<DriveStepV2> list) {
        List<LatLonPoint> polyline = path.getPolyline();
        if (polyline == null) {
            polyline = new ArrayList<>();
        }
        for (DriveStepV2 driveStepV2 : list) {
            if (driveStepV2 != null && driveStepV2.getPolyline() != null) {
                polyline.addAll(driveStepV2.getPolyline());
            }
        }
        path.setPolyline(polyline);
    }

    public static void d(Path path, List<RideStep> list) {
        List<LatLonPoint> polyline = path.getPolyline();
        if (polyline == null) {
            polyline = new ArrayList<>();
        }
        for (RideStep rideStep : list) {
            if (rideStep != null && rideStep.getPolyline() != null) {
                polyline.addAll(rideStep.getPolyline());
            }
        }
        path.setPolyline(polyline);
    }

    public static IndoorData e(JSONObject jSONObject, String str) throws NumberFormatException {
        String strA;
        int iP;
        String strA2;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject.has(str) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) != null && jSONObjectOptJSONObject.has("cpid") && jSONObjectOptJSONObject.has("floor")) {
            strA = a(jSONObjectOptJSONObject, "cpid");
            iP = p(a(jSONObjectOptJSONObject, "floor"));
            strA2 = a(jSONObjectOptJSONObject, "truefloor");
        } else {
            strA = "";
            iP = 0;
            strA2 = "";
        }
        return new IndoorData(strA, iP, strA2);
    }

    public static PoiItemExtension f(JSONObject jSONObject, String str) {
        String strA;
        String strA2;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject.has(str) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) != null) {
            strA = a(jSONObjectOptJSONObject, "open_time");
            strA2 = a(jSONObjectOptJSONObject, "rating");
        } else {
            strA = "";
            strA2 = "";
        }
        return new PoiItemExtension(strA, strA2);
    }

    public static void b(JSONArray jSONArray, RegeocodeAddress regeocodeAddress) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            RegeocodeRoad regeocodeRoad = new RegeocodeRoad();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                regeocodeRoad.setId(a(jSONObjectOptJSONObject, "id"));
                regeocodeRoad.setName(a(jSONObjectOptJSONObject, "name"));
                regeocodeRoad.setLatLngPoint(c(jSONObjectOptJSONObject, "location"));
                regeocodeRoad.setDirection(a(jSONObjectOptJSONObject, "direction"));
                regeocodeRoad.setDistance(q(a(jSONObjectOptJSONObject, "distance")));
                arrayList.add(regeocodeRoad);
            }
        }
        regeocodeAddress.setRoads(arrayList);
    }

    public static void a(JSONArray jSONArray, RegeocodeAddress regeocodeAddress) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Crossroad crossroad = new Crossroad();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                crossroad.setId(a(jSONObjectOptJSONObject, "id"));
                crossroad.setDirection(a(jSONObjectOptJSONObject, "direction"));
                crossroad.setDistance(q(a(jSONObjectOptJSONObject, "distance")));
                crossroad.setCenterPoint(c(jSONObjectOptJSONObject, "location"));
                crossroad.setFirstRoadId(a(jSONObjectOptJSONObject, "first_id"));
                crossroad.setFirstRoadName(a(jSONObjectOptJSONObject, "first_name"));
                crossroad.setSecondRoadId(a(jSONObjectOptJSONObject, "second_id"));
                crossroad.setSecondRoadName(a(jSONObjectOptJSONObject, "second_name"));
                arrayList.add(crossroad);
            }
        }
        regeocodeAddress.setCrossroads(arrayList);
    }

    public static void c(JSONArray jSONArray, RegeocodeAddress regeocodeAddress) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            AoiItem aoiItem = new AoiItem();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                aoiItem.setId(a(jSONObjectOptJSONObject, "id"));
                aoiItem.setName(a(jSONObjectOptJSONObject, "name"));
                aoiItem.setAdcode(a(jSONObjectOptJSONObject, "adcode"));
                aoiItem.setLocation(c(jSONObjectOptJSONObject, "location"));
                aoiItem.setArea(Float.valueOf(q(a(jSONObjectOptJSONObject, "area"))));
                arrayList.add(aoiItem);
            }
        }
        regeocodeAddress.setAois(arrayList);
    }

    public static void a(TruckStep truckStep, JSONObject jSONObject) throws AMapException {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cities");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                RouteSearchCity routeSearchCity = new RouteSearchCity();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    routeSearchCity.setSearchCityName(a(jSONObjectOptJSONObject, "name"));
                    routeSearchCity.setSearchCitycode(a(jSONObjectOptJSONObject, "citycode"));
                    routeSearchCity.setSearchCityhAdCode(a(jSONObjectOptJSONObject, "adcode"));
                    a(routeSearchCity, jSONObjectOptJSONObject);
                    arrayList.add(routeSearchCity);
                }
            }
            truckStep.setRouteSearchCityList(arrayList);
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseCrossCity");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static void b(DriveStep driveStep, JSONObject jSONObject) throws AMapException {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cities");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                RouteSearchCity routeSearchCity = new RouteSearchCity();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    routeSearchCity.setSearchCityName(a(jSONObjectOptJSONObject, "name"));
                    routeSearchCity.setSearchCitycode(a(jSONObjectOptJSONObject, "citycode"));
                    routeSearchCity.setSearchCityhAdCode(a(jSONObjectOptJSONObject, "adcode"));
                    a(routeSearchCity, jSONObjectOptJSONObject);
                    arrayList.add(routeSearchCity);
                }
            }
            driveStep.setRouteSearchCityList(arrayList);
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseCrossCity");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static void a(DriveStep driveStep, JSONObject jSONObject) throws AMapException {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tmcs");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                TMC tmc = new TMC();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    tmc.setDistance(p(a(jSONObjectOptJSONObject, "distance")));
                    tmc.setStatus(a(jSONObjectOptJSONObject, "status"));
                    tmc.setPolyline(d(jSONObjectOptJSONObject, "polyline"));
                    arrayList.add(tmc);
                }
            }
            driveStep.setTMCs(arrayList);
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseTMCs");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static void b(TruckStep truckStep, JSONObject jSONObject) throws AMapException {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tmcs");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                TMC tmc = new TMC();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    tmc.setDistance(p(a(jSONObjectOptJSONObject, "distance")));
                    tmc.setStatus(a(jSONObjectOptJSONObject, "status"));
                    tmc.setPolyline(d(jSONObjectOptJSONObject, "polyline"));
                    arrayList.add(tmc);
                }
            }
            truckStep.setTMCs(arrayList);
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseTMCs");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static void a(RouteSearchCity routeSearchCity, JSONObject jSONObject) throws AMapException {
        if (!jSONObject.has("districts")) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("districts");
            if (jSONArrayOptJSONArray == null) {
                routeSearchCity.setDistricts(arrayList);
                return;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                District district = new District();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    district.setDistrictName(a(jSONObjectOptJSONObject, "name"));
                    district.setDistrictAdcode(a(jSONObjectOptJSONObject, "adcode"));
                    arrayList.add(district);
                }
            }
            routeSearchCity.setDistricts(arrayList);
        } catch (JSONException e) {
            i.a(e, "JSONHelper", "parseCrossDistricts");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static void a(JSONArray jSONArray, ArrayList<DistrictItem> arrayList, DistrictItem districtItem) {
        if (jSONArray == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(o(jSONObjectOptJSONObject));
            }
        }
        if (districtItem != null) {
            districtItem.setSubDistrict(arrayList);
        }
    }
}
