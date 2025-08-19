package anet.channel.util;

import anet.channel.status.NetworkStatusHelper;

/* loaded from: classes3.dex */
public class Utils {
    public static int getNetworkSpeed() {
        if (NetworkStatusHelper.getStatus() == NetworkStatusHelper.NetworkStatus.G2) {
            return 1;
        }
        return 5;
    }

    public static float getNetworkTimeFactor() {
        float f;
        NetworkStatusHelper.NetworkStatus status = NetworkStatusHelper.getStatus();
        if (status != NetworkStatusHelper.NetworkStatus.G4 && status != NetworkStatusHelper.NetworkStatus.WIFI) {
            f = 1.0f;
        } else {
            f = 0.8f;
        }
        if (getNetworkSpeed() == 5) {
            return f * 0.75f;
        }
        return f;
    }
}
