package X;

import com.ss.android.ugc.aweme.feed.model.NearbyCities;

/* renamed from: X.0bsY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994550bsY {
    public static boolean LIZ;

    public static void LIZ(String str, String str2, String str3) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            NearbyCities.CityBean cityBean = new NearbyCities.CityBean();
            cityBean.setName(str);
            cityBean.setCode(str2);
            cityBean.roamCityCode = str3;
            LIZ = true;
            C1006140cBF.LJIJJLI(cityBean);
        }
    }
}
