package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0Tg7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757080Tg7 extends BaseVideoQualityParams {
    public static final /* synthetic */ KProperty<Object>[] LJI;
    public String LIZ;
    public String LIZIZ;
    public final C1I9E LIZJ;
    public final C1I9D LIZLLL;
    public final C1I9F LJ;
    public final C1I9G LJFF;

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getProcessorName() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getStrategyName() {
        return this.LIZIZ;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C757080Tg7.class, "hasConfig", "getHasConfig()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C757080Tg7.class, "width", "getWidth()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C757080Tg7.class, "compileSettings", "getCompileSettings()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C757080Tg7.class, "isHardEncode", "isHardEncode()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        LJI = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4};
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

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1I9E] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1I9D] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1I9F] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1I9G] */
    public C757080Tg7(String processorName, String strategyName) {
        Intrinsics.checkNotNullParameter(processorName, "processorName");
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        this.LIZ = processorName;
        this.LIZIZ = strategyName;
        final Boolean bool = Boolean.FALSE;
        this.LIZJ = new ObservableProperty<Boolean>(bool) { // from class: X.1I9E
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C757080Tg7 c757080Tg7 = this;
                String str = c757080Tg7.LIZ;
                String str2 = c757080Tg7.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json = String.valueOf(bool2);
                    } else {
                        json = CukaieManifest.LJ().toJson(bool2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.SourceStageTemplateSceneCutsameMinSizeOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.SourceStageTemplateSceneCutsameMinSizeOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final Integer numValueOf = Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W);
        this.LIZLLL = new ObservableProperty<Integer>(numValueOf) { // from class: X.1I9D
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C757080Tg7 c757080Tg7 = this;
                String str = c757080Tg7.LIZ;
                String str2 = c757080Tg7.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.SourceStageTemplateSceneCutsameMinSizeOutput$special$$inlined$observable$2", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.SourceStageTemplateSceneCutsameMinSizeOutput$special$$inlined$observable$2", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.LJ = new ObservableProperty<String>() { // from class: X.1I9F
            {
                super("");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C757080Tg7 c757080Tg7 = this.a;
                String str3 = c757080Tg7.LIZ;
                String str4 = c757080Tg7.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(String.class)) {
                        json = String.valueOf(str);
                    } else {
                        json = CukaieManifest.LJ().toJson(str);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.SourceStageTemplateSceneCutsameMinSizeOutput$special$$inlined$observable$3", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(String.class)) {
                        json2 = String.valueOf(str2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(str2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.SourceStageTemplateSceneCutsameMinSizeOutput$special$$inlined$observable$3", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str3, ':', str4, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.LJFF = new ObservableProperty<Boolean>(bool) { // from class: X.1I9G
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C757080Tg7 c757080Tg7 = this;
                String str = c757080Tg7.LIZ;
                String str2 = c757080Tg7.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json = String.valueOf(bool2);
                    } else {
                        json = CukaieManifest.LJ().toJson(bool2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.SourceStageTemplateSceneCutsameMinSizeOutput$special$$inlined$observable$4", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.SourceStageTemplateSceneCutsameMinSizeOutput$special$$inlined$observable$4", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
    }
}
