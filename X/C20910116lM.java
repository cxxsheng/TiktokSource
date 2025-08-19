package X;

import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleSelfData;
import com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16lM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20910116lM {
    public static final void LIZ(IBattleConfigSetting iBattleConfigSetting, Map<String, String> logMap) {
        int pkValueType;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        Intrinsics.checkNotNullParameter(iBattleConfigSetting, "<this>");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        IBattleSelfData selfData = iBattleConfigSetting.getSelfData();
        if (selfData != null && 1 <= (pkValueType = selfData.getPkValueType()) && pkValueType < 100) {
            logMap.put("customize_pk_type", String.valueOf(pkValueType));
            IBattleSelfData selfData2 = iBattleConfigSetting.getSelfData();
            String str = "";
            if (selfData2 == null || (string = Long.valueOf(selfData2.getPkGiftValueLevel()).toString()) == null) {
                string = "";
            }
            logMap.put("giftvalue_exchange_rate", string);
            IBattleSelfData selfData3 = iBattleConfigSetting.getSelfData();
            if (selfData3 == null || (string2 = Long.valueOf(selfData3.getPkUVLevel()).toString()) == null) {
                string2 = "";
            }
            logMap.put("giftuv_exchange_rate", string2);
            IBattleSelfData selfData4 = iBattleConfigSetting.getSelfData();
            if (selfData4 == null || (string3 = Long.valueOf(selfData4.getPkTicketLevel()).toString()) == null) {
                string3 = "";
            }
            logMap.put("ticket_exchange_rate", string3);
            IBattleSelfData selfData5 = iBattleConfigSetting.getSelfData();
            if (selfData5 == null || (string4 = Long.valueOf(selfData5.getPkLikeLevel()).toString()) == null) {
                string4 = "";
            }
            logMap.put("like_exchange_rate", string4);
            IBattleSelfSettingRate selfSettingRate = iBattleConfigSetting.getSelfSettingRate();
            if (selfSettingRate != null && (string5 = Long.valueOf(selfSettingRate.getPkVIPRate()).toString()) != null) {
                str = string5;
            }
            logMap.put("membership_exchange_rate", str);
        }
    }
}
