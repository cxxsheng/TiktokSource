package X;

import android.app.Application;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleModel;
import com.lynx.tasm.LynxBackgroundRuntimeOptions;
import com.lynx.tasm.LynxGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IYJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IYJ {
    public static C0IYG LIZIZ;
    public static final Application LIZ = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    public static final Object LIZJ = new Object();

    public static C0IYG LIZ(String str, IBaseBundleModel iBaseBundleModel) {
        if (iBaseBundleModel == null) {
            MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
            Application applicationContext = LIZ;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            miniAppBaseBundleManager.getClass();
            iBaseBundleModel = MiniAppBaseBundleManager.LIZJ(applicationContext, false).getBaseBundleModel();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(iBaseBundleModel.getFile("tma-core-lynx.js").getAbsolutePath());
        String strRelease = StringBuilderCache.release(sb);
        LynxGroup.LynxGroupBuilder lynxGroupBuilder = new LynxGroup.LynxGroupBuilder();
        lynxGroupBuilder.setGroupName("miniapp");
        lynxGroupBuilder.setEnableCanvas(true);
        lynxGroupBuilder.setPreloadJSPaths(new String[]{strRelease});
        LynxGroup lynxGroupBuild = lynxGroupBuilder.build();
        LynxBackgroundRuntimeOptions lynxBackgroundRuntimeOptions = new LynxBackgroundRuntimeOptions();
        lynxBackgroundRuntimeOptions.setLynxGroup(lynxGroupBuild);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("createLynxJSRuntime： ");
        sb2.append(lynxGroupBuild.getID());
        sb2.append(" from:");
        sb2.append(str);
        sb2.append(" baseBundle:");
        sb2.append(iBaseBundleModel.getVersionInfo().getUpdateVersionInt());
        BdpLogger.i("LynxJsRuntimeCache", StringBuilderCache.release(sb2));
        Application applicationContext2 = LIZ;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        String id = lynxGroupBuild.getID();
        Intrinsics.checkNotNullExpressionValue(id, "lynxGroup.id");
        C0IYG c0iyg = new C0IYG(applicationContext2, lynxBackgroundRuntimeOptions, id, iBaseBundleModel.getVersionInfo().getUpdateVersionInt());
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c0iyg.LJ = str;
        return c0iyg;
    }

    public static void LIZIZ(String appID, String from, IBaseBundleModel iBaseBundleModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(appID, "appID");
        Intrinsics.checkNotNullParameter(from, "from");
        if (DebugUtil.DEBUG) {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadLynxJsRuntime: appID: ");
            sb.append(appID);
            sb.append(" from: ");
            sb.append(from);
            sb.append(" hasCache: ");
            if (LIZIZ != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.i("LynxJsRuntimeCache", objArr);
        }
        synchronized (LIZJ) {
            C0IYG c0iyg = LIZIZ;
            if (c0iyg != null) {
                if (iBaseBundleModel == null || c0iyg.LIZJ == iBaseBundleModel.getVersionInfo().getUpdateVersionInt()) {
                    return;
                }
            } else {
                c0iyg = null;
            }
            LIZIZ = LIZ(from, iBaseBundleModel);
            if (c0iyg != null) {
                c0iyg.destroy();
            }
        }
    }
}
