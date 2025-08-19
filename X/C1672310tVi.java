package X;

import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.playlet.setting.PlayletICPSetting;
import com.ss.ugc.aweme.SeriesIcpStruct;
import com.ss.ugc.aweme.SeriesStructV2;

/* renamed from: X.0tVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672310tVi {
    public static int LIZ(QModel qModel) {
        SeriesStructV2 seriesStructV2;
        SeriesIcpStruct seriesIcpStruct;
        SeriesIcpStruct seriesIcpStruct2;
        if (!((Boolean) PlayletICPSetting.LIZ.getValue()).booleanValue()) {
            return 8;
        }
        String str = null;
        if (qModel instanceof VideoItemParams) {
            SeriesStructV2 seriesStructV22 = ((VideoItemParams) qModel).getAweme().seriesInfo;
            if (seriesStructV22 != null && (seriesIcpStruct2 = seriesStructV22.seriesIcp) != null) {
                str = seriesIcpStruct2.icpNumber;
            }
            if (StringUtils.isEmpty(str)) {
                return 8;
            }
            return 0;
        }
        if (!(qModel instanceof C0YX2)) {
            return 8;
        }
        Aweme landscapeAweme = ((C0YX2) qModel).getLandscapeAweme();
        if (landscapeAweme != null && (seriesStructV2 = landscapeAweme.seriesInfo) != null && (seriesIcpStruct = seriesStructV2.seriesIcp) != null) {
            str = seriesIcpStruct.icpNumber;
        }
        if (StringUtils.isEmpty(str)) {
            return 8;
        }
        return 0;
    }
}
