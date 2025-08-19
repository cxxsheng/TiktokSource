package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ml.llm.ab.SmartClientLLMConfig;
import com.ss.android.ugc.aweme.ml.llm.service.SmartClientLLMServiceImpl;
import com.ugc.android.clientai.lang.exception.LangForwardException;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13JO, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JO implements C13JY {
    public final String LIZ;
    public final SmartClientLLMConfig.ResourceConfig LIZIZ;
    public String LIZJ;
    public LangForwardException LIZLLL;
    public final /* synthetic */ SmartClientLLMServiceImpl LJ;

    @Override // X.C13JY
    public final void LIZIZ(C780120UcB usage) {
        Intrinsics.checkNotNullParameter(usage, "usage");
        this.LIZLLL = null;
        this.LIZJ = null;
        Pair<String, Map<String, String>> pairLIZ = usage.LIZ(this.LJ.LJIILJJIL(this.LIZ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(pairLIZ.getFirst(), pairLIZ.getSecond(), "com.ss.android.ugc.aweme.ml.llm.service.SmartClientLLMServiceImpl", "com.ss.android.ugc.aweme.ml.llm.service.SmartClientLLMServiceImpl$DeviceForwardListener", "onForwardingFinish", "(Lcom/ugc/android/clientai/lang/component/monitor/LangUsage;)V", "0");
    }

    @Override // X.C13JY
    public final void LIZ(LangForwardException langForwardException) {
        SmartClientLLMServiceImpl smartClientLLMServiceImpl = this.LJ;
        this.LIZLLL = langForwardException;
        this.LIZJ = "forward failed";
        String modelName = this.LIZIZ.getModelName();
        if (modelName == null) {
            modelName = "";
        }
        Pair<String, Map<String, String>> pairLIZ = new C780120UcB("bytenn", modelName, -1L, langForwardException.getDuration(), false, "", -1, langForwardException.getMessage(), 0).LIZ(smartClientLLMServiceImpl.LJIILJJIL(this.LIZ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(pairLIZ.getFirst(), pairLIZ.getSecond(), "com.ss.android.ugc.aweme.ml.llm.service.SmartClientLLMServiceImpl", "com.ss.android.ugc.aweme.ml.llm.service.SmartClientLLMServiceImpl$DeviceForwardListener", "onError", "(Ljava/lang/String;Lcom/ugc/android/clientai/lang/exception/LangForwardException;)V", "0");
    }

    public C13JO(SmartClientLLMServiceImpl smartClientLLMServiceImpl, String scene, SmartClientLLMConfig.ResourceConfig resourceConfig) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(resourceConfig, "resourceConfig");
        this.LJ = smartClientLLMServiceImpl;
        this.LIZ = scene;
        this.LIZIZ = resourceConfig;
    }
}
