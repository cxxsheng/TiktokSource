package X;

import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.property.CameraUIUnifyV1;
import com.ss.android.ugc.aweme.template.EnableGenericTemplateEdit;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.config.OneClickFilmPanelShowEditEntrance;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelEnableSearch;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826100xVl {
    public static final C1826370xWC LIZ(AppCompatActivity activity) {
        int i;
        int i2;
        float f;
        float fDip2Px;
        float fDip2Px2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean zLIZ = CameraUIUnifyV1.LIZ();
        boolean zLIZ2 = EditGenericEffectPanelEnableSearch.LIZ();
        if (zLIZ) {
            i = R.color.white;
        } else {
            i = R.color.__res_0x7f061ab5;
        }
        int i3 = R.color.__res_0x7f061c3a;
        if (zLIZ) {
            i2 = R.color.__res_0x7f061c3a;
            i3 = R.color.__res_0x7f0623b4;
        } else {
            i2 = R.color.__res_0x7f061c03;
        }
        if (zLIZ) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        C1825290xUS c1825290xUS = new C1825290xUS(5, new C1827240xXb(i, 8.0f, 12.0f, 2, 0.0f, 0.0f, true, true, 0.0f, 0, 0, 4, 16, i2, i3, zLIZ, f, true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"), R.color.__res_0x7f061bec, true, true, true, 0, null, true, AFLambdaS334S0000000_36.get$arr$(808), false, false, false, null, 3801057, 4144360), false, 14086);
        if (C422910GbO.LIZ()) {
            fDip2Px = UIUtils.dip2Px(activity, 12.0f);
        } else {
            fDip2Px = 0.0f;
        }
        if (C422910GbO.LIZ()) {
            fDip2Px2 = UIUtils.dip2Px(activity, 12.0f);
        } else {
            fDip2Px2 = 0.0f;
        }
        return new C1826370xWC(R.drawable.__res_0x7f085ef3, R.drawable.__res_0x7f085ef3, null, 256, 0, true, zLIZ2 ? 1 : 0, 0L, new C1826360xWB(null, null, R.color.__res_0x7f061bec, R.color.__res_0x7f061bea, R.color.__res_0x7f061bed, null, null, fDip2Px, fDip2Px2, false, false, 1946107678), c1825290xUS, true, false, 0.0f, 976684);
    }

    public static final C1826370xWC LIZIZ(AppCompatActivity activity, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        CameraUIUnifyV1.LIZ();
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
        if (EnableGenericTemplateEdit.LIZ() && ((Boolean) OneClickFilmPanelShowEditEntrance.LIZ.getValue()).booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        return new C1826370xWC(R.drawable.__res_0x7f085ef3, R.drawable.__res_0x7f085ef3, null, ReportExperiment.MASK_REPORT, 0, true, 0, 0L, new C1826360xWB(null, null, R.color.__res_0x7f061bec, R.color.__res_0x7f061bea, R.color.__res_0x7f061bed, null, null, 0.0f, 0.0f, false, z, 1409236766), new C1825290xUS(4, new C1827240xXb(R.color.white, 8.0f, 11.0f, 2, 76.0f, 102.0f, true, true, 12.0f, 0, 0, 4, 16, R.color.__res_0x7f061c3a, R.color.__res_0x7f0623b4, true, 2.0f, true, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, R.color.__res_0x7f061bec, true, true, true, 0, null, true, AFLambdaS334S0000000_36.get$arr$(809), true, z2, true, null, 3243905, 3685608), false, 14086), true, false, 4.0f, 452396);
    }
}
