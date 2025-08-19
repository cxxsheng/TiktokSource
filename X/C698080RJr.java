package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHd;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHdPlan;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.vesdk.VEConfigCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RJr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698080RJr {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJFF() {
        if (ToolsRecordTakePhotoHd.LIZ() && ToolsRecordTakePhotoHdPlan.LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        if (!ToolsRecordTakePhotoHd.LIZ() || ((Number) ToolsRecordTakePhotoHdPlan.LIZ.getValue()).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature2;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Creation creation = shortVideoContext.U6;
        if ((creation != null && (featureConfig2 = creation.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature2 = pageCamera2.getFeature()) != null && Intrinsics.areEqual(feature2.getDisableCameraGl(), Boolean.TRUE)) || C701330RWe.LJJJJI(shortVideoContext)) {
            return false;
        }
        Creation creation2 = shortVideoContext.U6;
        if ((creation2 != null && (featureConfig = creation2.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && Intrinsics.areEqual(feature.getCanUseGlCache(), Boolean.FALSE)) || !((Boolean) VEConfigCenter.getInstance().getValue("ve_shared_egl_context_for_camera_texture_to_editor").getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(String str, Boolean bool, Integer num, String str2, String str3, boolean z, boolean z2, boolean z3, String shootFor) {
        Intrinsics.checkNotNullParameter(shootFor, "shootFor");
        LIZJ(str, bool, num, z, z2, z3, str2, str3, shootFor, "");
    }

    public static void LIZJ(final String str, final Boolean bool, final Integer num, final boolean z, final boolean z2, final boolean z3, final String str2, final String str3, final String shootFor, final String errorReason) {
        Intrinsics.checkNotNullParameter(shootFor, "shootFor");
        Intrinsics.checkNotNullParameter(errorReason, "errorReason");
        CreativeMonitorExperiment.LJII("tool_performance_shoot_photo_event", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.photo.jump.events.ShootMonitor$monitor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shootBy", str);
                creativeMobEvent.appendParam("success", bool);
                Integer num2 = num;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = -2;
                }
                creativeMobEvent.appendParam("ret", iIntValue);
                creativeMobEvent.appendParam("is_infini", z ? 1 : 0);
                creativeMobEvent.appendParam("with_effect", z2 ? 1 : 0);
                creativeMobEvent.appendParam("from_gl_cache_error", z3 ? 1 : 0);
                creativeMobEvent.appendParam("shoot_for", shootFor);
                creativeMobEvent.appendParam("error_reason", errorReason);
                creativeMobEvent.appendParam("effect_id", str2);
                creativeMobEvent.appendParam("aigc_type", str3);
                return Unit.INSTANCE;
            }
        });
    }
}
