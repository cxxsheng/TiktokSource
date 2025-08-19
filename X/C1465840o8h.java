package X;

import com.bytedance.android.live.broadcastgame.opengame.AudiencePluginManager;
import com.bytedance.android.live.broadcastgame.opengame.runtime.AudiencePluginRuntime;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0o8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465840o8h {
    public Map<String, ? extends Object> LIZ;
    public long LIZJ;
    public boolean LJ;
    public final /* synthetic */ AudiencePluginManager LJFF;
    public final Map<String, String> LIZIZ = new LinkedHashMap();
    public String LIZLLL = "";

    public final String LIZ() {
        AbstractC1465400o7z abstractC1465400o7z;
        PluginContext pluginContextLJIIZILJ;
        BootInfoService bootInfoService;
        InterfaceC1465010o7M interfaceC1465010o7M = this.LJFF.f;
        if ((interfaceC1465010o7M instanceof AudiencePluginRuntime) && (abstractC1465400o7z = (AbstractC1465400o7z) interfaceC1465010o7M) != null && (pluginContextLJIIZILJ = abstractC1465400o7z.LJIIZILJ()) != null && (bootInfoService = (BootInfoService) pluginContextLJIIZILJ.getService(BootInfoService.class)) != null) {
            return bootInfoService.LJ();
        }
        return "unknown";
    }

    public C1465840o8h(AudiencePluginManager audiencePluginManager) {
        this.LJFF = audiencePluginManager;
    }
}
