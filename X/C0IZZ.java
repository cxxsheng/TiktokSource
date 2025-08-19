package X;

import com.bytedance.aweme.open.commonbasic.IModuleService;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.report.pagetimeline.RouteType;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IZZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IZZ {
    public static final C0IZZ LIZ = new C0IZZ();
    public static Map<RenderType, ? extends C0IZX> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final Map<RenderType, C0IZX> LIZ() {
        Map map = LIZIZ;
        Map map2 = map;
        if (map == null) {
            synchronized (LIZ) {
                Map map3 = LIZIZ;
                if (map3 != null) {
                    return map3;
                }
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                C0IZW c0izw = new C0IZW();
                concurrentHashMap.put(c0izw.LIZ, c0izw);
                List<AppBaseModule> expandAppBaseModuleList = ((IModuleService) BdpManager.getInst().getService(IModuleService.class)).getExpandAppBaseModuleList();
                if (expandAppBaseModuleList != null) {
                    for (AppBaseModule appBaseModule : expandAppBaseModuleList) {
                        if (appBaseModule instanceof AbstractC472750IZa) {
                            C484380IsL c484380IsLLIZ = ((AbstractC472750IZa) appBaseModule).LIZ();
                            concurrentHashMap.put(c484380IsLLIZ.LIZIZ, c484380IsLLIZ);
                        }
                    }
                }
                LIZIZ = concurrentHashMap;
                map2 = concurrentHashMap;
            }
        }
        return map2;
    }

    @JvmStatic
    public static final C0IZX LIZJ(RenderType renderType) {
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        return LIZ().get(renderType);
    }

    @JvmStatic
    public static final void LIZIZ(String pageUrl, MiniAppFileDao fileDao, String preloadId, MiniAppContext miniAppContext, String str) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        PageRouteParams pageRouteParamsCreate = PageRouteParams.Companion.create(RouteType.Launch.INSTANCE, pageUrl, str, fileDao.metaInfo);
        C0IZX c0izxLIZJ = LIZJ(pageRouteParamsCreate.renderType);
        if (c0izxLIZJ != null) {
            c0izxLIZJ.LIZLLL(pageRouteParamsCreate, fileDao, preloadId, miniAppContext, PreloadEntryType.PreloadApp.INSTANCE);
        }
    }
}
