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

/* renamed from: X.0Tg8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757090Tg8 extends BaseVideoQualityParams {
    public static final /* synthetic */ KProperty<Object>[] LJ;
    public String LIZ;
    public String LIZIZ;
    public final C2382481I8d LIZJ;
    public final C2382491I8e LIZLLL;

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getProcessorName() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getStrategyName() {
        return this.LIZIZ;
    }

    public final CompileConfigResolution getOutputSize() {
        return getValue(this, LJ[1]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C757090Tg8.class, "noMoreCheck", "getNoMoreCheck()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C757090Tg8.class, "outputSize", "getOutputSize()Lcom/ss/android/ugc/aweme/videoquality/model/CompileConfigResolution;", 0);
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

    public final void setOutputSize(CompileConfigResolution compileConfigResolution) {
        Intrinsics.checkNotNullParameter(compileConfigResolution, "<set-?>");
        setValue(this, LJ[1], compileConfigResolution);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1I8d] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1I8e] */
    public C757090Tg8(String processorName, String strategyName) {
        Intrinsics.checkNotNullParameter(processorName, "processorName");
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        this.LIZ = processorName;
        this.LIZIZ = strategyName;
        final Boolean bool = Boolean.FALSE;
        this.LIZJ = new ObservableProperty<Boolean>(bool) { // from class: X.1I8d
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C757090Tg8 c757090Tg8 = this;
                String str = c757090Tg8.LIZ;
                String str2 = c757090Tg8.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json = String.valueOf(bool2);
                    } else {
                        json = CukaieManifest.LJ().toJson(bool2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.pro13.PublishStageAllSceneOutputSizeOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json2 = String.valueOf(bool3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(bool3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.pro13.PublishStageAllSceneOutputSizeOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final CompileConfigResolution compileConfigResolution = new CompileConfigResolution(576, 1024);
        this.LIZLLL = new ObservableProperty<CompileConfigResolution>(compileConfigResolution) { // from class: X.1I8e
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, CompileConfigResolution compileConfigResolution2, CompileConfigResolution compileConfigResolution3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C757090Tg8 c757090Tg8 = this;
                String str = c757090Tg8.LIZ;
                String str2 = c757090Tg8.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(CompileConfigResolution.class)) {
                        json = String.valueOf(compileConfigResolution2);
                    } else {
                        json = CukaieManifest.LJ().toJson(compileConfigResolution2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.pro13.PublishStageAllSceneOutputSizeOutput$special$$inlined$observable$2", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.pro13.PublishStageAllSceneOutputSizeOutput$special$$inlined$observable$2", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
    }
}
