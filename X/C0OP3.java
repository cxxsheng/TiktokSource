package X;

import android.content.Context;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0OP3, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OP3 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(ECUIPromotion eCUIPromotion, Context context) {
        ECHotAtmosphere hotAtmosphere;
        Integer numValueOf;
        String str;
        String str2;
        String str3;
        String str4;
        String str5 = "";
        if (context == null || !eCUIPromotion.canShowHotAtmosphere() || (hotAtmosphere = eCUIPromotion.getHotAtmosphere()) == null || (numValueOf = Integer.valueOf(hotAtmosphere.type)) == null) {
            return "";
        }
        if (numValueOf.intValue() == 1) {
            Object[] objArr = new Object[1];
            ECHotAtmosphere hotAtmosphere2 = eCUIPromotion.getHotAtmosphere();
            if (hotAtmosphere2 != null && (str4 = hotAtmosphere2.num) != null) {
                str5 = str4;
            }
            objArr[0] = str5;
            return PluginResourcesKt.string(context, R.string.__res_0x7f1127d6, objArr);
        }
        if (numValueOf.intValue() == 2) {
            Object[] objArr2 = new Object[1];
            ECHotAtmosphere hotAtmosphere3 = eCUIPromotion.getHotAtmosphere();
            if (hotAtmosphere3 != null && (str3 = hotAtmosphere3.num) != null) {
                str5 = str3;
            }
            objArr2[0] = str5;
            return PluginResourcesKt.string(context, R.string.__res_0x7f1127d5, objArr2);
        }
        if (numValueOf.intValue() == 3) {
            Object[] objArr3 = new Object[1];
            ECHotAtmosphere hotAtmosphere4 = eCUIPromotion.getHotAtmosphere();
            if (hotAtmosphere4 != null && (str2 = hotAtmosphere4.num) != null) {
                str5 = str2;
            }
            objArr3[0] = str5;
            return PluginResourcesKt.string(context, R.string.__res_0x7f1127d3, objArr3);
        }
        if (numValueOf.intValue() != 4) {
            return "";
        }
        Object[] objArr4 = new Object[1];
        ECHotAtmosphere hotAtmosphere5 = eCUIPromotion.getHotAtmosphere();
        if (hotAtmosphere5 != null && (str = hotAtmosphere5.num) != null) {
            str5 = str;
        }
        objArr4[0] = str5;
        return PluginResourcesKt.string(context, R.string.__res_0x7f1127d4, objArr4);
    }

    @JvmStatic
    public static final String LIZIZ(ECUIPromotion eCUIPromotion, Context context, boolean z) {
        ECUICampaign campaign;
        if (context != null) {
            if (eCUIPromotion.isFlash()) {
                return PluginResourcesKt.string(context, R.string.__res_0x7f112809);
            }
            if (eCUIPromotion.isPreSale()) {
                return PluginResourcesKt.string(context, R.string.__res_0x7f116b90);
            }
            if (eCUIPromotion.isSecKill().booleanValue() && (campaign = eCUIPromotion.getCampaign()) != null && C623200OPr.LIZ(campaign.startTime, campaign.endTime)) {
                return PluginResourcesKt.string(context, R.string.__res_0x7f117a45);
            }
            if (z) {
                return PluginResourcesKt.string(context, R.string.__res_0x7f112979);
            }
            return "";
        }
        return "";
    }
}
