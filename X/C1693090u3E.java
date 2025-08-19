package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.model.newopt.EntertainmentPaidWayType;
import com.ss.android.ugc.aweme.payment.model.newopt.EntertainmentVideoPiadType;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntertainmentPaidWayInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.EntertainmentVideoPaidWay;
import com.ss.ugc.aweme.ItemEntVIPChargeInfo;
import com.ss.ugc.aweme.ItemEntVIPConfig;
import com.ss.ugc.aweme.ItemPreAccessChargeInfo;
import com.ss.ugc.aweme.LVideoAdChargeInfo;
import com.ss.ugc.aweme.LVideoAdPreviewConfig;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.VideoInsertionAdConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;

/* renamed from: X.0u3E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693090u3E {
    @Deprecated(message = "注意Album付费，Episode可能是免费")
    public static final boolean LJIIJJI(Aweme aweme) {
        return !LJI(aweme);
    }

    public static final boolean LJII(Aweme aweme) {
        if (C1693080u3D.LIZLLL(aweme) && !LJIIJ(aweme)) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIIIZZ(Aweme aweme) {
        if (C1693080u3D.LIZLLL(aweme) && !C1693080u3D.LJIIIZ(aweme)) {
            return true;
        }
        return false;
    }

    public static final PreviewConfig LIZ(Aweme aweme) {
        PreviewConfig previewConfig;
        if (aweme != null) {
            if (C1693080u3D.LJFF(aweme)) {
                return C1693080u3D.LJIJI(aweme);
            }
            AdChargeConfig adChargeConfig = aweme.adChargeConfig;
            if (adChargeConfig != null && (previewConfig = adChargeConfig.previewConfig) != null) {
                return previewConfig;
            }
            EntertainmentUIConfig entertainmentUIConfig = aweme.entertainmentUiConfig;
            if (entertainmentUIConfig != null) {
                return entertainmentUIConfig.previewConfig;
            }
            return null;
        }
        return null;
    }

    public static final PreviewConfig LIZIZ(Aweme aweme) {
        PreviewConfig previewConfig;
        if (aweme != null) {
            if (C1693080u3D.LJFF(aweme)) {
                return C1693080u3D.LJIJI(aweme);
            }
            ContentChargeStruct contentChargeStruct = aweme.chargeInfo;
            if (contentChargeStruct != null && (previewConfig = contentChargeStruct.previewConfig) != null) {
                return previewConfig;
            }
            EntertainmentUIConfig entertainmentUIConfig = aweme.entertainmentUiConfig;
            if (entertainmentUIConfig != null) {
                return entertainmentUIConfig.previewConfig;
            }
            return null;
        }
        return null;
    }

    public static final boolean LIZJ(Aweme aweme) {
        LVideoAdChargeInfo lVideoAdChargeInfo;
        if (aweme != null && (lVideoAdChargeInfo = aweme.lvideoAdChargeConfig) != null && lVideoAdChargeInfo.unlockType == 2) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(Aweme aweme) {
        LVideoAdChargeInfo lVideoAdChargeInfo;
        if (aweme != null && (lVideoAdChargeInfo = aweme.lvideoAdChargeConfig) != null && lVideoAdChargeInfo.unlockType == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LJ(Aweme aweme) {
        PreviewConfig previewConfigLJIJI;
        if ((!C1693080u3D.LIZJ(aweme) && !LJIIL(aweme) && !LJIILIIL(aweme)) || (previewConfigLJIJI = C1693080u3D.LJIJI(aweme)) == null) {
            return false;
        }
        return previewConfigLJIJI.isPreview;
    }

    public static final boolean LJIIL(Aweme aweme) {
        AdChargeConfig adChargeConfig;
        if (aweme != null && (adChargeConfig = aweme.adChargeConfig) != null && adChargeConfig.strategyType == 1 && C1693080u3D.LIZLLL(aweme) && !C1693080u3D.LJIIIZ(aweme)) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILIIL(Aweme aweme) {
        AdChargeConfig adChargeConfig;
        if (aweme != null && (adChargeConfig = aweme.adChargeConfig) != null && adChargeConfig.strategyType == 3 && !C1693080u3D.LIZLLL(aweme)) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILL(Aweme aweme) {
        LVideoAdChargeInfo lVideoAdChargeInfo;
        if (aweme != null && C1693080u3D.LJIIJ(aweme) && ((lVideoAdChargeInfo = aweme.lvideoAdChargeConfig) == null || lVideoAdChargeInfo.unlockType != 1)) {
            return true;
        }
        return false;
    }

    public static final boolean LJIJ(Aweme aweme) {
        PreviewConfig previewConfigLJIJI;
        if (!C1693080u3D.LJIILIIL(aweme) || aweme == null || (previewConfigLJIJI = C1693080u3D.LJIJI(aweme)) == null) {
            return false;
        }
        return previewConfigLJIJI.isPreview;
    }

    public static final boolean LJIJI(Aweme aweme) {
        if (aweme != null && C1693080u3D.LJFF(aweme) && C1693080u3D.LJIILIIL(aweme) && C1693080u3D.LJIIJJI(aweme) && C1693080u3D.LJII(aweme)) {
            return true;
        }
        return false;
    }

    public static final boolean LJIJJ(Aweme aweme) {
        EntertainmentUIConfig entertainmentUIConfig;
        PreviewConfig previewConfig;
        if (!C1693080u3D.LJIILJJIL(aweme) || aweme == null || (entertainmentUIConfig = aweme.entertainmentUiConfig) == null || (previewConfig = entertainmentUIConfig.previewConfig) == null) {
            return false;
        }
        return previewConfig.isPreview;
    }

    public static final boolean LJIJJLI(Aweme aweme) {
        if (aweme != null) {
            if (C1693080u3D.LJFF(aweme)) {
                if (C1693080u3D.LJIILJJIL(aweme) && C1693080u3D.LJII(aweme)) {
                    return true;
                }
                return false;
            }
            ItemPreAccessChargeInfo itemPreAccessChargeInfo = aweme.preAccessChargeInfo;
            if (itemPreAccessChargeInfo != null) {
                return itemPreAccessChargeInfo.hasPaid;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIL(Aweme aweme) {
        PreviewConfig previewConfigLJIJI;
        if (!C1693080u3D.LJIILL(aweme) || aweme == null || (previewConfigLJIJI = C1693080u3D.LJIJI(aweme)) == null) {
            return false;
        }
        return previewConfigLJIJI.isPreview;
    }

    public static final boolean LJFF(Aweme aweme) {
        if (aweme != null) {
            if (C1693080u3D.LJFF(aweme)) {
                if (C1693080u3D.LIZJ(aweme) && !C1693080u3D.LJIIJJI(aweme) && C1693080u3D.LJII(aweme)) {
                    return true;
                }
                return false;
            }
            AdChargeConfig adChargeConfig = aweme.adChargeConfig;
            if (adChargeConfig != null && adChargeConfig.hasPaid) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJI(Aweme aweme) {
        AlbumInfoStruct albumInfoStruct;
        ContentChargeStruct contentChargeStruct;
        if (aweme != null) {
            if (C1693080u3D.LJFF(aweme)) {
                if (aweme.isCopyRightLongVideo() && C1693080u3D.LIZLLL(aweme)) {
                    return true;
                }
                return false;
            }
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (contentChargeStruct = albumInfoStruct.chargeInfo) != null) {
                return contentChargeStruct.isChargeContent;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIIIZ(Aweme aweme) {
        PreviewConfig previewConfig;
        if (aweme != null) {
            if (C1693080u3D.LJFF(aweme)) {
                if (C1693080u3D.LIZLLL(aweme) && C1693080u3D.LJ(aweme)) {
                    return true;
                }
                return false;
            }
            ContentChargeStruct contentChargeStruct = aweme.chargeInfo;
            if (contentChargeStruct != null && (previewConfig = contentChargeStruct.previewConfig) != null && previewConfig.isPreview) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIIJ(Aweme aweme) {
        if (aweme != null) {
            if (C1693080u3D.LJFF(aweme)) {
                if (C1693080u3D.LIZLLL(aweme) && C1693080u3D.LJII(aweme) && !C1693080u3D.LJIIIZ(aweme)) {
                    return true;
                }
                return false;
            }
            ContentChargeStruct contentChargeStruct = aweme.chargeInfo;
            if (contentChargeStruct != null) {
                return contentChargeStruct.hasPaid;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIILLIIL(Aweme aweme) {
        LVideoAdPreviewConfig lVideoAdPreviewConfig;
        if (aweme != null) {
            if (C1693080u3D.LJFF(aweme)) {
                if (C1693080u3D.LJIIJ(aweme) && C1693080u3D.LJ(aweme)) {
                    return true;
                }
                return false;
            }
            LVideoAdChargeInfo lVideoAdChargeInfo = aweme.lvideoAdChargeConfig;
            if (lVideoAdChargeInfo != null && (lVideoAdPreviewConfig = lVideoAdChargeInfo.previewConfig) != null && lVideoAdPreviewConfig.isPreview) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIIZILJ(Aweme aweme) {
        List<Long> list;
        if (aweme != null && C1693080u3D.LJIIJJI(aweme)) {
            EntertainmentVideoPaidWay entertainmentVideoPaidWay = aweme.entertainmentVideoPaidWay;
            if (entertainmentVideoPaidWay != null && entertainmentVideoPaidWay.paidType == EntertainmentVideoPiadType.INSERTION_AD.getValue()) {
                return true;
            }
            VideoInsertionAdConfig videoInsertionAdConfig = aweme.insertionAdConfig;
            if (videoInsertionAdConfig != null && (list = videoInsertionAdConfig.insertTime) != null && (!list.isEmpty())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJJ(Aweme aweme) {
        ItemEntVIPChargeInfo itemEntVIPChargeInfo;
        List<ItemEntVIPConfig> list;
        if (aweme != null && (itemEntVIPChargeInfo = aweme.entVipChargeInfo) != null && (list = itemEntVIPChargeInfo.entVipConfigs) != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((ItemEntVIPConfig) it.next()).hasPaid) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIILJJIL(Aweme aweme) {
        EntertainmentVideoPaidWay entertainmentVideoPaidWay;
        EntertainmentVideoPaidWay entertainmentVideoPaidWay2;
        List<EntertainmentPaidWayInfo> list;
        Object next;
        if (aweme != null && (entertainmentVideoPaidWay = aweme.entertainmentVideoPaidWay) != null && entertainmentVideoPaidWay.paidType == EntertainmentVideoPiadType.IAP_NewIAA.getValue() && (entertainmentVideoPaidWay2 = aweme.entertainmentVideoPaidWay) != null && (list = entertainmentVideoPaidWay2.paidWays) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((EntertainmentPaidWayInfo) next).paidWay == 7) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            EntertainmentPaidWayInfo entertainmentPaidWayInfo = (EntertainmentPaidWayInfo) next;
            if (entertainmentPaidWayInfo != null && entertainmentPaidWayInfo.type == EntertainmentPaidWayType.DEFAULT.getValue()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
