package X;

import com.ss.android.ugc.aweme.ml.llm.ab.SmartClientLLMConfig;
import com.ss.android.ugc.aweme.ml.llm.service.SmartClientLLMServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ugc.android.clientai.lang.forward.ByteLangDeviceExecution;
import java.util.Map;

/* renamed from: X.13JQ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JQ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SmartClientLLMServiceImpl a;
    public final /* synthetic */ String b;

    public C13JQ(SmartClientLLMServiceImpl smartClientLLMServiceImpl, String str) {
        this.a = smartClientLLMServiceImpl;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map<String, SmartClientLLMConfig.SceneConfig> sceneConfigMap;
        SmartClientLLMConfig.SceneConfig sceneConfig;
        SmartClientLLMConfig smartClientLLMConfig = this.a.f;
        if (smartClientLLMConfig != null && (sceneConfigMap = smartClientLLMConfig.getSceneConfigMap()) != null && (sceneConfig = sceneConfigMap.get(this.b)) != null) {
            SmartClientLLMConfig.ResourceConfig resourceConfig = sceneConfig.getResourceConfig();
            SmartClientLLMConfig.EngineConfig engineConfig = sceneConfig.getEngineConfig();
            if (resourceConfig != null && engineConfig != null) {
                ByteLangDeviceExecution byteLangDeviceExecutionLJIILL = this.a.g.get(this.b);
                if (byteLangDeviceExecutionLJIILL == null) {
                    byteLangDeviceExecutionLJIILL = this.a.LJIILL(this.b, resourceConfig, engineConfig);
                }
                synchronized (byteLangDeviceExecutionLJIILL) {
                    byteLangDeviceExecutionLJIILL.LIZJ();
                }
            }
        }
    }
}
