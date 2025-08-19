package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ml.llm.ab.SmartClientLLMConfig;
import com.ss.android.ugc.aweme.ml.llm.service.SmartClientLLMServiceImpl;
import com.ugc.android.clientai.lang.exception.LangModelException;
import java.io.File;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13JN, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JN implements C13JZ {
    public final String LIZ;
    public final SmartClientLLMConfig.ResourceConfig LIZIZ;
    public String LIZJ;
    public LangModelException LIZLLL;
    public final /* synthetic */ SmartClientLLMServiceImpl LJ;

    @Override // X.C13JZ
    public final void LIZIZ(C780100Uc9 usage) {
        Intrinsics.checkNotNullParameter(usage, "usage");
        this.LIZLLL = null;
        this.LIZJ = null;
        boolean zLJIILLIIL = this.LJ.LJIILLIIL(this.LIZ);
        Pair<String, Map<String, String>> pairLIZ = usage.LIZ(MapsKt__MapsKt.plus(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_model_ready", String.valueOf(zLJIILLIIL))), this.LJ.LJIILJJIL(this.LIZ)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(pairLIZ.getFirst(), pairLIZ.getSecond(), "com.ss.android.ugc.aweme.ml.llm.service.SmartClientLLMServiceImpl", "com.ss.android.ugc.aweme.ml.llm.service.SmartClientLLMServiceImpl$DeviceModelListener", "onModelLoaded", "(Lcom/ugc/android/clientai/lang/component/monitor/LangUsage;)V", "0");
    }

    @Override // X.C13JZ
    public final void LIZ(String message, LangModelException langModelException) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZLLL = langModelException;
        this.LIZJ = message;
        String modelName = this.LIZIZ.getModelName();
        if (modelName == null) {
            modelName = "";
        }
        SmartClientLLMServiceImpl smartClientLLMServiceImpl = this.LJ;
        boolean zLJIILLIIL = smartClientLLMServiceImpl.LJIILLIIL(this.LIZ);
        File fileLIZIZ = C13JS.LIZIZ(this.LIZ, modelName);
        if (fileLIZIZ != null) {
            lValueOf = Long.valueOf(fileLIZIZ.length());
        } else {
            lValueOf = null;
        }
        Pair<String, Map<String, String>> pairLIZ = new C780100Uc9(!zLJIILLIIL ? 1 : 0, langModelException.getDuration(), false, "bytenn", modelName, langModelException.getMessage()).LIZ(MapsKt__MapsKt.plus(MapsKt__MapsKt.mapOf(TuplesKt.to("is_model_ready", String.valueOf(zLJIILLIIL)), TuplesKt.to("model_size", String.valueOf(lValueOf))), smartClientLLMServiceImpl.LJIILJJIL(this.LIZ)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(pairLIZ.getFirst(), pairLIZ.getSecond(), "com.ss.android.ugc.aweme.ml.llm.service.SmartClientLLMServiceImpl", "com.ss.android.ugc.aweme.ml.llm.service.SmartClientLLMServiceImpl$DeviceModelListener", "onError", "(Ljava/lang/String;Lcom/ugc/android/clientai/lang/exception/LangModelException;)V", "0");
    }

    public C13JN(SmartClientLLMServiceImpl smartClientLLMServiceImpl, String scene, SmartClientLLMConfig.ResourceConfig resourceConfig) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(resourceConfig, "resourceConfig");
        this.LJ = smartClientLLMServiceImpl;
        this.LIZ = scene;
        this.LIZIZ = resourceConfig;
    }
}
