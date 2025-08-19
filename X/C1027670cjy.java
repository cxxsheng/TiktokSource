package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.shortvideo.model.BusinessGoodsPublishModel;
import com.ss.android.ugc.aweme.shortvideo.model.BusinessGoodsPublishSetting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0cjy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027670cjy {
    public static BusinessGoodsPublishSetting LIZ;

    public static synchronized BusinessGoodsPublishSetting LIZIZ() {
        if (LIZ == null) {
            for (BusinessGoodsPublishSetting businessGoodsPublishSetting : LIZJ()) {
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.bus7", "gcur1usset", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (TextUtils.equals(AccountProxyService.userService().getCurUserId(), businessGoodsPublishSetting.getUserId())) {
                    LIZ = businessGoodsPublishSetting;
                    break;
                }
                continue;
            }
        }
        return LIZ;
    }

    public static List<BusinessGoodsPublishSetting> LIZJ() {
        String cache = C818910Vxe.LIZ.LIZJ().getCache();
        if (!TextUtils.isEmpty(cache)) {
            try {
                return (List) GsonProtectorUtils.fromJson(new Gson(), cache, new TypeToken<List<BusinessGoodsPublishSetting>>() { // from class: X.0cjz
                }.getType());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.bus7", "gussetli", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                return new ArrayList();
            }
        }
        return new ArrayList();
    }

    public static BusinessGoodsPublishModel LIZ(String str) {
        if (LIZIZ() == null) {
            return null;
        }
        for (BusinessGoodsPublishModel businessGoodsPublishModel : LIZ.getGoodsPublishModels()) {
            if (businessGoodsPublishModel != null && TextUtils.equals(str, businessGoodsPublishModel.LIZJ())) {
                return businessGoodsPublishModel;
            }
        }
        return null;
    }

    public static void LIZLLL(String str) {
        BusinessGoodsPublishSetting businessGoodsPublishSettingLIZIZ;
        List<BusinessGoodsPublishModel> goodsPublishModels;
        if (!TextUtils.isEmpty(str) && (businessGoodsPublishSettingLIZIZ = LIZIZ()) != null && (goodsPublishModels = businessGoodsPublishSettingLIZIZ.getGoodsPublishModels()) != null && goodsPublishModels.size() != 0) {
            Iterator<BusinessGoodsPublishModel> it = goodsPublishModels.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BusinessGoodsPublishModel next = it.next();
                if (next != null && TextUtils.equals(str, next.LIZJ())) {
                    goodsPublishModels.remove(next);
                    break;
                }
            }
            businessGoodsPublishSettingLIZIZ.setGoodsPublishModels(goodsPublishModels);
            List<BusinessGoodsPublishSetting> listLIZJ = LIZJ();
            listLIZJ.remove(businessGoodsPublishSettingLIZIZ);
            listLIZJ.add(businessGoodsPublishSettingLIZIZ);
            C818910Vxe.LIZ.LIZJ().LIZLLL(GsonProtectorUtils.toJson(new Gson(), listLIZJ), false);
        }
    }
}
