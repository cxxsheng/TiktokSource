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

/* renamed from: X.1I9u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2382911I9u extends BaseVideoQualityParams {
    public static final /* synthetic */ KProperty<Object>[] LJ;
    public String LIZ;
    public String LIZIZ;
    public final C2382901I9t LIZJ;
    public final C2382921I9v LIZLLL;

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getProcessorName() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getStrategyName() {
        return this.LIZIZ;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C2382911I9u.class, "outputSize", "getOutputSize()Lcom/ss/android/ugc/aweme/videoquality/model/CompileConfigResolution;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C2382911I9u.class, "fillModel", "getFillModel()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LJ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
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

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1I9t] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1I9v] */
    public C2382911I9u(String processorName, String strategyName) {
        Intrinsics.checkNotNullParameter(processorName, "processorName");
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        this.LIZ = processorName;
        this.LIZIZ = strategyName;
        final CompileConfigResolution compileConfigResolution = new CompileConfigResolution(576, 1024);
        this.LIZJ = new ObservableProperty<CompileConfigResolution>(compileConfigResolution) { // from class: X.1I9t
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, CompileConfigResolution compileConfigResolution2, CompileConfigResolution compileConfigResolution3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C2382911I9u c2382911I9u = this;
                String str = c2382911I9u.LIZ;
                String str2 = c2382911I9u.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(CompileConfigResolution.class)) {
                        json = String.valueOf(compileConfigResolution2);
                    } else {
                        json = CukaieManifest.LJ().toJson(compileConfigResolution2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.SourceStageTemplateSceneClassicMaxSizeOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.SourceStageTemplateSceneClassicMaxSizeOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final int i = 1;
        this.LIZLLL = new ObservableProperty<Integer>(i) { // from class: X.1I9v
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C2382911I9u c2382911I9u = this;
                String str = c2382911I9u.LIZ;
                String str2 = c2382911I9u.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.SourceStageTemplateSceneClassicMaxSizeOutput$special$$inlined$observable$2", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json2 = String.valueOf(num2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(num2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.SourceStageTemplateSceneClassicMaxSizeOutput$special$$inlined$observable$2", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
    }
}
