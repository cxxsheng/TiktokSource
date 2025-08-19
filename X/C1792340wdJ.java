package X;

import android.app.Application;
import com.bytedance.bdp.app.miniapp.krypton.KryptonCanvasRenderer;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.business.ui.CanvasRenderEngineType;
import com.tt.miniapp.business.ui.ICanvasRenderEngineTypeService;
import com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer;
import com.tt.miniapp.component.nativeview.canvas.BdpCanvasEnvService;
import com.tt.miniapp.component.nativeview.canvas.SonicCanvasRenderer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792340wdJ implements BdpCanvasEnvService {
    @Override // com.tt.miniapp.component.nativeview.canvas.BdpCanvasEnvService
    public final AbsCanvasRenderer getImpl(BdpAppContext appContext, CanvasRenderEngineType canvasRenderEngineType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (canvasRenderEngineType == null) {
            canvasRenderEngineType = ((ICanvasRenderEngineTypeService) BdpManager.getInst().getService(ICanvasRenderEngineTypeService.class)).getCustomEngineType(appContext);
        }
        if (DebugUtil.isLocalTest()) {
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Application applicationContext = appContext.getApplicationContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canvas using ");
            sb.append(canvasRenderEngineType);
            toastUtils.showToast(applicationContext, StringBuilderCache.release(sb), 0);
        }
        if (canvasRenderEngineType == CanvasRenderEngineType.KRYPTON) {
            BdpLogger.i("BdpCanvasServiceImpl", "canvas use engine: krypton");
            return new KryptonCanvasRenderer(appContext);
        }
        BdpLogger.i("BdpCanvasServiceImpl", "canvas use engine: sonic");
        return new SonicCanvasRenderer(appContext);
    }
}
