package X;

import android.app.Application;
import com.bytedance.lynx.hybrid.resource.config.GeckoConfig;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.service.IResourceService;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0qeF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562280qeF {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C1562160qe3 LIZ;
    public final Map<IResourceService, C1562160qe3> LIZIZ;
    public Application LIZJ;

    public C1562280qeF() {
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("");
        boolean z = false;
        GeckoConfig geckoConfig = new GeckoConfig("", "", z, z, 12, null);
        geckoConfig.setGeckoDepender(new InterfaceC1562910qfG() { // from class: X.0qeE
            public IResourceService LIZ;

            @Override // X.InterfaceC1562910qfG
            public final void LIZIZ(TaskConfig taskConfig, List<String> list, InterfaceC1562110qdy interfaceC1562110qdy) {
            }

            @Override // X.InterfaceC1562910qfG
            public final boolean checkIsExists(String str, String str2, String str3) {
                return false;
            }

            @Override // X.InterfaceC1562910qfG
            public final String getGeckoOfflineDir(String str, String str2, String str3) {
                return "";
            }

            @Override // X.InterfaceC1562910qfG
            public final void LIZ(IResourceService iResourceService) {
                this.LIZ = iResourceService;
            }

            @Override // X.InterfaceC1562910qfG
            public final Map<String, String> getPreloadConfigs(String str, String str2) {
                return new LinkedHashMap();
            }
        });
        C1562160qe3 c1562160qe3 = new C1562160qe3("", listMutableListOf, geckoConfig);
        c1562160qe3.LJI = new InterfaceC1562310qeI() { // from class: X.0qeG
            @Override // X.InterfaceC1562310qeI
            public final void LIZ(String str, boolean z2, TaskConfig taskConfig, C1562760qf1 c1562760qf1) {
            }
        };
        this.LIZ = c1562160qe3;
        this.LIZIZ = new LinkedHashMap();
    }

    public final C1562160qe3 LIZ(IResourceService iResourceService) {
        if (iResourceService == null) {
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            C595820NIj.LIZ(LogLevel.E, "getConfig service is null,return placeholder", "ResLoaderConfigManager");
        }
        C1562160qe3 c1562160qe3 = (C1562160qe3) ((LinkedHashMap) this.LIZIZ).get(iResourceService);
        if (c1562160qe3 == null) {
            return this.LIZ;
        }
        return c1562160qe3;
    }
}
