package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.model.newopt.EntertainmentItemRightStatus;
import com.ss.android.ugc.aweme.payment.model.newopt.EntertainmentPaidWayType;
import com.ss.android.ugc.aweme.payment.model.newopt.EntertainmentVideoPiadType;
import com.ss.android.ugc.aweme.payment.model.newopt.EntertainmentVideoType;
import com.ss.android.ugc.aweme.payment.trackevent.EntRightType;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntertainmentPaidWayInfo;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.EntertainmentVideoPaidWay;
import com.ss.ugc.aweme.ItemEntRightDetail;
import com.ss.ugc.aweme.ItemEntRightInfo;
import com.ss.ugc.aweme.ItemEntVIPChargeInfo;
import com.ss.ugc.aweme.ItemEntVIPConfig;
import com.ss.ugc.aweme.LVideoAdChargeInfo;
import com.ss.ugc.aweme.LVideoAdPreviewConfig;
import com.ss.ugc.aweme.LimitFreeStruct;
import com.ss.ugc.aweme.MarketingInfo;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u3D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693080u3D {
    public static final boolean LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        EntertainmentVideoPaidWay entertainmentVideoPaidWay = aweme.entertainmentVideoPaidWay;
        if (entertainmentVideoPaidWay != null) {
            return entertainmentVideoPaidWay.enableUseNewEntData;
        }
        return false;
    }

    public static final boolean LJIJ(Aweme aweme) {
        ContentChargeStruct contentChargeStruct;
        if (aweme != null && (contentChargeStruct = aweme.chargeInfo) != null) {
            return contentChargeStruct.isSubscribeContent;
        }
        return false;
    }

    public static final boolean LJII(Aweme aweme) {
        ItemEntRightInfo itemEntRightInfo;
        if (aweme == null || (itemEntRightInfo = aweme.entRightInfo) == null || itemEntRightInfo.rightStatus != EntertainmentItemRightStatus.PAID.getValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIIZZ(Aweme aweme) {
        ItemEntRightInfo itemEntRightInfo;
        if (aweme == null || (itemEntRightInfo = aweme.entRightInfo) == null || itemEntRightInfo.rightStatus != EntertainmentItemRightStatus.UNPAID.getValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (LJFF(aweme)) {
            if (!LJIIJJI(aweme) || !LIZ(2, aweme)) {
                return false;
            }
        } else if (aweme.lvideoAdChargeConfig == null) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJJI(Aweme aweme) {
        if (aweme != null) {
            if (LJFF(aweme)) {
                if (aweme.entertainmentVideoType == EntertainmentVideoType.LongVideo.getType()) {
                    return true;
                }
                return false;
            }
            return aweme.isCopyRightLongVideo();
        }
        return false;
    }

    public static final boolean LJIILIIL(Aweme aweme) {
        if (aweme == null || !LJFF(aweme)) {
            return false;
        }
        return LIZ(8, aweme);
    }

    public static final boolean LJIILJJIL(Aweme aweme) {
        if (aweme != null) {
            if (LJFF(aweme)) {
                return LIZ(4, aweme);
            }
            if (aweme.preAccessChargeInfo != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIILL(Aweme aweme) {
        List<ItemEntVIPConfig> list;
        if (aweme == null) {
            return false;
        }
        if (LJFF(aweme)) {
            return LIZ(3, aweme);
        }
        ItemEntVIPChargeInfo itemEntVIPChargeInfo = aweme.entVipChargeInfo;
        if (itemEntVIPChargeInfo == null || (list = itemEntVIPChargeInfo.entVipConfigs) == null) {
            return false;
        }
        return !list.isEmpty();
    }

    public static final boolean LJIILLIIL(Aweme aweme) {
        if (aweme != null) {
            if (LJFF(aweme)) {
                if (aweme.entertainmentVideoType == EntertainmentVideoType.MixAweme.getType()) {
                    return true;
                }
                return false;
            }
            if (aweme.isMixAweme()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIIZILJ(Aweme aweme) {
        if (aweme != null) {
            if (LJFF(aweme)) {
                if (aweme.entertainmentVideoType == EntertainmentVideoType.SeriesAweme.getType()) {
                    return true;
                }
                return false;
            }
            return aweme.isSeriesAweme();
        }
        return false;
    }

    public static final long LJIJJ(Aweme aweme) {
        PreviewConfig previewConfigLJIJI;
        if (aweme != null && (previewConfigLJIJI = LJIJI(aweme)) != null) {
            return previewConfigLJIJI.endTime - previewConfigLJIJI.startTime;
        }
        return 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0029, code lost:
    
        if (kotlin.ranges.RangesKt___RangesKt.coerceAtLeast(r0.unlockNum, 0) > 0) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r3) {
        /*
            r2 = 1
            r1 = 0
            if (r3 == 0) goto L2b
            boolean r0 = LJFF(r3)
            if (r0 != r2) goto L1f
            boolean r0 = LJIIZILJ(r3)
            if (r0 != r2) goto L32
            r0 = 2
            boolean r0 = LIZ(r0, r3)
            if (r0 != 0) goto L1e
            r0 = 7
            boolean r0 = LIZ(r0, r3)
            if (r0 == 0) goto L32
        L1e:
            return r2
        L1f:
            com.ss.ugc.aweme.AdChargeConfig r0 = r3.adChargeConfig
            if (r0 == 0) goto L2b
            int r0 = r0.unlockNum
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            if (r0 > 0) goto L1e
        L2b:
            boolean r0 = X.C1693090u3E.LJIILIIL(r3)
            if (r0 == 0) goto L32
            return r2
        L32:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1693080u3D.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static final boolean LIZLLL(Aweme aweme) {
        boolean zLIZ;
        if (aweme != null) {
            if (LJFF(aweme)) {
                if (LJFF(aweme)) {
                    zLIZ = LIZ(1, aweme);
                } else {
                    ContentChargeStruct contentChargeStruct = aweme.chargeInfo;
                    if (contentChargeStruct != null && contentChargeStruct.isChargeContent && !LJIJ(aweme)) {
                        zLIZ = true;
                    } else {
                        zLIZ = false;
                    }
                }
                boolean zLJIJ = LJIJ(aweme);
                if (zLIZ || zLJIJ) {
                    return true;
                }
                return false;
            }
            ContentChargeStruct contentChargeStruct2 = aweme.chargeInfo;
            if (contentChargeStruct2 != null && contentChargeStruct2.isChargeContent && !C1693090u3E.LJIILJJIL(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJI(Aweme aweme) {
        if (aweme != null) {
            EntertainmentVideoPaidWay entertainmentVideoPaidWay = aweme.entertainmentVideoPaidWay;
            if (entertainmentVideoPaidWay != null && entertainmentVideoPaidWay.paidType == EntertainmentVideoPiadType.TransFree.getValue()) {
                return true;
            }
            EntertainmentVideoPaidWay entertainmentVideoPaidWay2 = aweme.entertainmentVideoPaidWay;
            if (entertainmentVideoPaidWay2 != null && entertainmentVideoPaidWay2.paidType == EntertainmentVideoPiadType.Default.getValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Deprecated(message = "目前只有埋点用到，无特殊要求用Aweme?.isAdschargeContent 不要用此方法")
    public static final boolean LJIIL(Aweme aweme) {
        boolean z;
        SeriesStructV2 seriesStructV2;
        List<Integer> list;
        if (aweme != null) {
            if (LJFF(aweme)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (LIZ(7, aweme)) {
                    return true;
                }
                return false;
            }
            if (aweme != null && aweme.isSeriesAweme() && (seriesStructV2 = aweme.seriesInfo) != null && (list = seriesStructV2.seriesPaidTypeList) != null) {
                return list.contains(7);
            }
            return false;
        }
        return false;
    }

    public static final PreviewConfig LJIJI(Aweme aweme) {
        PreviewConfig previewConfig;
        if (aweme == null) {
            return null;
        }
        if (LJFF(aweme)) {
            return aweme.entertainmentPreviewConfig;
        }
        if (LIZLLL(aweme)) {
            ContentChargeStruct contentChargeStruct = aweme.chargeInfo;
            if (contentChargeStruct == null || (previewConfig = contentChargeStruct.previewConfig) == null) {
                EntertainmentUIConfig entertainmentUIConfig = aweme.entertainmentUiConfig;
                if (entertainmentUIConfig == null) {
                    return null;
                }
                return entertainmentUIConfig.previewConfig;
            }
        } else if (LIZJ(aweme)) {
            AdChargeConfig adChargeConfig = aweme.adChargeConfig;
            if (adChargeConfig == null || (previewConfig = adChargeConfig.previewConfig) == null) {
                EntertainmentUIConfig entertainmentUIConfig2 = aweme.entertainmentUiConfig;
                if (entertainmentUIConfig2 == null) {
                    return null;
                }
                return entertainmentUIConfig2.previewConfig;
            }
        } else {
            EntertainmentUIConfig entertainmentUIConfig3 = aweme.entertainmentUiConfig;
            if (entertainmentUIConfig3 == null) {
                return null;
            }
            return entertainmentUIConfig3.previewConfig;
        }
        return previewConfig;
    }

    public static final boolean LJ(Aweme aweme) {
        EntertainmentUIConfig entertainmentUIConfig;
        PreviewConfig previewConfig;
        LVideoAdChargeInfo lVideoAdChargeInfo;
        LVideoAdPreviewConfig lVideoAdPreviewConfig;
        AdChargeConfig adChargeConfig;
        PreviewConfig previewConfig2;
        ContentChargeStruct contentChargeStruct;
        PreviewConfig previewConfig3;
        if (aweme != null && LJFF(aweme)) {
            PreviewConfig previewConfig4 = aweme.entertainmentPreviewConfig;
            if (previewConfig4 == null) {
                return false;
            }
            return previewConfig4.isPreview;
        }
        if (LIZLLL(aweme)) {
            if (aweme == null || (contentChargeStruct = aweme.chargeInfo) == null || (previewConfig3 = contentChargeStruct.previewConfig) == null) {
                return false;
            }
            return previewConfig3.isPreview;
        }
        if (LIZJ(aweme)) {
            if (aweme == null || (adChargeConfig = aweme.adChargeConfig) == null || (previewConfig2 = adChargeConfig.previewConfig) == null) {
                return false;
            }
            return previewConfig2.isPreview;
        }
        if (LJIIJ(aweme)) {
            if (aweme == null || (lVideoAdChargeInfo = aweme.lvideoAdChargeConfig) == null || (lVideoAdPreviewConfig = lVideoAdChargeInfo.previewConfig) == null) {
                return false;
            }
            return lVideoAdPreviewConfig.isPreview;
        }
        if (aweme == null || (entertainmentUIConfig = aweme.entertainmentUiConfig) == null || (previewConfig = entertainmentUIConfig.previewConfig) == null) {
            return false;
        }
        return previewConfig.isPreview;
    }

    public static final boolean LJIIIZ(Aweme aweme) {
        MarketingInfo marketingInfo;
        LimitFreeStruct limitFreeStruct;
        List<ItemEntRightDetail> list;
        Object next;
        if (aweme != null) {
            if (LJFF(aweme)) {
                ItemEntRightInfo itemEntRightInfo = aweme.entRightInfo;
                if (itemEntRightInfo != null && (list = itemEntRightInfo.entRights) != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((ItemEntRightDetail) next).rightType == EntRightType.LIMITED_FREE.getValue()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    ItemEntRightDetail itemEntRightDetail = (ItemEntRightDetail) next;
                    if (itemEntRightDetail != null && itemEntRightDetail.rightStatus == 1) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
            if (entertainmentProductStruct != null && (marketingInfo = entertainmentProductStruct.marketInfo) != null && (limitFreeStruct = marketingInfo.limitFree) != null) {
                return limitFreeStruct.inFree;
            }
            return false;
        }
        return false;
    }

    @Deprecated(message = "外部禁止调用")
    public static final boolean LIZ(int i, Aweme aweme) {
        EntertainmentVideoPaidWay entertainmentVideoPaidWay;
        List<EntertainmentPaidWayInfo> list;
        if (aweme != null && (entertainmentVideoPaidWay = aweme.entertainmentVideoPaidWay) != null && (list = entertainmentVideoPaidWay.paidWays) != null) {
            for (EntertainmentPaidWayInfo entertainmentPaidWayInfo : list) {
                if (entertainmentPaidWayInfo.type == EntertainmentPaidWayType.DEFAULT.getValue() && entertainmentPaidWayInfo.paidWay == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Deprecated(message = "外部禁止调用")
    public static final boolean LIZIZ(int i, Aweme aweme) {
        EntertainmentVideoPaidWay entertainmentVideoPaidWay;
        List<EntertainmentPaidWayInfo> list;
        if (aweme != null && (entertainmentVideoPaidWay = aweme.entertainmentVideoPaidWay) != null && (list = entertainmentVideoPaidWay.paidWays) != null) {
            for (EntertainmentPaidWayInfo entertainmentPaidWayInfo : list) {
                if (entertainmentPaidWayInfo.type == EntertainmentPaidWayType.STANDBY.getValue() && entertainmentPaidWayInfo.paidWay == i) {
                    return true;
                }
            }
        }
        return false;
    }
}
