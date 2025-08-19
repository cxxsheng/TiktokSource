package X;

import android.view.Surface;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import java.util.Map;

/* renamed from: X.0o7M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1465010o7M {
    void LIZ();

    void LIZIZ(String str);

    void LIZJ(boolean z);

    Long LIZLLL();

    String LJ();

    void LJI();

    void LJIIIIZZ(String str, PluginType pluginType, Map<String, ? extends Object> map, boolean z, InterfaceC1465420o81 interfaceC1465420o81);

    void LJIIIZ(Map<String, String> map);

    void LJIIJJI(String str);

    void LJIIL();

    PluginContext getContext();

    C1464590o6g getPluginInfo();

    void notifyStartLinkCastResult(boolean z, Surface surface, int i);

    void passMessage(Object obj);

    void stopGameCastToAudience();
}
