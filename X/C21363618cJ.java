package X;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import com.ss.android.ad.splash.core.model.compliance.FlipCardArea;
import com.ss.android.ad.splash.core.model.compliance.FreshSlideArea;
import com.ss.android.ad.splash.core.model.compliance.FreshSlideButton;
import com.ss.android.ad.splash.core.model.compliance.GestureInteractArea;
import com.ss.android.ad.splash.core.model.compliance.GoodsCardStyle;
import com.ss.android.ad.splash.core.model.compliance.GradientTextSlideArea;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.18cJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21363618cJ {
    @JvmStatic
    public static C21363818cL LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        if (C18WZ.LIZLLL().LJJIJ) {
            int iOptInt = jSONObject.optInt("style");
            C21363918cM c21363918cM = new C21363918cM();
            c21363918cM.LIZ = iOptInt;
            if (iOptInt != 2) {
                if (iOptInt != 9999) {
                    if (iOptInt != 12) {
                        if (iOptInt != 13) {
                            switch (iOptInt) {
                                case 5:
                                    c21363918cM.LIZLLL = C21364418cR.LIZ(jSONObject.optJSONObject("round_area"));
                                    c21363918cM.LIZIZ = C21351718aO.LIZ(jSONObject.optJSONObject("slide_button"));
                                    break;
                                case 6:
                                    c21363918cM.LJ = FlipCardArea.Companion.LIZ(jSONObject.optJSONObject("flip_area"));
                                    break;
                                case 7:
                                    c21363918cM.LJI = C21365418cb.LIZ(jSONObject.optJSONObject("wipe_info"));
                                    break;
                                case 8:
                                case 9:
                                    c21363918cM.LJFF = C21365318ca.LIZ(jSONObject.optJSONObject("slide_only_info"));
                                    break;
                                default:
                                    switch (iOptInt) {
                                        case 16:
                                            c21363918cM.LJIIIZ = GoodsCardStyle.Companion.LIZ(jSONObject.optJSONObject("goods_card_info"));
                                            break;
                                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                        case 18:
                                        case 19:
                                            c21363918cM.LJIIJJI = FreshSlideArea.Companion.LIZ(jSONObject.optJSONObject("fresh_slide_area"));
                                            break;
                                        case 20:
                                            c21363918cM.LJIIJ = FreshSlideButton.Companion.LIZ(jSONObject.optJSONObject("fresh_slide_button"));
                                            break;
                                        case 21:
                                            c21363918cM.LJIIL = C21370218dN.LIZ(jSONObject.optJSONObject("creative_info"));
                                            break;
                                        case MotionEventCompat.AXIS_GAS /* 22 */:
                                        case MotionEventCompat.AXIS_TILT /* 25 */:
                                            c21363918cM.LJIILIIL = C21367218ct.LIZ(jSONObject.optJSONObject("goods_slide_button_style"));
                                            break;
                                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                            c21363918cM.LJIILJJIL = C21367118cs.LIZ(jSONObject.optJSONObject("store_slide_button_style"));
                                            break;
                                        case 24:
                                            c21363918cM.LJIILL = C21364018cN.LIZ(jSONObject.optJSONObject("gift_meet"));
                                            break;
                                        case 26:
                                            c21363918cM.LJIILLIIL = C21362818cB.LIZ(jSONObject.optJSONObject("qcpx_slide_click_area"));
                                            break;
                                        case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                            c21363918cM.LJIIZILJ = C21352518aW.LIZ(jSONObject.optJSONObject("medal_slide_area"));
                                            break;
                                        case 28:
                                            c21363918cM.LJIJ = C21368518d6.LIZ(jSONObject.optJSONObject("variant_button"));
                                            break;
                                        case 29:
                                        case 30:
                                        case 32:
                                            c21363918cM.LJIJI = C21352918aa.LIZ(jSONObject.optJSONObject("optimize_render_info"));
                                            break;
                                        case 31:
                                            c21363918cM.LJIJJLI = C21351718aO.LIZ(jSONObject.optJSONObject("click_button"));
                                            break;
                                        case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                            c21363918cM.LJIJJ = GradientTextSlideArea.Companion.LIZ(jSONObject.optJSONObject("gradient_text_slide_area"));
                                            break;
                                        case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                            c21363918cM.LJIL = C21368218d3.LIZ(jSONObject.optJSONObject("enhance_slide"));
                                            break;
                                        case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                                            c21363918cM.LJJI = C21362618c9.LIZ(jSONObject.optJSONObject("qcpx_button"));
                                            break;
                                        case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                                            c21363918cM.LJJIFFI = C21362718cA.LIZ(jSONObject.optJSONObject("qcpx_coupon"));
                                            break;
                                    }
                            }
                        } else {
                            c21363918cM.LJIIIIZZ = C21353818aj.LIZ(jSONObject.optJSONObject("twist_info"));
                        }
                    } else {
                        c21363918cM.LJII = GestureInteractArea.Companion.LIZ(jSONObject.optJSONObject("interactive_info"));
                    }
                } else {
                    c21363918cM.LJJ = C21356618bB.LIZ(jSONObject.optJSONObject("common_render"));
                }
            } else {
                c21363918cM.LIZIZ = C21351718aO.LIZ(jSONObject.optJSONObject("slide_button"));
                c21363918cM.LIZJ = C21364618cT.LIZ(jSONObject.optJSONObject("slide_area"));
            }
            C21363818cL c21363818cLLIZ = c21363918cM.LIZ();
            c21363818cLLIZ.LJJIJ = SplashAdLiveParam.Companion.LIZ(jSONObject.optJSONObject("live_param"));
            return c21363818cLLIZ;
        }
        C21363918cM c21363918cM2 = new C21363918cM();
        c21363918cM2.LIZ = jSONObject.optInt("style");
        c21363918cM2.LIZIZ = C21351718aO.LIZ(jSONObject.optJSONObject("slide_button"));
        c21363918cM2.LIZJ = C21364618cT.LIZ(jSONObject.optJSONObject("slide_area"));
        c21363918cM2.LIZLLL = C21364418cR.LIZ(jSONObject.optJSONObject("round_area"));
        c21363918cM2.LJ = FlipCardArea.Companion.LIZ(jSONObject.optJSONObject("flip_area"));
        c21363918cM2.LJFF = C21365318ca.LIZ(jSONObject.optJSONObject("slide_only_info"));
        c21363918cM2.LJI = C21365418cb.LIZ(jSONObject.optJSONObject("wipe_info"));
        c21363918cM2.LJII = GestureInteractArea.Companion.LIZ(jSONObject.optJSONObject("interactive_info"));
        c21363918cM2.LJIIIIZZ = C21353818aj.LIZ(jSONObject.optJSONObject("twist_info"));
        c21363918cM2.LJIIIZ = GoodsCardStyle.Companion.LIZ(jSONObject.optJSONObject("goods_card_info"));
        c21363918cM2.LJIIJ = FreshSlideButton.Companion.LIZ(jSONObject.optJSONObject("fresh_slide_button"));
        c21363918cM2.LJIIJJI = FreshSlideArea.Companion.LIZ(jSONObject.optJSONObject("fresh_slide_area"));
        c21363918cM2.LJIILIIL = C21367218ct.LIZ(jSONObject.optJSONObject("goods_slide_button_style"));
        c21363918cM2.LJIILJJIL = C21367118cs.LIZ(jSONObject.optJSONObject("store_slide_button_style"));
        c21363918cM2.LJIIL = C21370218dN.LIZ(jSONObject.optJSONObject("creative_info"));
        c21363918cM2.LJIILL = C21364018cN.LIZ(jSONObject.optJSONObject("gift_meet"));
        c21363918cM2.LJIILLIIL = C21362818cB.LIZ(jSONObject.optJSONObject("qcpx_slide_click_area"));
        c21363918cM2.LJIIZILJ = C21352518aW.LIZ(jSONObject.optJSONObject("medal_slide_area"));
        c21363918cM2.LJIJ = C21368518d6.LIZ(jSONObject.optJSONObject("variant_button"));
        c21363918cM2.LJIJI = C21352918aa.LIZ(jSONObject.optJSONObject("optimize_render_info"));
        c21363918cM2.LJIJJLI = C21351718aO.LIZ(jSONObject.optJSONObject("click_button"));
        c21363918cM2.LJIJJ = GradientTextSlideArea.Companion.LIZ(jSONObject.optJSONObject("gradient_text_slide_area"));
        c21363918cM2.LJIL = C21368218d3.LIZ(jSONObject.optJSONObject("enhance_slide"));
        c21363918cM2.LJJ = C21356618bB.LIZ(jSONObject.optJSONObject("common_render"));
        c21363918cM2.LJJI = C21362618c9.LIZ(jSONObject.optJSONObject("qcpx_button"));
        c21363918cM2.LJJIFFI = C21362718cA.LIZ(jSONObject.optJSONObject("qcpx_coupon"));
        C21363818cL c21363818cLLIZ2 = c21363918cM2.LIZ();
        c21363818cLLIZ2.LJJIJ = SplashAdLiveParam.Companion.LIZ(jSONObject.optJSONObject("live_param"));
        return c21363818cLLIZ2;
    }
}
