package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.constant.AS_ENCODE_PROFILE;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.1IAM, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IAM extends BaseVideoQualityParams {
    public static final /* synthetic */ KProperty<Object>[] LIZLLL;
    public String LIZ;
    public String LIZIZ;
    public final C1IAL LIZJ;

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getProcessorName() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getStrategyName() {
        return this.LIZIZ;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1IAM.class, "profile", "getProfile()Lcom/ss/android/ugc/asve/constant/AS_ENCODE_PROFILE;", 0);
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

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1IAL] */
    public C1IAM(String processorName, String strategyName) {
        Intrinsics.checkNotNullParameter(processorName, "processorName");
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        this.LIZ = processorName;
        this.LIZIZ = strategyName;
        final AS_ENCODE_PROFILE as_encode_profile = AS_ENCODE_PROFILE.AS_ENCODE_PROFILE_UNKNOWN;
        this.LIZJ = new ObservableProperty<AS_ENCODE_PROFILE>(as_encode_profile) { // from class: X.1IAL
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, AS_ENCODE_PROFILE as_encode_profile2, AS_ENCODE_PROFILE as_encode_profile3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                C1IAM c1iam = this;
                String str = c1iam.LIZ;
                String str2 = c1iam.LIZIZ;
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(AS_ENCODE_PROFILE.class)) {
                        json = String.valueOf(as_encode_profile2);
                    } else {
                        json = CukaieManifest.LJ().toJson(as_encode_profile2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.processor2.SourceStageRecordSceneEncodeProfileOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(AS_ENCODE_PROFILE.class)) {
                        json2 = String.valueOf(as_encode_profile3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(as_encode_profile3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.processor2.SourceStageRecordSceneEncodeProfileOutput$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", str, ':', str2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
    }
}
