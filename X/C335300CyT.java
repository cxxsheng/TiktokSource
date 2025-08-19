package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayAbilityUtil;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CyT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335300CyT {
    public static String LIZ(boolean z) {
        int i;
        int iIntValue;
        int i2;
        int i3;
        Object shopSetting;
        Integer numLIZ;
        C333840Cw7.LIZ.getClass();
        int i4 = C333840Cw7.LIZIZ;
        C322150CdG.LIZ.getClass();
        int i5 = C322150CdG.LIZIZ;
        C318440CTn.LIZ.getClass();
        PlayAbilityUtil.LIZ.getClass();
        boolean zLIZJ = PlayAbilityUtil.LIZJ();
        int iLJJIJ = ECExperiments.LJJIJ();
        C335180CyH.LIZ.getClass();
        int i6 = C335180CyH.LIZJ;
        int abValue = C335180CyH.LIZIZ.getAbValue();
        String ec_big_header_white_list = ECSettingKeys.getEC_BIG_HEADER_WHITE_LIST();
        int i7 = C325680Cix.LIZ;
        String ec_big_header_white_list_b = ECSettingKeys.getEC_BIG_HEADER_WHITE_LIST_B();
        int iLJIIIZ = BusinessSample.LJIIIZ();
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null && iEShoppingHostService.isTabMallTabSupported()) {
            i = 1;
        } else {
            i = 0;
        }
        C335750CzC.LIZ.getClass();
        String strValueOf = String.valueOf(C335750CzC.LIZIZ);
        int iLJJIJIIJI = ECExperiments.LJJIJIIJI();
        int iLJJIJIIJIL = ECExperiments.LJJIJIIJIL();
        int iLJIJ = BusinessSample.LJIJ();
        boolean zLJIIJ = BusinessSample.LJIIJ();
        int iLJIJI = BusinessSample.LJIJI();
        int ec_pdp_float_video_opt = ECSettingKeys.getEC_PDP_FLOAT_VIDEO_OPT();
        int iLJJIFFI = ECExperiments.LJJIFFI();
        int iesec_auto_coupon_opt_ab = ECSettingKeys.getIESEC_AUTO_COUPON_OPT_AB();
        boolean z2 = C335630Cz0.LIZ;
        boolean zLJJIIJZLJL = BusinessSample.LJJIIJZLJL();
        boolean zLJIILJJIL = ECExperiments.LJIILJJIL();
        int i8 = C327570Cm0.LJ;
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest() && (numLIZ = C335700Cz7.LIZ().LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = C327570Cm0.LJFF;
        }
        int i9 = C335350CyY.LIZIZ;
        int i10 = C335350CyY.LIZJ;
        int i11 = C335350CyY.LIZLLL;
        String strValueOf2 = String.valueOf(C335350CyY.LIZIZ());
        int i12 = C333150Cv0.LIZ;
        boolean ecom_pdp_drill_client_exp = ECSettingKeys.getECOM_PDP_DRILL_CLIENT_EXP();
        int pdp_large_font_mode = ECSettingKeys.getPDP_LARGE_FONT_MODE();
        if (z) {
            i2 = 0;
        } else {
            i2 = C335980CzZ.LIZIZ;
        }
        if (z) {
            i3 = 0;
        } else {
            i3 = C335980CzZ.LIZJ;
        }
        String json = GsonUtil.toJson(new C335360CyZ(6, i4, i5, 7, zLIZJ ? 1 : 0, iLJJIJ, i6, abValue, ec_big_header_white_list_b, ec_big_header_white_list, iLJIIIZ, i7, i, strValueOf, iLJJIJIIJI, iLJJIJIIJIL, iLJIJ, zLJIIJ ? 1 : 0, iLJIJI, ec_pdp_float_video_opt, iLJJIFFI, iesec_auto_coupon_opt_ab, zLJJIIJZLJL, zLJIILJJIL, i8, iIntValue, i9, i10, i11, strValueOf2, i12, 0, i2, i3, ecom_pdp_drill_client_exp, pdp_large_font_mode, C334320Cwt.LJ, C334320Cwt.LJFF, BusinessSample.LJI()));
        try {
            JSONObject jSONObject = new JSONObject(json);
            for (String str : ECSettingKeys.getEC_SAAS_AB_KEY_LIST()) {
                Object obj = "";
                try {
                    if (OptSettingManager.autoAnalysisChangedConfig()) {
                        Object obj2 = ExperimentEntityUtiilKt.setting(str, String.class, "", Setting.INSTANCE.isSticky());
                        if (obj2 == null) {
                            Intrinsics.throwNpe();
                        }
                        shopSetting = OptSettingManager.getShopSetting(str, obj2, "");
                    } else {
                        shopSetting = ExperimentEntityUtiilKt.setting(str, String.class, "", Setting.INSTANCE.isSticky());
                        if (shopSetting == null) {
                            Intrinsics.throwNpe();
                        }
                    }
                    obj = shopSetting;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.par2.cli13", "bucliabs", "java/lang/Throwable", ProfileManager.VERSION);
                }
                jSONObject.put(str, obj);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.par2.cli13", "bucliabs", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            Intrinsics.checkNotNull(json);
            return json;
        }
    }
}
