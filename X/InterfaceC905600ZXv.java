package X;

import java.util.HashMap;

/* renamed from: X.0ZXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC905600ZXv {
    void logAudio(String str);

    void logCallStack(String str);

    void logExtraRender(String str);

    void logLifeCycle(String str, HashMap<String, Object> map, boolean z);

    void logLivePlayer(String str);

    void logPlayerClient(String str, HashMap<String, Object> map, boolean z, String str2);

    void logPlayerClientEventHub(String str, HashMap<String, Object> map);

    void logPlayerException(String str, HashMap<String, Object> map);

    void logPlayerMonitor(String str, HashMap<String, Object> map);

    void logPlayerMute(String str, HashMap<String, Object> map);

    void logPlayerView(String str, HashMap<String, Object> map, boolean z);

    void logPlayerWidget(String str, HashMap<String, Object> map);
}
