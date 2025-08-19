package X;

import android.content.Intent;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0He6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC450070He6 extends InterfaceC452170HhU {
    ConcurrentHashMap<String, WeakReference<InterfaceC449990Hdy>> getBusinessExtraInfoProviderMap();

    InterfaceC449980Hdx getISignalReporter();

    InterfaceC450140HeD getIUserExitsValidityChecker();

    void onHwScreenConfigDisable();

    void onNotificationDelete(long j);

    void onReceiveSignal(Intent intent);

    void registerNotificationDeleteListener(InterfaceC450110HeA interfaceC450110HeA);

    boolean syncEventToPushServer(List<String> list, Map<String, String> map);

    void triggerSignalReport(String str);
}
