package X;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import java.util.List;

/* renamed from: X.0Hm5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC455020Hm5 extends InterfaceC455030Hm6 {
    String LIZ(SubscriptionInfo subscriptionInfo);

    List<SubscriptionInfo> LIZIZ(SubscriptionManager subscriptionManager);

    List LJI();

    Sensor getDefaultSensor(SensorManager sensorManager, int i);

    int getNetworkType(TelephonyManager telephonyManager);
}
