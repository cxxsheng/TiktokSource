package X;

import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.NLEGlobalABConfig;
import com.bytedance.ies.nle.editor_jni.NLEMediaABConfig;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEVEGlobalConfig;
import com.bytedance.ies.nle.editor_jni.NLEVEUserConfig;
import com.ss.android.vesdk.VEUserConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f02, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114510f02 {
    public static final /* synthetic */ int LIZ = 0;

    public static NLEMediaConfig LIZ(String rootDir, boolean z) {
        NLEVEUserConfig nLEVEUserConfigLJII;
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        NLEGlobalABConfig nLEGlobalABConfigLIZIZ = NLEGlobalABConfig.LIZIZ();
        Object obj = ExperimentEntityUtiilKt.setting("enable_nle_lock_store", Boolean.class, Boolean.FALSE, Setting.INSTANCE.isSticky());
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        nLEGlobalABConfigLIZIZ.LIZJ(((Boolean) obj).booleanValue());
        NLEMediaConfig nLEMediaConfig = new NLEMediaConfig();
        nLEMediaConfig.LJIIZILJ(rootDir);
        NLEMediaABConfig nLEMediaABConfigLJFF = nLEMediaConfig.LJFF();
        if (nLEMediaABConfigLJFF != null) {
            nLEMediaABConfigLJFF.LIZLLL();
        }
        NLEMediaABConfig nLEMediaABConfigLJFF2 = nLEMediaConfig.LJFF();
        if (nLEMediaABConfigLJFF2 != null) {
            nLEMediaABConfigLJFF2.LIZ(C014Z.LIZ());
        }
        NLEMediaABConfig nLEMediaABConfigLJFF3 = nLEMediaConfig.LJFF();
        if (nLEMediaABConfigLJFF3 != null) {
            nLEMediaABConfigLJFF3.LIZJ();
        }
        nLEMediaConfig.LJIIIZ(true);
        nLEMediaConfig.LJIIJ(ABManager.getInstance().getBooleanValue(true, "edit_nle_enable_get_state_lock", 31744, true));
        nLEMediaConfig.LJIIIIZZ(true);
        nLEMediaConfig.LJIILIIL();
        nLEMediaConfig.LJIIL(z);
        nLEMediaConfig.LJIILJJIL(ABManager.getInstance().getBooleanValue(true, "NLE_init_lock_enable", 31744, false));
        VEUserConfig vEUserConfig = new VEUserConfig();
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_LoadImageOptimize, Boolean.TRUE));
        VEUserConfig.VEUserConfigItem<?>[] configItems = vEUserConfig.getConfigItems();
        if (configItems != null) {
            for (VEUserConfig.VEUserConfigItem<?> vEUserConfigItem : configItems) {
                Object value = vEUserConfigItem.getValue();
                if (value instanceof Boolean) {
                    NLEVEUserConfig nLEVEUserConfigLJII2 = nLEMediaConfig.LJII();
                    if (nLEVEUserConfigLJII2 != null) {
                        nLEVEUserConfigLJII2.LIZIZ(vEUserConfigItem.id.value(), ((Boolean) value).booleanValue());
                    }
                } else if ((value instanceof Integer) && (nLEVEUserConfigLJII = nLEMediaConfig.LJII()) != null) {
                    nLEVEUserConfigLJII.LIZ(((Number) value).intValue(), vEUserConfigItem.id.value());
                }
            }
        }
        nLEMediaConfig.LJII().LIZIZ("veabtest_force_render_effect_filter_for_first_three_frames", true);
        nLEMediaConfig.LJII().LIZIZ("veabtest_enable_composer_save_in_the_ve_model", true);
        NLEVEGlobalConfig nLEVEGlobalConfigLJI = nLEMediaConfig.LJI();
        if (nLEVEGlobalConfigLJI != null) {
            nLEVEGlobalConfigLJI.LIZIZ();
        }
        nLEMediaConfig.LJII().LIZIZ("veabtest_fixAudioDriveEOS", true);
        return nLEMediaConfig;
    }
}
