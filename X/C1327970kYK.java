package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.profile.util.RegionLevel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0kYK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327970kYK implements InterfaceC2330151G2w {
    public final String LIZ;
    public final boolean LIZIZ;
    public final List<Long> LIZJ;
    public final LocationResult LIZLLL;

    @Override // X.InterfaceC2330151G2w
    public final LocationResult LIZ() {
        return this.LIZLLL;
    }

    public static C1327970kYK LIZIZ(List list) {
        LocationResult locationResult = new LocationResult();
        String str = "";
        locationResult.setCountry("");
        locationResult.setProvince("");
        locationResult.setCity("");
        locationResult.setDistrict("");
        if (list == null || list.isEmpty()) {
            return null;
        }
        boolean z = false;
        RegionLevel regionLevel = (RegionLevel) list.get(0);
        if (TextUtils.isEmpty(regionLevel.getName())) {
            return null;
        }
        if (TextUtils.equals(regionLevel.getName(), Constants.WAVE_SEPARATOR)) {
            locationResult.setCountry("");
            z = true;
        } else if (!TextUtils.equals(regionLevel.getName(), "$")) {
            locationResult.setCountry(regionLevel.getName());
            String code = regionLevel.getCode();
            if (!TextUtils.equals(((RegionLevel) list.get(1)).getName(), "$")) {
                if (!((RegionLevel) list.get(1)).getCode().contains("city_")) {
                    locationResult.setProvince(((RegionLevel) list.get(1)).getName());
                    if (!TextUtils.equals(((RegionLevel) list.get(2)).getName(), "$")) {
                        locationResult.setCity(((RegionLevel) list.get(2)).getName());
                    }
                } else {
                    locationResult.setProvince("");
                    locationResult.setCity(((RegionLevel) list.get(1)).getName());
                    if (!TextUtils.equals(((RegionLevel) list.get(2)).getName(), "$")) {
                        locationResult.setDistrict(((RegionLevel) list.get(2)).getName());
                    }
                }
            }
            str = code;
        }
        return new C1327970kYK(str, z, locationResult);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static C1327970kYK LIZJ(List<C1327980kYL> list) {
        LocationResult locationResult = new LocationResult();
        ArrayList arrayList = new ArrayList();
        locationResult.setCountry("");
        locationResult.setProvince("");
        locationResult.setCity("");
        locationResult.setDistrict("");
        if (list != null && !list.isEmpty()) {
            C1327980kYL c1327980kYL = list.get(0);
            if (TextUtils.isEmpty(c1327980kYL.LJ())) {
                return null;
            }
            String strLIZIZ = "";
            for (C1327980kYL c1327980kYL2 : list) {
                if (c1327980kYL2 != null && !TextUtils.isEmpty(c1327980kYL2.LIZLLL())) {
                    String strLIZLLL = c1327980kYL2.LIZLLL();
                    strLIZLLL.getClass();
                    switch (strLIZLLL.hashCode()) {
                        case -987485392:
                            if (strLIZLLL.equals("province")) {
                                locationResult.setProvince(c1327980kYL2.LJ());
                                break;
                            }
                            break;
                        case 3053931:
                            if (strLIZLLL.equals("city")) {
                                locationResult.setCity(c1327980kYL2.LJ());
                                break;
                            }
                            break;
                        case 288961422:
                            if (strLIZLLL.equals("district")) {
                                locationResult.setDistrict(c1327980kYL2.LJ());
                                break;
                            }
                            break;
                        case 957831062:
                            if (strLIZLLL.equals("country")) {
                                locationResult.setCountry(c1327980kYL2.LJ());
                                strLIZIZ = c1327980kYL.LIZIZ();
                                break;
                            }
                            break;
                    }
                    if (c1327980kYL2.LIZJ() != null && c1327980kYL2.LIZJ().longValue() != 0) {
                        arrayList.add(c1327980kYL2.LIZJ());
                    }
                }
            }
            if (!TextUtils.isEmpty(locationResult.getProvince())) {
                locationResult.setDistrict("");
            }
            return new C1327970kYK(strLIZIZ, false, locationResult, arrayList);
        }
        locationResult.setCountry("");
        return new C1327970kYK("", true, locationResult, arrayList);
    }

    public C1327970kYK(String str, boolean z, LocationResult locationResult) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZLLL = locationResult;
    }

    public C1327970kYK(String str, boolean z, LocationResult locationResult, List<Long> list) {
        this(str, z, locationResult);
        this.LIZJ = list;
    }
}
