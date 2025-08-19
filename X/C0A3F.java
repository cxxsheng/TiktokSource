package X;

import com.bytedance.android.ec.model.response.ECAuctionAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionAtmosphereData;
import com.bytedance.android.ec.model.response.ECAuctionCountdownAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionDigitalAtmosphere;
import com.bytedance.android.livesdk.livecommerce.model.AtmosphereData;
import com.bytedance.android.livesdk.livecommerce.model.AuctionAtmosphere;
import com.bytedance.android.livesdk.livecommerce.model.CountdownAtmosphere;
import com.bytedance.android.livesdk.livecommerce.model.DigitalAtmosphere;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A3F, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A3F {
    public static ECAuctionAtmosphere LIZ(AuctionAtmosphere auctionAtmosphere) {
        ECAuctionCountdownAtmosphere eCAuctionCountdownAtmosphere;
        ECAuctionDigitalAtmosphere eCAuctionDigitalAtmosphere;
        ECAuctionAtmosphereData eCAuctionAtmosphereData;
        ECAuctionAtmosphereData eCAuctionAtmosphereData2;
        Intrinsics.checkNotNullParameter(auctionAtmosphere, "<this>");
        CountdownAtmosphere countdownAtmosphere = auctionAtmosphere.countDown;
        if (countdownAtmosphere != null) {
            CountdownAtmosphere.Companion.getClass();
            long j = countdownAtmosphere.startTime;
            long j2 = countdownAtmosphere.endTime;
            AtmosphereData atmosphereData = countdownAtmosphere.data;
            if (atmosphereData != null) {
                AtmosphereData.Companion.getClass();
                eCAuctionAtmosphereData2 = new ECAuctionAtmosphereData(atmosphereData.img, atmosphereData.num, atmosphereData.bgColor, atmosphereData.borderColor, atmosphereData.leftMargin, atmosphereData.bgColors, atmosphereData.borderColors, atmosphereData.topImg);
            } else {
                eCAuctionAtmosphereData2 = null;
            }
            eCAuctionCountdownAtmosphere = new ECAuctionCountdownAtmosphere(j, j2, eCAuctionAtmosphereData2);
        } else {
            eCAuctionCountdownAtmosphere = null;
        }
        DigitalAtmosphere digitalAtmosphere = auctionAtmosphere.digital;
        if (digitalAtmosphere != null) {
            DigitalAtmosphere.Companion.getClass();
            String str = digitalAtmosphere.frequencyKey;
            long j3 = digitalAtmosphere.frequencyCount;
            AtmosphereData atmosphereData2 = digitalAtmosphere.data;
            if (atmosphereData2 != null) {
                AtmosphereData.Companion.getClass();
                eCAuctionAtmosphereData = new ECAuctionAtmosphereData(atmosphereData2.img, atmosphereData2.num, atmosphereData2.bgColor, atmosphereData2.borderColor, atmosphereData2.leftMargin, atmosphereData2.bgColors, atmosphereData2.borderColors, atmosphereData2.topImg);
            } else {
                eCAuctionAtmosphereData = null;
            }
            eCAuctionDigitalAtmosphere = new ECAuctionDigitalAtmosphere(str, j3, eCAuctionAtmosphereData);
        } else {
            eCAuctionDigitalAtmosphere = null;
        }
        return new ECAuctionAtmosphere(eCAuctionCountdownAtmosphere, eCAuctionDigitalAtmosphere);
    }
}
