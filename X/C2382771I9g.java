package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.1I9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2382771I9g extends BaseVideoQualityParams {
    public static final /* synthetic */ KProperty<Object>[] LIZLLL;
    public String LIZ;
    public String LIZIZ;
    public final C2382761I9f LIZJ;

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getProcessorName() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getStrategyName() {
        return this.LIZIZ;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C2382771I9g.class, "renderSize", "getRenderSize()Lcom/ss/android/ugc/aweme/videoquality/model/CompileConfigResolution;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZLLL = new KProperty[]{mutablePropertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final void setProcessorName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final void setStrategyName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1I9f] */
    public C2382771I9g(String processorName, String strategyName) {
        Intrinsics.checkNotNullParameter(processorName, "processorName");
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        this.LIZ = processorName;
        this.LIZIZ = strategyName;
        final CompileConfigResolution compileConfigResolution = new CompileConfigResolution(576, 1024);
        this.LIZJ = new ObservableProperty<CompileConfigResolution>(compileConfigResolution) { // from class: X.1I9f
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, CompileConfigResolution compileConfigResolution2, CompileConfigResolution compileConfigResolution3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C2382771I9g c2382771I9g = this;
                String str = c2382771I9g.LIZ;
                String str2 = c2382771I9g.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(CompileConfigResolution.class)) {
                        json = String.valueOf(compileConfigResolution2);
                    } else {
                        json = CukaieManifest.LJ().toJson(compileConfigResolution2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.SourceStageRecordSceneRenderSizeOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(CompileConfigResolution.class)) {
                        json2 = String.valueOf(compileConfigResolution3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(compileConfigResolution3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.SourceStageRecordSceneRenderSizeOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
    }
}
