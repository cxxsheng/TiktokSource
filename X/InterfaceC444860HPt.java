package X;

import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.List;

/* renamed from: X.0HPt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC444860HPt {
    String LIZ(SubscriptionInfo subscriptionInfo);

    List<SubscriptionInfo> LIZIZ(SubscriptionManager subscriptionManager);

    String LIZJ(TelephonyManager telephonyManager);

    String LIZLLL(TelephonyManager telephonyManager);

    Enumeration<NetworkInterface> getNetworkInterfaces();

    int getNetworkType(TelephonyManager telephonyManager);
}
