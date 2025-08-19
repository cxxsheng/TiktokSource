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

/* renamed from: X.1I8X, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I8X extends BaseVideoQualityParams {
    public static final /* synthetic */ KProperty<Object>[] LIZLLL;
    public String LIZ;
    public String LIZIZ;
    public final C2382471I8c LIZJ;

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getProcessorName() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getStrategyName() {
        return this.LIZIZ;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1I8X.class, "quality", "getQuality()I", 0);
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

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1I8c] */
    public C1I8X(String processorName, String strategyName) {
        Intrinsics.checkNotNullParameter(processorName, "processorName");
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        this.LIZ = processorName;
        this.LIZIZ = strategyName;
        final int i = 0;
        this.LIZJ = new ObservableProperty<Integer>(i) { // from class: X.1I8c
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C1I8X c1i8x = this;
                String str = c1i8x.LIZ;
                String str2 = c1i8x.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.SourceStageRecordSceneSoftQualityOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.SourceStageRecordSceneSoftQualityOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
    }
}
