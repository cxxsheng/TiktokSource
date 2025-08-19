package X;

import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.service.IResourceService;
import java.util.List;
import java.util.Map;

/* renamed from: X.0qfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1562910qfG {
    void LIZ(IResourceService iResourceService);

    void LIZIZ(TaskConfig taskConfig, List<String> list, InterfaceC1562110qdy interfaceC1562110qdy);

    boolean checkIsExists(String str, String str2, String str3);

    String getGeckoOfflineDir(String str, String str2, String str3);

    Map<String, String> getPreloadConfigs(String str, String str2);
}
