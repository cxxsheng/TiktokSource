package X;

import android.text.TextUtils;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;

/* renamed from: X.0AjU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275050AjU extends AbstractC1816306xC<LiveAdLog> implements InterfaceC275060AjV {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map<String, String> map) {
        super.filter(map);
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, LiveAdLog liveAdLog) {
        LiveAdLog liveAdLog2 = liveAdLog;
        super.filter(map, liveAdLog2);
        if (LiveFlavorUtils.isDouyin) {
            if (!TextUtils.isEmpty(liveAdLog2.getIesKey())) {
                map.put("IESLiveEffectAdTrackExtraServiceKey", liveAdLog2.getIesKey());
                this.LIZ.put("IESLiveEffectAdTrackExtraServiceKey", liveAdLog2.getIesKey());
            }
            if (!TextUtils.isEmpty(liveAdLog2.getAdExtraData())) {
                map.put("ad_extra_data", liveAdLog2.getAdExtraData());
                this.LIZ.put("ad_extra_data", liveAdLog2.getAdExtraData());
            }
            if (!TextUtils.isEmpty(liveAdLog2.getIsOtherChannel())) {
                map.put("is_other_channel", liveAdLog2.getIsOtherChannel());
                this.LIZ.put("is_other_channel", liveAdLog2.getIsOtherChannel());
                map.put("is_ad", ProfileManager.VERSION);
                this.LIZ.put("is_ad", ProfileManager.VERSION);
            }
            if (!TextUtils.isEmpty(liveAdLog2.getIsEnterFromAdType())) {
                map.put("enter_from_merge", liveAdLog2.getIsEnterFromAdType());
            }
            if (!TextUtils.isEmpty(liveAdLog2.getAdId())) {
                map.put("ad_plan_id", liveAdLog2.getAdId());
            }
            if (!TextUtils.isEmpty(liveAdLog2.getCreativeId())) {
                map.put("creative_id", liveAdLog2.getCreativeId());
            }
            if (!TextUtils.isEmpty(liveAdLog2.getAdxCoinTaskKey())) {
                map.put("preview_extra_info", liveAdLog2.getAdxCoinTaskKey());
            }
        }
    }
}
