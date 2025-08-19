package X;

import android.content.Intent;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: X.0nfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1447930nfo {
    void LIZ(String str);

    void LIZIZ(InterfaceC2213791Bdu interfaceC2213791Bdu);

    String getDeviceNum(String str);

    ArrayList<String> getDeviceNumList(String str);

    boolean isWiredCasting(String str);

    void onActivityResult(int i, int i2, Intent intent, String str);

    void startBrowse(String str);

    void startWirelessBrowse(String str, String str2);

    void startWirelessMirror(HashMap<String, Object> map, String str);

    void stopBrowseMirror();

    void stopPoll(String str);

    void stopWirelessMirror(String str);

    void tryInitBrowseCastService(InterfaceC2213791Bdu interfaceC2213791Bdu);

    void tryInitCastService(Intent intent, InterfaceC2213791Bdu interfaceC2213791Bdu);

    void tryInitWiredCastService(Intent intent, InterfaceC2213791Bdu interfaceC2213791Bdu);

    void tryInitWirelessCastService(InterfaceC2213791Bdu interfaceC2213791Bdu);
}
