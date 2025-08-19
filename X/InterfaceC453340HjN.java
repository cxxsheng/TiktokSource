package X;

import android.net.wifi.WifiInfo;
import android.telephony.SubscriptionInfo;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.List;

/* renamed from: X.0HjN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC453340HjN {
    String LIZ(SubscriptionInfo subscriptionInfo);

    byte[] LIZIZ(NetworkInterface networkInterface);

    List<SubscriptionInfo> LIZJ();

    String LIZLLL();

    String LJ();

    String LJFF();

    String LJI(WifiInfo wifiInfo);

    String LJII();

    WifiInfo LJIIIIZZ();

    String LJIIIZ();

    String LJIIJ();

    String LJIIJJI(WifiInfo wifiInfo);

    String getDeviceId();

    Enumeration<NetworkInterface> getNetworkInterfaces();

    String getNetworkOperator();

    String getSerial();
}
