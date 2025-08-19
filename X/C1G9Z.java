package X;

import com.bytedance.android.ec.model.response.ECAuctionAtmosphereData;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G9Z, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G9Z {
    public static ECHotAtmosphere LIZ(ECAuctionAtmosphereData eCAuctionAtmosphereData, String str) {
        Intrinsics.checkNotNullParameter(eCAuctionAtmosphereData, "<this>");
        ECHotAtmosphere eCHotAtmosphere = new ECHotAtmosphere();
        eCHotAtmosphere.img = eCAuctionAtmosphereData.getImg();
        eCHotAtmosphere.type = 100;
        eCHotAtmosphere.uiType = 1;
        if (str == null) {
            str = eCAuctionAtmosphereData.getNum();
        }
        eCHotAtmosphere.num = str;
        eCHotAtmosphere.bgColor = eCAuctionAtmosphereData.getBgColor();
        eCHotAtmosphere.borderColor = eCAuctionAtmosphereData.getBorderColor();
        eCHotAtmosphere.leftMargin = (int) eCAuctionAtmosphereData.getLeftMargin();
        eCHotAtmosphere.bgColors = eCAuctionAtmosphereData.getBgColors();
        eCHotAtmosphere.borderColors = eCAuctionAtmosphereData.getBorderColors();
        eCHotAtmosphere.topImg = eCAuctionAtmosphereData.getTopImg();
        return eCHotAtmosphere;
    }
}
