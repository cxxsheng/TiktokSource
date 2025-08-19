package com.bytedance.android.ecom.bcm.track.impl.monitor;

import X.C2303371Ez6;
import com.bytedance.android.btm.api.model.ErrInfo;
import com.bytedance.android.btm.api.model.Event2CheckModel;
import com.bytedance.android.btm.api.model.EventChecker;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import kotlin.jvm.internal.ALambdaS33S2200000_50;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BtmEventChecker implements EventChecker {
    @Override // com.bytedance.android.btm.api.model.EventChecker
    public final boolean shouldCheck(Event2CheckModel event2CheckModel) {
        C2303371Ez6 c2303371Ez6 = Setting.LIZ;
        return Setting.LIZ.LIZ().LIZLLL().contains(event2CheckModel.getEvent());
    }

    @Override // com.bytedance.android.btm.api.model.EventChecker
    public final ErrInfo check(Event2CheckModel event2CheckModel) {
        JSONObject ext_json = event2CheckModel.getExt_json();
        if (ext_json == null) {
            return null;
        }
        String strOptString = ext_json.optString("btm");
        String strOptString2 = ext_json.optString("btm_show_id");
        if (strOptString != null && strOptString.length() != 0 && strOptString2 != null && strOptString2.length() != 0) {
            return null;
        }
        return new ErrInfo(new ALambdaS33S2200000_50(event2CheckModel, strOptString, strOptString2, ext_json, 0), 2021, null, null);
    }
}
