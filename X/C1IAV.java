package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.1IAV, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IAV extends BaseVideoQualityParams {
    public static final /* synthetic */ KProperty<Object>[] LJIIIIZZ;
    public String LIZ;
    public String LIZIZ;
    public final C1IAP LIZJ;
    public final C1IAQ LIZLLL;
    public final C1IAR LJ;
    public final C1IAS LJFF;
    public final C1IAT LJI;
    public final C1IAU LJII;

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getProcessorName() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getStrategyName() {
        return this.LIZIZ;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1IAV.class, "sourceWidth", "getSourceWidth()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1IAV.class, "sourceHeight", "getSourceHeight()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1IAV.class, "canvasWidth", "getCanvasWidth()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1IAV.class, "canvasHeight", "getCanvasHeight()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1IAV.class, "outputWidth", "getOutputWidth()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C1IAV.class, "outputHeight", "getOutputHeight()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        LJIIIIZZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6};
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

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1IAP] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1IAQ] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1IAR] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1IAS] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1IAT] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1IAU] */
    public C1IAV(String processorName, String strategyName) {
        Intrinsics.checkNotNullParameter(processorName, "processorName");
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        this.LIZ = processorName;
        this.LIZIZ = strategyName;
        final int i = -1;
        this.LIZJ = new ObservableProperty<Integer>(i) { // from class: X.1IAP
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C1IAV c1iav = this;
                String str = c1iav.LIZ;
                String str2 = c1iav.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.EditStageAllSceneVideoSizeOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.EditStageAllSceneVideoSizeOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.LIZLLL = new ObservableProperty<Integer>(i) { // from class: X.1IAQ
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C1IAV c1iav = this;
                String str = c1iav.LIZ;
                String str2 = c1iav.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.EditStageAllSceneVideoSizeOutput$special$$inlined$observable$2", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.EditStageAllSceneVideoSizeOutput$special$$inlined$observable$2", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.LJ = new ObservableProperty<Integer>(i) { // from class: X.1IAR
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C1IAV c1iav = this;
                String str = c1iav.LIZ;
                String str2 = c1iav.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.EditStageAllSceneVideoSizeOutput$special$$inlined$observable$3", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.EditStageAllSceneVideoSizeOutput$special$$inlined$observable$3", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.LJFF = new ObservableProperty<Integer>(i) { // from class: X.1IAS
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C1IAV c1iav = this;
                String str = c1iav.LIZ;
                String str2 = c1iav.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.EditStageAllSceneVideoSizeOutput$special$$inlined$observable$4", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.EditStageAllSceneVideoSizeOutput$special$$inlined$observable$4", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.LJI = new ObservableProperty<Integer>(i) { // from class: X.1IAT
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C1IAV c1iav = this;
                String str = c1iav.LIZ;
                String str2 = c1iav.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.EditStageAllSceneVideoSizeOutput$special$$inlined$observable$5", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.EditStageAllSceneVideoSizeOutput$special$$inlined$observable$5", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.LJII = new ObservableProperty<Integer>(i) { // from class: X.1IAU
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C1IAV c1iav = this;
                String str = c1iav.LIZ;
                String str2 = c1iav.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.EditStageAllSceneVideoSizeOutput$special$$inlined$observable$6", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.EditStageAllSceneVideoSizeOutput$special$$inlined$observable$6", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
    }
}
