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

/* renamed from: X.1IA8, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IA8 extends BaseVideoQualityParams {
    public static final /* synthetic */ KProperty<Object>[] LIZLLL;
    public String LIZ;
    public String LIZIZ;
    public final C1IA7 LIZJ;

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getProcessorName() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getStrategyName() {
        return this.LIZIZ;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1IA8.class, "isHardEncode", "isHardEncode()Z", 0);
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

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1IA7] */
    public C1IA8(String processorName, String strategyName) {
        Intrinsics.checkNotNullParameter(processorName, "processorName");
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        this.LIZ = processorName;
        this.LIZIZ = strategyName;
        final Boolean bool = Boolean.TRUE;
        this.LIZJ = new ObservableProperty<Boolean>(bool) { // from class: X.1IA7
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C1IA8 c1ia8 = this;
                String str = c1ia8.LIZ;
                String str2 = c1ia8.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json = String.valueOf(bool2);
                    } else {
                        json = CukaieManifest.LJ().toJson(bool2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.SourceStageRecordSceneVideoEncodeOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.SourceStageRecordSceneVideoEncodeOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
    }
}
