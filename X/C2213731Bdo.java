package X;

import android.os.SystemClock;
import com.ss.cast.plugin.dy.source.ISourceController;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;

/* renamed from: X.1Bdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2213731Bdo {
    public WeakReference<InterfaceC2213791Bdu> LIZ = new WeakReference<>(null);
    public ISourceController LIZIZ;
    public boolean LIZJ;

    public static void LIZ(String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", "plugin");
        linkedHashMap.put("action_name", "plugin_install");
        linkedHashMap.put("result", str);
        linkedHashMap.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
        linkedHashMap.put("duration", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_cast_screen", linkedHashMap, new Object[0]);
    }
}
