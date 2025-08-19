package X;

import android.text.TextUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0ZHH, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZHH {
    public static final Map<String, Map<String, IModule.IFactory>> LIZ = new LinkedHashMap();
    public static final Map<String, C1219810hjs<String, IModule>> LIZIZ = new LinkedHashMap();
    public static final Map<String, C0ZHG> LIZJ = new LinkedHashMap();

    static {
        System.currentTimeMillis();
        ServiceManager.get();
        Set<IModule.IFactory> setCom_ss_android_ugc_aweme_discover_ui_feedcontainer_modules_page_module_IModule$IFactory = MonsterSingleTon.com_ss_android_ugc_aweme_discover_ui_feedcontainer_modules_page_module_IModule$IFactory(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_discover_ui_feedcontainer_modules_page_module_IModule$IFactory, "getServices(...)");
        for (IModule.IFactory iFactory : setCom_ss_android_ugc_aweme_discover_ui_feedcontainer_modules_page_module_IModule$IFactory) {
            String type = iFactory.getType();
            String id = iFactory.getId();
            LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
            Map linkedHashMap2 = (Map) linkedHashMap.get(type);
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
            }
            Intrinsics.checkNotNull(iFactory);
            linkedHashMap2.put(id, iFactory);
            linkedHashMap.put(type, linkedHashMap2);
        }
    }

    public static IModule LIZ(String pageIdentifier, String moduleType, String str) {
        Object obj;
        IModule iModuleCreate;
        IModule.IFactory iFactory;
        IModule.IFactory iFactory2;
        Intrinsics.checkNotNullParameter(pageIdentifier, "pageIdentifier");
        Intrinsics.checkNotNullParameter(moduleType, "moduleType");
        C1219810hjs c1219810hjs = (C1219810hjs) ((LinkedHashMap) LIZIZ).get(pageIdentifier);
        if (c1219810hjs != null) {
            TypeIntrinsics.asMutableMap(c1219810hjs.LIZ).remove(moduleType);
        }
        C0ZHG c0zhg = (C0ZHG) ((LinkedHashMap) LIZJ).get(pageIdentifier);
        if (c0zhg != null) {
            obj = c0zhg.LIZ.get(moduleType);
        } else {
            obj = null;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        Map map = (Map) linkedHashMap.get(moduleType);
        if (map != null && (iFactory2 = (IModule.IFactory) map.get(str)) != null) {
            iModuleCreate = iFactory2.create(obj);
            if (iModuleCreate == null) {
            }
            return iModuleCreate;
        }
        iModuleCreate = null;
        if (!TextUtils.isEmpty(str)) {
            Map map2 = (Map) linkedHashMap.get(moduleType);
            if (map2 == null || (iFactory = (IModule.IFactory) map2.get("")) == null) {
                return null;
            }
            return iFactory.create(obj);
        }
        return iModuleCreate;
    }
}
