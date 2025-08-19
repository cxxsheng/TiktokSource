package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.utils.LocationStruct;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0kRb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323800kRb {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(LocationStruct locationStruct, int i) {
        Intrinsics.checkNotNullParameter(locationStruct, "locationStruct");
        if (TextUtils.isEmpty(locationStruct.getCountry())) {
            return locationStruct.getCity();
        }
        if (!TextUtils.equals(locationStruct.getCountry(), "中国")) {
            return locationStruct.getCountry();
        }
        if (TextUtils.equals(locationStruct.getProvince(), "台湾")) {
            return locationStruct.getProvince();
        }
        if (TextUtils.isEmpty(locationStruct.getProvince()) && (TextUtils.equals(locationStruct.getCity(), "香港") || TextUtils.equals(locationStruct.getCity(), "澳门"))) {
            return locationStruct.getCity();
        }
        ArrayList arrayList = new ArrayList();
        String province = locationStruct.getProvince();
        int i2 = 0;
        if (province != null && province.length() > 0) {
            arrayList.add(province);
        }
        String city = locationStruct.getCity();
        if (city != null && city.length() > 0 && !TextUtils.equals(locationStruct.getProvince(), city)) {
            arrayList.add(city);
        }
        String district = locationStruct.getDistrict();
        if (district != null && district.length() > 0) {
            arrayList.add(district);
        }
        StringBuilder sb = new StringBuilder();
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i, arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = (String) next;
            if (i2 == iCoerceAtMost) {
                return sb.toString();
            }
            if (i2 != 0) {
                sb.append("·");
            }
            i2++;
            sb.append(str);
        }
        return sb.toString();
    }
}
