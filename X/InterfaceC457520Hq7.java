package X;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.os.IInterface;

/* renamed from: X.0Hq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC457520Hq7 extends IInterface {
    void LJIJ(ServiceInfo serviceInfo, ServiceInfo serviceInfo2);

    void LJJII(ActivityInfo activityInfo, ActivityInfo activityInfo2);

    ServiceInfo LJJIIJZLJL(ServiceInfo serviceInfo);

    void LJJJJZ(ServiceInfo serviceInfo, ServiceInfo serviceInfo2);

    boolean LJJJLIIL(ServiceInfo serviceInfo);

    void LJJJLL(ApplicationInfo applicationInfo, String str, int i, InterfaceC457490Hq4 interfaceC457490Hq4);

    void LJJL(ActivityInfo activityInfo, ActivityInfo activityInfo2);

    ServiceInfo LJJLIIIJLJLI(ServiceInfo serviceInfo);

    ActivityInfo LJJLIIJ(ActivityInfo activityInfo);

    void LJLJJI(ActivityInfo activityInfo, ActivityInfo activityInfo2, Intent intent);

    ProviderInfo LLJILJIL(ProviderInfo providerInfo);
}
