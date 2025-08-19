package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiment.LongPressNotInterestingReason;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.VideoTagStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093350eRu {
    public static final C1093350eRu LIZ = new C1093350eRu();

    public static VideoTagStruct LIZJ(Aweme aweme) {
        List<VideoTagStruct> list;
        if (aweme != null && (list = aweme.videoTag) != null) {
            for (VideoTagStruct videoTagStruct : list) {
                if (videoTagStruct.level == 2) {
                    return videoTagStruct;
                }
            }
        }
        return null;
    }

    public static int LIZIZ(LongPressNotInterestingReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        switch (C1092350eQI.LIZ[reason.ordinal()]) {
            case 1:
                return R.drawable.__res_0x7f0813a3;
            case 2:
                return R.drawable.__res_0x7f081511;
            case 3:
                return R.drawable.__res_0x7f0813a2;
            case 4:
            case 5:
            case 12:
            case 13:
                return R.drawable.__res_0x7f0833ba;
            case 6:
            case 14:
                return R.drawable.__res_0x7f081393;
            case 7:
                return R.drawable.__res_0x7f0813a5;
            case 8:
                return R.drawable.__res_0x7f0813ab;
            case 9:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return R.drawable.__res_0x7f082dfc;
            case 10:
                return R.drawable.__res_0x7f082e6f;
            case 11:
                return R.drawable.__res_0x7f082f29;
            case 15:
                return R.drawable.__res_0x7f081397;
            case 16:
                return R.drawable.__res_0x7f0813a4;
            case 18:
                return R.drawable.__res_0x7f082f05;
            case 19:
                return R.drawable.__res_0x7f082f74;
            default:
                return R.drawable.__res_0x7f082d08;
        }
    }

    public static String LIZ(LongPressNotInterestingReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        int i = C1092350eQI.LIZ[reason.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5 && i != 12 && i != 13) {
                        C1093360eRv c1093360eRv = C1093340eRt.LIZ;
                        switch (C1092360eQJ.LIZ[reason.ordinal()]) {
                            case 1:
                            case 2:
                                C1093360eRv c1093360eRv2 = C1093340eRt.LIZ;
                                if (c1093360eRv2 == null || (r1 = c1093360eRv2.LIZ()) == null) {
                                    break;
                                }
                                break;
                            case 3:
                            case 4:
                                C1093360eRv c1093360eRv3 = C1093340eRt.LIZ;
                                if (c1093360eRv3 == null || (r1 = c1093360eRv3.LIZLLL()) == null) {
                                    break;
                                }
                                break;
                            case 5:
                            case 6:
                                C1093360eRv c1093360eRv4 = C1093340eRt.LIZ;
                                if (c1093360eRv4 == null || (r1 = c1093360eRv4.LJI()) == null) {
                                    break;
                                }
                                break;
                            case 7:
                            case 8:
                                C1093360eRv c1093360eRv5 = C1093340eRt.LIZ;
                                if (c1093360eRv5 == null || (r1 = c1093360eRv5.LIZIZ()) == null) {
                                    break;
                                }
                                break;
                            case 9:
                            case 10:
                                C1093360eRv c1093360eRv6 = C1093340eRt.LIZ;
                                if (c1093360eRv6 == null || (r1 = c1093360eRv6.LIZJ()) == null) {
                                    break;
                                }
                                break;
                            case 11:
                            case 12:
                                C1093360eRv c1093360eRv7 = C1093340eRt.LIZ;
                                if (c1093360eRv7 == null || (r1 = c1093360eRv7.LJFF()) == null) {
                                    break;
                                }
                                break;
                            case 13:
                                C1093360eRv c1093360eRv8 = C1093340eRt.LIZ;
                                if (c1093360eRv8 == null || (r1 = c1093360eRv8.LJ()) == null) {
                                    break;
                                }
                                break;
                        }
                        return ResUtilKt.getString(R.string.__res_0x7f111a5e);
                    }
                    return ResUtilKt.getString(R.string.__res_0x7f116314);
                }
                return ResUtilKt.getString(R.string.__res_0x7f111a5c);
            }
            return ResUtilKt.getString(R.string.__res_0x7f111a58);
        }
        String stringValue = SettingsManager.getInstance().getStringValue("live_dislike_panel_reason_text", "减少此类型");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }
}
