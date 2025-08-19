package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.aha.util.time.Time;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.InteractControl;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoCoverStruct;
import com.ss.ugc.aweme.LVideoHighLight;
import com.ss.ugc.aweme.PayInfo;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.ProductPriceInfo;
import com.ss.ugc.aweme.SeriesBasicInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0u7U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695730u7U {
    public static final int LJIIJJI(Aweme aweme) {
        if (aweme == null || !C1693080u3D.LIZLLL(aweme)) {
            return 0;
        }
        return 1;
    }

    public static final String LJIJ(Aweme aweme) {
        AlbumInfoStruct albumInfoStruct;
        String str;
        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
        if (lVideoBriefStruct == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct.title) == null) {
            return "";
        }
        return str;
    }

    public static final int LJIL(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
            return episodeInfoStructNew.rank;
        }
        return -1;
    }

    public static final long LJJ(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
            return episodeInfoStructNew.episodeType;
        }
        return -1L;
    }

    public static final String LJJI(Aweme aweme) {
        String aid;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static final int LJJIFFI(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            return albumInfoStruct.groupSource;
        }
        return -1;
    }

    public static final long LJJII(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
            return episodeInfoStructNew.seekTsEndMsec;
        }
        return 0L;
    }

    public static final boolean LJJIIJZLJL(Aweme aweme) {
        if (aweme == null || aweme.getAwemeType() != 127) {
            return false;
        }
        return true;
    }

    public static final int LJJIJL(Aweme aweme) {
        Video video = aweme.getVideo();
        if (video != null) {
            return video.getDuration();
        }
        return 0;
    }

    public static final int LJJJ(Aweme aweme) {
        Video video;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            return video.getDuration();
        }
        return 0;
    }

    public static final float LIZ(Aweme aweme) {
        EntertainmentProductStruct entertainmentProductStruct;
        ProductPriceInfo productPriceInfo;
        String str;
        if (aweme != null && (entertainmentProductStruct = aweme.entertainmentProductInfo) != null && (productPriceInfo = entertainmentProductStruct.priceInfo) != null && (str = productPriceInfo.currentPrice) != null) {
            return Float.parseFloat(str) / 100;
        }
        return 0.0f;
    }

    public static final int LJFF(Aweme aweme) {
        if (aweme != null && C1693080u3D.LIZLLL(aweme)) {
            ContentChargeStruct contentChargeStruct = aweme.chargeInfo;
            if (contentChargeStruct == null || !contentChargeStruct.hasPaid) {
                return 1;
            }
            return 2;
        }
        return 0;
    }

    public static final String LJIIIIZZ(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        LVideoHighLight lVideoHighLight;
        String str;
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (lVideoHighLight = lVideoBriefStruct.highLightInfo) == null || (str = lVideoHighLight.highlightEpisodeId) == null) {
            return "";
        }
        return str;
    }

    public static final String LJIIIZ(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        LVideoHighLight lVideoHighLight;
        String str;
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (lVideoHighLight = lVideoBriefStruct.highLightInfo) == null || (str = lVideoHighLight.highlightItemId) == null) {
            return "";
        }
        return str;
    }

    public static final String LJIIJ(Aweme aweme) {
        ContentChargeStruct contentChargeStruct;
        if (aweme != null && (contentChargeStruct = aweme.chargeInfo) != null && contentChargeStruct.hasPaid) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static final String LJIIL(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str;
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct.compassId) == null) {
            return "";
        }
        return str;
    }

    @Deprecated(message = "仅供埋点使用")
    public static final String LJIILLIIL(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str;
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct.awemeId) == null) {
            return "";
        }
        return str;
    }

    public static final String LJIIZILJ(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str;
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct.albumId) == null) {
            return "";
        }
        return str;
    }

    @Deprecated(message = "仅供埋点使用")
    public static final String LJIJI(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        List<Integer> list;
        Integer num;
        String string;
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (list = albumInfoStruct.typeList) == null || (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (string = num.toString()) == null) {
            return "";
        }
        return string;
    }

    public static final String LJIJJ(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str;
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) == null || (str = episodeInfoStructNew.awemeId) == null) {
            return "";
        }
        return str;
    }

    public static final String LJIJJLI(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str;
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) == null || (str = episodeInfoStructNew.episodeId) == null) {
            return "";
        }
        return str;
    }

    public static final boolean LJJIII(Aweme aweme) {
        String str;
        LVideoBriefStruct lVideoBriefStruct;
        LVideoHighLight lVideoHighLight;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (lVideoHighLight = lVideoBriefStruct.highLightInfo) != null) {
            str = lVideoHighLight.highlightEpisodeId;
        } else {
            str = null;
        }
        return StringUtilsKt.isNonNullOrEmpty(str);
    }

    public static final String LJJIIJ(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        LVideoHighLight lVideoHighLight;
        String str;
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (lVideoHighLight = lVideoBriefStruct.highLightInfo) == null || (str = lVideoHighLight.highlightItemId) == null) {
            return "";
        }
        return str;
    }

    public static final boolean LJJIIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (aweme.getAwemeType() != 128 && aweme.getAwemeType() != 127) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIIZI(Aweme aweme) {
        if (aweme == null || !aweme.isCopyRightLongVideo() || LJJIFFI(aweme) != 373 || !C1693090u3E.LJII(aweme) || !LJJIII(aweme)) {
            return false;
        }
        return true;
    }

    public static final String LJJIJ(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        PayInfo payInfo;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (payInfo = episodeInfoStructNew.payInfo) != null && payInfo.useCoupon) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static final boolean LJJIJIL(Aweme aweme) {
        int i;
        AlbumInfoStruct albumInfoStruct;
        int iLJIL = LJIL(aweme);
        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
        if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            i = albumInfoStruct.episodeUpdateAt;
        } else {
            i = -1;
        }
        if (iLJIL >= i) {
            return true;
        }
        return false;
    }

    public static final String LJJIJLIJ(Aweme aweme) {
        EntertainmentProductStruct entertainmentProductStruct;
        ProductPriceInfo productPriceInfo;
        String str;
        if (aweme == null || (entertainmentProductStruct = aweme.entertainmentProductInfo) == null || (productPriceInfo = entertainmentProductStruct.priceInfo) == null || (str = productPriceInfo.originPrice) == null) {
            return "";
        }
        return str;
    }

    public static final boolean LIZIZ(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        InteractControl interactControl;
        InteractControl interactControl2;
        if (aweme != null && aweme.isCopyRightLongVideo() && (lVideoBriefStruct = aweme.lvideoBrief) != null) {
            AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
            if (albumInfoStruct != null && (interactControl2 = albumInfoStruct.interactControl) != null && !interactControl2.canCollect) {
                return false;
            }
            EpisodeInfoStructNew episodeInfoStructNew = lVideoBriefStruct.episodeInfo;
            if (episodeInfoStructNew != null && (interactControl = episodeInfoStructNew.interactControl) != null && !interactControl.canCollect) {
                return false;
            }
        }
        return true;
    }

    public static final boolean LIZJ(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        InteractControl interactControl;
        InteractControl interactControl2;
        if (aweme != null && aweme.isCopyRightLongVideo() && (lVideoBriefStruct = aweme.lvideoBrief) != null) {
            AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
            if (albumInfoStruct != null && (interactControl2 = albumInfoStruct.interactControl) != null && !interactControl2.canComment) {
                return false;
            }
            EpisodeInfoStructNew episodeInfoStructNew = lVideoBriefStruct.episodeInfo;
            if (episodeInfoStructNew != null && (interactControl = episodeInfoStructNew.interactControl) != null && !interactControl.canComment) {
                return false;
            }
        }
        return true;
    }

    public static final boolean LIZLLL(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        InteractControl interactControl;
        InteractControl interactControl2;
        if (aweme != null && aweme.isCopyRightLongVideo() && (lVideoBriefStruct = aweme.lvideoBrief) != null) {
            AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
            if (albumInfoStruct != null && (interactControl2 = albumInfoStruct.interactControl) != null && !interactControl2.canDigg) {
                return false;
            }
            EpisodeInfoStructNew episodeInfoStructNew = lVideoBriefStruct.episodeInfo;
            if (episodeInfoStructNew != null && (interactControl = episodeInfoStructNew.interactControl) != null && !interactControl.canDigg) {
                return false;
            }
        }
        return true;
    }

    public static final boolean LJ(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        InteractControl interactControl;
        InteractControl interactControl2;
        if (aweme.isCopyRightLongVideo() && (lVideoBriefStruct = aweme.lvideoBrief) != null) {
            AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
            if (albumInfoStruct != null && (interactControl2 = albumInfoStruct.interactControl) != null && !interactControl2.canShare) {
                return false;
            }
            EpisodeInfoStructNew episodeInfoStructNew = lVideoBriefStruct.episodeInfo;
            if (episodeInfoStructNew != null && (interactControl = episodeInfoStructNew.interactControl) != null && !interactControl.canShare) {
                return false;
            }
        }
        return true;
    }

    public static final String LJII(AlbumInfoStruct albumInfoStruct) {
        Integer num;
        Intrinsics.checkNotNullParameter(albumInfoStruct, "<this>");
        List<Integer> list = albumInfoStruct.typeList;
        if (list != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            int iIntValue = num.intValue();
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        if (iIntValue != 4) {
                            if (iIntValue != 5) {
                                if (iIntValue != 13) {
                                    return null;
                                }
                                return "少儿";
                            }
                            return "纪录片";
                        }
                        return "综艺";
                    }
                    return "动漫";
                }
                return "电视剧";
            }
            return "电影";
        }
        return "";
    }

    public static final boolean LJJIJIIJI(Aweme aweme) {
        ContentChargeStruct contentChargeStruct;
        PreviewConfig previewConfig;
        if (PadCommonServiceImpl.LIZJ().isPad() || aweme == null || (contentChargeStruct = aweme.chargeInfo) == null || (previewConfig = contentChargeStruct.previewConfig) == null || !C1693090u3E.LJII(aweme) || C1693080u3D.LJIIIZ(aweme) || !previewConfig.isPreview) {
            return false;
        }
        long j = previewConfig.startTime;
        if (j < 0) {
            return false;
        }
        long j2 = previewConfig.endTime;
        if (j2 < 0 || j2 <= j) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJIIJIL(Aweme aweme) {
        AdPlayletExtraInfo adPlayletExtraInfo;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        AdPlayletExtraInfo adPlayletExtraInfo2 = aweme.getAdPlayletExtraInfo();
        if (adPlayletExtraInfo2 != null && adPlayletExtraInfo2.getAdBlockType() == 1 && (adPlayletExtraInfo = aweme.getAdPlayletExtraInfo()) != null && adPlayletExtraInfo.getForcePlayTime() > 0) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIL(Aweme aweme) {
        long j;
        ContentChargeStruct contentChargeStruct;
        AhaUtil.Companion.getClass();
        Time.LIZ.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (aweme != null && (contentChargeStruct = aweme.chargeInfo) != null) {
            j = contentChargeStruct.expireTime;
        } else {
            j = 0;
        }
        if (jCurrentTimeMillis > j) {
            return true;
        }
        return false;
    }

    public static final String LJJIZ(Aweme aweme) {
        String str;
        String string;
        EpisodeInfoStructNew episodeInfoStructNew;
        PayInfo payInfo;
        AhaUtil.Companion.getClass();
        Json json = Json.INSTANCE;
        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
        if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (payInfo = episodeInfoStructNew.payInfo) != null) {
            str = payInfo.textExtra;
        } else {
            str = null;
        }
        JSONObject jSONObjectString2JSONObject = json.string2JSONObject(str);
        if (jSONObjectString2JSONObject == null || (string = JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, "price_type")) == null) {
            return "";
        }
        return string;
    }

    public static final String LJJJI(Aweme aweme) {
        String authorUid;
        SeriesBasicInfo seriesBasicInfo;
        String str = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        String strValueOf = String.valueOf(authorUid);
        if (strValueOf.length() == 0 || Intrinsics.areEqual(strValueOf, "null")) {
            if (aweme != null && (seriesBasicInfo = aweme.seriesBasicInfo) != null) {
                str = seriesBasicInfo.seriesAuthorId;
            }
            return String.valueOf(str);
        }
        return strValueOf;
    }

    public static final String LJJJIL(Aweme aweme) {
        String seriesId;
        SeriesBasicInfo seriesBasicInfo;
        String str = null;
        if (aweme != null) {
            seriesId = aweme.getSeriesId();
        } else {
            seriesId = null;
        }
        String strValueOf = String.valueOf(seriesId);
        if (strValueOf.length() == 0 || Intrinsics.areEqual(strValueOf, "null")) {
            if (aweme != null && (seriesBasicInfo = aweme.seriesBasicInfo) != null) {
                str = seriesBasicInfo.seriesId;
            }
            return String.valueOf(str);
        }
        return strValueOf;
    }

    public static final String LJI(AlbumInfoStruct albumInfoStruct) {
        Integer numValueOf;
        if (albumInfoStruct != null && (numValueOf = Integer.valueOf(albumInfoStruct.labelV2)) != null) {
            if (numValueOf.intValue() == 1) {
                return "独播";
            }
            if (numValueOf.intValue() == 2) {
                return "会员";
            }
            if (numValueOf.intValue() == 3) {
                return "付费";
            }
            if (numValueOf.intValue() == 4) {
                return "限免";
            }
            if (numValueOf.intValue() == 5) {
                return "预告";
            }
            if (numValueOf.intValue() == 6) {
                return "已购买";
            }
            return "";
        }
        return "";
    }

    public static final UrlModel LJIILIIL(Aweme aweme) {
        AlbumInfoStruct albumInfoStruct;
        List<LVideoCoverStruct> list;
        Object next;
        EpisodeInfoStructNew episodeInfoStructNew;
        List<LVideoCoverStruct> list2;
        Object next2;
        UrlModel urlModel;
        if (aweme != null) {
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (list2 = episodeInfoStructNew.thumbCoverList) != null) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (((LVideoCoverStruct) next2).style == 2) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                LVideoCoverStruct lVideoCoverStruct = (LVideoCoverStruct) next2;
                if (lVideoCoverStruct != null && (urlModel = lVideoCoverStruct.cover) != null) {
                    return urlModel;
                }
            }
            LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
            if (lVideoBriefStruct2 != null && (albumInfoStruct = lVideoBriefStruct2.albumInfo) != null && (list = albumInfoStruct.thumbCoverList) != null) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((LVideoCoverStruct) next).style == 2) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                LVideoCoverStruct lVideoCoverStruct2 = (LVideoCoverStruct) next;
                if (lVideoCoverStruct2 != null) {
                    return lVideoCoverStruct2.cover;
                }
            }
        }
        return null;
    }

    public static final UrlModel LJIILJJIL(Aweme aweme) {
        AlbumInfoStruct albumInfoStruct;
        List<LVideoCoverStruct> list;
        Object next;
        EpisodeInfoStructNew episodeInfoStructNew;
        List<LVideoCoverStruct> list2;
        Object next2;
        UrlModel urlModel;
        if (aweme != null) {
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (list2 = episodeInfoStructNew.coverList) != null) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (((LVideoCoverStruct) next2).style == 2) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                LVideoCoverStruct lVideoCoverStruct = (LVideoCoverStruct) next2;
                if (lVideoCoverStruct != null && (urlModel = lVideoCoverStruct.cover) != null) {
                    return urlModel;
                }
            }
            LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
            if (lVideoBriefStruct2 != null && (albumInfoStruct = lVideoBriefStruct2.albumInfo) != null && (list = albumInfoStruct.coverList) != null) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((LVideoCoverStruct) next).style == 2) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                LVideoCoverStruct lVideoCoverStruct2 = (LVideoCoverStruct) next;
                if (lVideoCoverStruct2 != null) {
                    return lVideoCoverStruct2.cover;
                }
            }
        }
        return null;
    }

    public static final String LJJJJ(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        PayInfo payInfo;
        String str;
        String string;
        LVideoBriefStruct lVideoBriefStruct2;
        EpisodeInfoStructNew episodeInfoStructNew2;
        PayInfo payInfo2;
        if (!C1693090u3E.LJII(aweme) && aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (payInfo = episodeInfoStructNew.payInfo) != null && payInfo.useCoupon) {
            AhaUtil.Companion.getClass();
            Json json = Json.INSTANCE;
            if (aweme != null && (lVideoBriefStruct2 = aweme.lvideoBrief) != null && (episodeInfoStructNew2 = lVideoBriefStruct2.episodeInfo) != null && (payInfo2 = episodeInfoStructNew2.payInfo) != null) {
                str = payInfo2.textExtra;
            } else {
                str = null;
            }
            JSONObject jSONObjectString2JSONObject = json.string2JSONObject(str);
            if (jSONObjectString2JSONObject != null && (string = JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, "use_coupon_tips")) != null) {
                return string;
            }
        }
        return "";
    }

    public static final HashMap<String, Object> LJIILL(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", enterFrom), TuplesKt.to("album_id", LJIIZILJ(aweme)), TuplesKt.to("episode_id", LJIJJLI(aweme)), TuplesKt.to("lvideo_payment_type", String.valueOf(LJFF(aweme))), TuplesKt.to("is_charge_content", Integer.valueOf(C1693080u3D.LIZLLL(aweme) ? 1 : 0)));
    }
}
