package X;

import android.content.Context;
import com.byted.mgl.merge.service.api.optimize.cpu.IMglOptimizeCpuService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.jato.JatoListener;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0gSp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170800gSp implements IMglOptimizeCpuService {
    @Override // com.byted.mgl.merge.service.api.optimize.cpu.IMglOptimizeCpuService
    public final void bindBigCore() {
        Jato.bindBigCore();
    }

    @Override // com.byted.mgl.merge.service.api.optimize.cpu.IMglOptimizeCpuService
    public final void resetCoreBind() {
        Jato.resetCoreBind();
    }

    @Override // com.byted.mgl.merge.service.api.optimize.cpu.IMglOptimizeCpuService
    public final void initCpuSetter(Context context, boolean z, ExecutorService executorService) {
        Jato.init(context, z, new JatoListener() { // from class: X.02QV
            @Override // com.bytedance.common.jato.JatoListener
            public final void onDebugInfo(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDebugInfo = ");
                sb.append(str);
                BdpLogger.d("BdpCpuSetService", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.common.jato.JatoListener
            public final void onErrorInfo(String str, Throwable th) {
                String message;
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onErrorInfo = ");
                sb.append(str);
                sb.append(" error =");
                if (th == null) {
                    message = "";
                } else {
                    message = th.getMessage();
                }
                sb.append(message);
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.e("BdpCpuSetService", objArr);
            }
        }, executorService);
        Jato.preloadCpusetInfo();
    }
}
