package Y;

import X.C20641115j4;
import android.content.DialogInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.ui.csr.ColorCorrectionSettingActivity;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectManager;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectType;
import com.ss.ugc.aweme.large_font_mode_impl.dialog.SwitchFontModeDialog;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ACListenerS52S0110000_42 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS52S0110000_42(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }

    public static final void onClick$1(ACListenerS52S0110000_42 aCListenerS52S0110000_42, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        DmtSettingSwitch dmtSettingSwitch = ((SwitchFontModeDialog) aCListenerS52S0110000_42.l0).f80switch;
        if (dmtSettingSwitch != null) {
            dmtSettingSwitch.setCheckedWithoutAnimator(!aCListenerS52S0110000_42.z1);
        }
    }

    public static final void onClick$0(ACListenerS52S0110000_42 aCListenerS52S0110000_42, DialogInterface dialogInterface, int i) {
        ColorEffectType toModeType;
        if (aCListenerS52S0110000_42.z1) {
            ColorCorrectionSettingActivity colorCorrectionSettingActivity = (ColorCorrectionSettingActivity) aCListenerS52S0110000_42.l0;
            ViewExtensionsKt.LJIIIIZZ(colorCorrectionSettingActivity.c4());
            ColorEffectManager colorEffectManagerA4 = colorCorrectionSettingActivity.a4();
            ColorEffectType colorEffectType = ColorEffectType.EFFECT_ORIGIN_COLOR;
            ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(colorCorrectionSettingActivity, 520);
            ALambdaS873S0100000_42 aLambdaS873S0100000_422 = new ALambdaS873S0100000_42(colorCorrectionSettingActivity, 521);
            colorEffectManagerA4.getClass();
            ColorEffectManager.LIZLLL(colorEffectType, 0, aLambdaS873S0100000_42, aLambdaS873S0100000_422);
        } else {
            ColorCorrectionSettingActivity colorCorrectionSettingActivity2 = (ColorCorrectionSettingActivity) aCListenerS52S0110000_42.l0;
            ViewExtensionsKt.LJIIIIZZ(colorCorrectionSettingActivity2.c4());
            ColorEffectManager colorEffectManagerA42 = colorCorrectionSettingActivity2.a4();
            ColorEffectType colorEffectType2 = colorCorrectionSettingActivity2.p;
            int i2 = colorCorrectionSettingActivity2.q;
            ALambdaS873S0100000_42 aLambdaS873S0100000_423 = new ALambdaS873S0100000_42(colorCorrectionSettingActivity2, 522);
            ALambdaS873S0100000_42 aLambdaS873S0100000_424 = new ALambdaS873S0100000_42(colorCorrectionSettingActivity2, 523);
            colorEffectManagerA42.getClass();
            ColorEffectManager.LIZLLL(colorEffectType2, i2, aLambdaS873S0100000_423, aLambdaS873S0100000_424);
        }
        ((ColorCorrectionSettingActivity) aCListenerS52S0110000_42.l0).a4().getClass();
        ColorEffectType curModeType = ColorEffectManager.LIZ();
        if (aCListenerS52S0110000_42.z1) {
            toModeType = ColorEffectType.EFFECT_ORIGIN_COLOR;
        } else {
            toModeType = ((ColorCorrectionSettingActivity) aCListenerS52S0110000_42.l0).p;
        }
        Intrinsics.checkNotNullParameter(curModeType, "curModeType");
        Intrinsics.checkNotNullParameter(toModeType, "toModeType");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("color_blind_mode_status_confirmed", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "color_blind_mode_settings_page"), TuplesKt.to("status", C20641115j4.LIZ(curModeType)), TuplesKt.to("to_status", C20641115j4.LIZ(toModeType))), "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "onConfirmOpenColorCorrectMode", "(Lcom/ss/android/ugc/aweme/setting/utils/csr/ColorEffectType;Lcom/ss/android/ugc/aweme/setting/utils/csr/ColorEffectType;)V", ProfileManager.VERSION);
    }
}
