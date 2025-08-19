package com.bytedance.android.livesdk.config.link;

import X.C1621630sBy;
import X.C317150COo;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PkLinkABUtils {
    public static final PkLinkABUtils INSTANCE = new PkLinkABUtils();

    public final boolean canStartPkWithAudience() {
        if (new SSettingKey<Boolean>() { // from class: X.0COp
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && canOpenAudienceLinkInPk()) {
            return true;
        }
        return false;
    }

    public final boolean guestLinkLimitedByDevice() {
        if (!PadConfigUtils.LIZJ() && !PadConfigUtils.LIZJ() && !FoldScreenUtils.LJFF()) {
            return false;
        }
        return true;
    }

    public final boolean canOpenAudienceLinkInPk() {
        float score = DeviceScoreHelper.getScore(true);
        if ((score <= 0.0f || score >= new SSettingKey<Float>() { // from class: X.0COn
            {
                Float.valueOf(5.5f);
            }
        }.getValue().floatValue()) && C317150COo.LIZ.getValue().booleanValue() && !guestLinkLimitedByDevice()) {
            return true;
        }
        return false;
    }

    public final String getNotSupportPkWithAudienceTips() {
        if (!C317150COo.LIZ.getValue().booleanValue()) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aa97);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            return strLJJIII;
        }
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119b50);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        return strLJJIII2;
    }
}
