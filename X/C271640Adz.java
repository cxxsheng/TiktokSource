package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import java.io.Serializable;
import java.util.HashMap;

/* renamed from: X.0Adz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271640Adz {
    public static void LIZIZ() {
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter != null) {
            filter.remove("is_other_channel");
        }
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(LiveAdLog.class);
        if (filter2 != null) {
            filter2.remove("is_other_channel");
            filter2.remove("IESLiveEffectAdTrackExtraServiceKey");
        }
        LiveAdLog.inst().clear();
    }

    public static void LIZ(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        LIZIZ();
        if (!C278020AoH.LJIILL().LJIIJ(bundle.getLong("live.intent.extra.ROOM_ID"), bundle)) {
            return;
        }
        boolean z = bundle.getBoolean("enter_from_effect_ad", false);
        boolean z2 = bundle.getBoolean("enter_from_dou_plus", false);
        Serializable serializable = bundle.getSerializable("live_effect_ad_log_extra_map");
        Serializable serializable2 = bundle.getSerializable("live_douplus_log_extra");
        if (serializable instanceof HashMap) {
            HashMap map = (HashMap) serializable;
            LiveAdLog.inst().setIesKey(C277080Aml.LIZJ((String) map.get("log_extra"), (String) map.get("value")));
            LiveAdLog.inst().setAdExtraData(C277080Aml.LIZIZ(map));
            LiveAdLog.inst().setIsOtherChannel((String) map.get("is_other_channel"));
            LiveAdLog.inst().setAdId((String) map.get("ad_id"));
        }
        if (serializable2 instanceof HashMap) {
            HashMap map2 = (HashMap) serializable2;
            LiveAdLog.inst().setIesKey(C277080Aml.LIZJ((String) map2.get("log_extra"), (String) map2.get("value")));
            LiveAdLog.inst().setAdExtraData(C277080Aml.LIZIZ(map2));
            LiveAdLog.inst().setIsOtherChannel((String) map2.get("is_other_channel"));
            LiveAdLog.inst().setAdId((String) map2.get("ad_id"));
        }
        String string = bundle.getString("IESLiveEffectAdTrackExtraServiceKey");
        if (!TextUtils.isEmpty(string)) {
            LiveAdLog.inst().setIesKey(string);
        }
        String string2 = bundle.getString("enter_from_ad_type");
        if (!TextUtils.isEmpty(string2)) {
            LiveAdLog.inst().setIsEnterFromAdType(string2);
        }
        String string3 = bundle.getString("ad_enter_method");
        if (!TextUtils.isEmpty(string3)) {
            LiveAdLog.inst().setAdEnterMethod(string3);
        }
        if (z) {
            LiveAdLog.inst().setIsOtherChannel("effective_ad");
        } else if (z2) {
            LiveAdLog.inst().setIsOtherChannel("dou_plus");
        }
        String string4 = bundle.getString("is_other_channel");
        if (!TextUtils.isEmpty(string4)) {
            LiveAdLog.inst().setIsOtherChannel(string4);
        }
        boolean z3 = bundle.getBoolean("is_ad_coin", false);
        String string5 = bundle.getString("extra_adx_coin_task_info");
        LiveAdLog.inst().setAdxCoinLiveRoom(z3);
        LiveAdLog.inst().setAdxCoinTaskInfo(string5);
    }
}
