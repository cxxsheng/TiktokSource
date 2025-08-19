package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.familiar.canvas.StorySourceType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.player.sdk.api.SubTitle;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.ugc.aweme.ClaInfo;
import com.ss.ugc.aweme.FriendInteractionInfoStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.OriginalLanguageInfo;
import com.ss.ugc.aweme.SpecialImageStruct;
import com.ss.ugc.aweme.SubtitleItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19e6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21629519e6 {
    public static int LIZ;

    public static String LJFF(Aweme aweme) {
        if (aweme != null) {
            return aweme.getAid();
        }
        return "";
    }

    public static Aweme LJII(Aweme aweme) {
        if (aweme == null) {
            return null;
        }
        if (aweme.isForwardAweme()) {
            return aweme.getForwardItem();
        }
        return aweme;
    }

    public static int LJIIIIZZ(Aweme aweme) {
        if (!LJJIZ(aweme)) {
            return -1;
        }
        return aweme.getExternalType() - 10000;
    }

    public static boolean LJIILIIL(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        return aweme.isAd();
    }

    public static boolean LJIIZILJ(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == -1) {
            return true;
        }
        return false;
    }

    public static boolean LJIJ(Aweme aweme) {
        if (LJIJI(aweme) && aweme.cfItemType == 9) {
            return true;
        }
        return false;
    }

    public static boolean LJIJI(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == 122) {
            return true;
        }
        return false;
    }

    public static boolean LJIJJ(Aweme aweme) {
        if (LJIJI(aweme) && aweme.cfItemType == 8) {
            return true;
        }
        return false;
    }

    public static boolean LJIJJLI(Aweme aweme) {
        if (LJIJI(aweme) && aweme.cfItemType == 7) {
            return true;
        }
        return false;
    }

    public static boolean LJJIJ(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LJJIJIL(Aweme aweme) {
        if (aweme != null && aweme.animatedImageInfo != null) {
            return true;
        }
        return false;
    }

    public static boolean LJJIJL(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == 163) {
            return true;
        }
        return false;
    }

    public static boolean LJJIJLIJ(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == 156) {
            return true;
        }
        return false;
    }

    public static boolean LJJIL(Aweme aweme) {
        if (!LJJLIIIIJ(aweme) && !LJIJI(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LJJIZ(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == 6000) {
            return true;
        }
        return false;
    }

    public static boolean LJJJJIZL(Aweme aweme) {
        if (aweme != null && aweme.isProductCard()) {
            return true;
        }
        return false;
    }

    public static boolean LJJJLL(Aweme aweme) {
        if (aweme != null && aweme.isSlides) {
            return true;
        }
        return false;
    }

    public static boolean LJJJLZIJ(Aweme aweme) {
        if (aweme != null && aweme.isStory()) {
            return true;
        }
        return false;
    }

    public static boolean LJJJZ(Aweme aweme) {
        if (aweme != null && aweme.isStory() && aweme.is24Story == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJJL(Aweme aweme) {
        if (aweme != null && aweme.is24Story == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJJLI(Aweme aweme) {
        if (aweme != null && !TextUtils.isEmpty(aweme.getStoryWrappedAwemeId())) {
            return true;
        }
        return false;
    }

    public static boolean LJJLIIIJLLLLLLLZ(Aweme aweme) {
        if (aweme == null || aweme.getAwemeType() != 135) {
            return false;
        }
        return true;
    }

    public static boolean LJJLJ(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == 190) {
            return true;
        }
        return false;
    }

    public static void LIZ(Aweme aweme) {
        IAwemeService iAwemeServiceLJIJI;
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid()) && (iAwemeServiceLJIJI = AwemeService.LJIJI()) != null && iAwemeServiceLJIJI.getAwemeById(aweme.getAid()) == null) {
            iAwemeServiceLJIJI.LLIIIZ(aweme);
        }
    }

    public static int LIZJ(Aweme aweme) {
        if (aweme == null) {
            return -1;
        }
        if (AwemeUtilKt.isFromNotes(aweme)) {
            return 3;
        }
        if (LJJJLIIL(aweme)) {
            return 1;
        }
        if (LJJJJI(aweme)) {
            return 2;
        }
        return 0;
    }

    public static SubTitle.SubTitleInfo LIZLLL(SubtitleItem subtitleItem) {
        return new SubTitle.SubTitleInfo(subtitleItem.id, subtitleItem.languageCode, subtitleItem.languageId, subtitleItem.url, subtitleItem.expire, subtitleItem.format, subtitleItem.subId);
    }

    public static boolean LJIILJJIL(Aweme aweme) {
        if (aweme != null && aweme.getStatus() != null) {
            return aweme.getStatus().isDelete();
        }
        return false;
    }

    public static boolean LJIILL(Aweme aweme) {
        StoryGroupStruct storyGroup;
        if (aweme == null || !aweme.isStory() || (storyGroup = aweme.getStoryGroup()) == null || storyGroup.getIsStoryTtl() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean LJJ(Aweme aweme) {
        if (LJIJI(aweme)) {
            int i = aweme.cfItemType;
            if (i == 1 || i == 5) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJI(Aweme aweme) {
        if (aweme != null) {
            if (LJIJJ(aweme) || LJIL(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJIFFI(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == 134 && aweme.images != null) {
            return true;
        }
        return false;
    }

    public static boolean LJJIIZ(Aweme aweme) {
        if (!LJJJJ(aweme) || aweme.specialImageInfo.imageType != 4) {
            return false;
        }
        return true;
    }

    public static boolean LJJIIZI(Aweme aweme) {
        if (LJJJJ(aweme)) {
            SpecialImageStruct specialImageStruct = aweme.specialImageInfo;
            if (specialImageStruct.imageType == 3 && specialImageStruct.productComment != null && aweme.specialImageInfo.productComment.productLabel != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJIJIIJI(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (aweme.getAwemeType() != 151 && !LJJJLL(aweme) && aweme.getAwemeType() != 68) {
            return false;
        }
        return true;
    }

    public static boolean LJJIJIIJIL(Aweme aweme) {
        if (!LJJJJ(aweme) || aweme.specialImageInfo.imageType != 5) {
            return false;
        }
        return true;
    }

    public static boolean LJJJI(Aweme aweme) {
        if (aweme == null || aweme.getAwemeType() != 0 || !LJJII(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LJJJIL(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == 68 && aweme.images != null) {
            return true;
        }
        return false;
    }

    public static boolean LJJJJ(Aweme aweme) {
        if (aweme == null || !LJJJIL(aweme) || aweme.specialImageInfo == null) {
            return false;
        }
        return true;
    }

    public static boolean LJJJJI(Aweme aweme) {
        List<ImageUrlStruct> list;
        if (aweme != null && aweme.getAwemeType() == 68 && (list = aweme.images) != null && list.size() > 1) {
            return true;
        }
        return false;
    }

    public static boolean LJJJJJ(Aweme aweme) {
        if (!LJJJJ(aweme) || aweme.specialImageInfo.imageType != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJJJJJL(Aweme aweme) {
        if (aweme != null && LJJJJLL(aweme) && aweme.isProhibited()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static boolean LJJJJLI(Aweme aweme) {
        if (aweme != null && aweme.getHotListStruct() != null && aweme.getHotListStruct().getType() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LJJJJLL(Aweme aweme) {
        User author;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            return TextUtils.equals(author.getUid(), AccountProxyService.userService().getCurUserId());
        }
        return false;
    }

    public static boolean LJJJJZI(Aweme aweme) {
        if (!LJJJLIIL(aweme) || aweme.images.get(0).clipType != 5) {
            return false;
        }
        return true;
    }

    public static boolean LJJJLIIL(Aweme aweme) {
        List<ImageUrlStruct> list;
        if (aweme != null && aweme.getAwemeType() == 68 && (list = aweme.images) != null && list.size() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJJLIIIIJ(Aweme aweme) {
        if (aweme != null && LJJJZ(aweme)) {
            if (aweme.isMomentStory == 1 || aweme.isMomentHistory == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJLIIIJ(Aweme aweme) {
        if (LJJLIIIIJ(aweme)) {
            if (aweme.cfItemType == 9 || aweme.cfAssetsType == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJLIIIJILLIZJL(Aweme aweme) {
        if (LJJLIIIIJ(aweme)) {
            if (aweme.cfItemType == 8 || aweme.cfAssetsType == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJLIIIJJI(Aweme aweme) {
        if (LJJLIIIIJ(aweme)) {
            if (aweme.cfItemType == 7 || aweme.cfAssetsType == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJLIIIJL(Aweme aweme) {
        if (LJJLIIIIJ(aweme)) {
            int i = aweme.cfItemType;
            if (i == 1 || i == 5 || aweme.cfAssetsType == 5) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJLIIJ(Aweme aweme) {
        if (aweme != null) {
            if (aweme.getAwemeType() == 0 || aweme.getAwemeType() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJLIL(Aweme aweme) {
        if (aweme != null) {
            if (aweme.getAwemeType() == 0 || aweme.getAwemeType() == 4 || aweme.getAwemeType() == 107) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJLJLI(Aweme aweme) {
        if (aweme != null && aweme.getAwemeRiskModel() != null && aweme.getAwemeRiskModel().isVote()) {
            return true;
        }
        return false;
    }

    public static boolean LJJLL(Aweme aweme) {
        if (aweme != null && aweme.getAwemeRiskModel() != null && aweme.getAwemeRiskModel().isWarn()) {
            return true;
        }
        return false;
    }

    public static boolean LJJZZI(Aweme aweme) {
        if (aweme == null || aweme.getStatus() == null || aweme.getStatus().getEnableSoftDelete() != 1) {
            return false;
        }
        return true;
    }

    public static String LJIIIZ(Aweme aweme) {
        if (!LJJJJ(aweme)) {
            return null;
        }
        String str = aweme.specialImageInfo.extraInfo;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str).optString("track_info");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.awe90", "getSpecialImageTrackInfo", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static Aweme LJIIJJI(String str) {
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById == null) {
            Aweme awemeLLIIJI = AwemeService.LJIJI().LLIIJI(str);
            if (awemeLLIIJI == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAweme ");
                sb.append(str);
                sb.append(" is null, mock one");
                CrashlyticsWrapper.log(6, "DeleteAweme", StringBuilderCache.release(sb));
                Aweme aweme = new Aweme();
                aweme.setAid(str);
                return aweme;
            }
            return awemeLLIIJI;
        }
        return awemeById;
    }

    public static boolean LJIILLIIL(Aweme aweme) {
        if (aweme != null && aweme.isStory()) {
            if (aweme.getStoryTtl() <= 0) {
                if ((aweme.getStoryGroup() != null && aweme.getStoryGroup().getIsStoryTtl() > 0) || aweme.storyTtlMinute > 0) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean LJIL(Aweme aweme) {
        if (LJIJI(aweme)) {
            int i = aweme.cfItemType;
            if (i == 0) {
                if (aweme.cfAssetsType != 0) {
                    return false;
                }
                return true;
            }
            if (i != 2 && i != 3 && i != 4 && i != 6 && i != 7) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean LJJII(Aweme aweme) {
        boolean zEquals = false;
        if (aweme != null && !TextUtils.isEmpty(aweme.awemeTypeTags)) {
            try {
                zEquals = ProfileManager.VERSION.equals(new JSONObject(aweme.awemeTypeTags).optString("is_duet"));
                return zEquals;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.awe90", "isDuet", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return zEquals;
    }

    public static boolean LJJIIJ(Aweme aweme) {
        if (aweme != null) {
            int i = aweme.friendInteraction;
            if (i != 1 && i != 2) {
                FriendInteractionInfoStruct friendInteractionInfoStruct = aweme.interactiveInfo;
                if (friendInteractionInfoStruct != null) {
                    long j = friendInteractionInfoStruct.interactionPanelType;
                    if (j != 1 && j != 2 && j != 3) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean LJJIIJZLJL(Aweme aweme) {
        if (aweme != null) {
            if (aweme.getAwemeType() == 0 || aweme.getAwemeType() == 55 || aweme.getAwemeType() == 61 || aweme.getAwemeType() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJJJL(Aweme aweme) {
        List<ImageUrlStruct> list;
        if (aweme == null || aweme.getAwemeType() != 68 || (list = aweme.images) == null || list.size() <= 0 || aweme.getVideo() == null || aweme.getVideo().audio == null) {
            return true;
        }
        return false;
    }

    public static boolean LJJLIIIJJIZ(Aweme aweme) {
        int i;
        if (LJJLIIIIJ(aweme)) {
            int i2 = aweme.cfItemType;
            if (i2 != 0 ? i2 != 2 : aweme.cfAssetsType != 0) {
                if (i2 != 3 && i2 != 4 && i2 != 6 && i2 != 7 && (i = aweme.cfAssetsType) != 1 && i != 3 && i != 4) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean LJJLIIIJLJLI(Aweme aweme) {
        if (aweme == null || aweme.getStoryGroup() == null || aweme.getStoryGroup().getStoryList() == null || aweme.getStoryGroup().getStoryList().size() <= 0) {
            return false;
        }
        return true;
    }

    public static String LJI(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == 122) {
            switch (aweme.cfItemType) {
                case 0:
                    return UGCMonitor.TYPE_PHOTO;
                case 1:
                    return UGCMonitor.TYPE_VIDEO;
                case 2:
                    return "Graffiti";
                case 3:
                    return "text";
                case 4:
                    return UGCMonitor.TYPE_PHOTO;
                case 5:
                    return UGCMonitor.TYPE_VIDEO;
                case 6:
                    return UGCMonitor.TYPE_PHOTO;
                case 7:
                    return "notes";
                case 8:
                    return "live_photo";
                case 9:
                    return "voice";
                default:
                    return "";
            }
        }
        if (!LJJLIIIIJ(aweme)) {
            return "";
        }
        int i = aweme.cfAssetsType;
        if (i == 1) {
            return UGCMonitor.TYPE_PHOTO;
        }
        if (i == 2) {
            return "live_photo";
        }
        if (i == 3) {
            return "notes";
        }
        if (i == 4) {
            return "voice";
        }
        if (i == 5) {
            return UGCMonitor.TYPE_VIDEO;
        }
        return "";
    }

    public static SubTitle LJIIJ(Aweme aweme) {
        ClaInfo claInfo;
        List<SubtitleItem> list;
        if (aweme == null || (claInfo = aweme.claInfo) == null || (list = claInfo.list) == null || list.isEmpty()) {
            return null;
        }
        int i = LIZ;
        if (i == -1) {
            OriginalLanguageInfo originalLanguageInfo = aweme.claInfo.originalLanguageInfo;
            if (originalLanguageInfo != null) {
                i = originalLanguageInfo.languageId;
            } else {
                i = 0;
            }
        }
        ArrayList arrayList = new ArrayList();
        long j = 0;
        for (SubtitleItem subtitleItem : aweme.claInfo.list) {
            if (subtitleItem.languageId == i) {
                j = subtitleItem.subId;
            }
            arrayList.add(LIZLLL(subtitleItem));
        }
        return new SubTitle(new SubTitle.C0340SubTitle(arrayList), null, j);
    }

    public static boolean LJJIII(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (aweme.shareFrom != null) {
            return true;
        }
        Integer num = aweme.storySourceType;
        if (num == null) {
            return false;
        }
        int iIntValue = num.intValue();
        C750620TPt c750620TPt = StorySourceType.Companion;
        c750620TPt.getClass();
        if (iIntValue != StorySourceType.SHARE_OTHERS_VIDEO.getType()) {
            int iIntValue2 = aweme.storySourceType.intValue();
            c750620TPt.getClass();
            if (iIntValue2 != StorySourceType.SHARE_SELF_VIDEO.getType()) {
                int iIntValue3 = aweme.storySourceType.intValue();
                c750620TPt.getClass();
                if (iIntValue3 != StorySourceType.SHARE_MUSIC.getType()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean LJJJ(List<Aweme> list) {
        if (list == null || list.isEmpty() || list.size() < 2) {
            return false;
        }
        Aweme aweme = list.get(0);
        Aweme aweme2 = list.get(1);
        if (aweme == null || aweme2 == null || aweme.getAid() == null || aweme2.getAid() == null || !aweme.getAid().equals(aweme2.getAid()) || aweme.getAwemeType() == aweme2.getAwemeType()) {
            return false;
        }
        return true;
    }

    public static boolean LJJJJZ(Aweme aweme) {
        if (aweme == null || aweme.getStatus() == null || aweme.getStatus().isDelete() || !aweme.getStatus().isAllowComment() || !aweme.getStatus().isAllowShare()) {
            return false;
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LIZ(aweme) || privacyPermissionService.LJIIJJI(aweme) || aweme.getAuthor() == null || aweme.getAuthor().isSecret()) {
            return false;
        }
        if (aweme.isAd() && (AwemeRawAdExtensions.LIZIZ(aweme) == null || AwemeRawAdExtensions.LIZIZ(aweme).getSystemOrigin() != 1)) {
            return false;
        }
        return true;
    }

    public static int LJIIL(Aweme aweme, List list) {
        if (aweme != null && aweme.getAid() != null && list != null && !list.isEmpty()) {
            String aid = aweme.getAid();
            for (int i = 0; i < list.size(); i++) {
                Aweme aweme2 = (Aweme) list.get(i);
                if (aweme2 != null && aid.equals(aweme2.getAid())) {
                    return i;
                }
            }
            if (!TextUtils.isEmpty(aweme.getStoryWrappedAwemeId())) {
                String storyWrappedAwemeId = aweme.getStoryWrappedAwemeId();
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Aweme aweme3 = (Aweme) list.get(i2);
                    if (aweme3 != null && storyWrappedAwemeId.equals(aweme3.getAid())) {
                        return i2;
                    }
                }
            }
        }
        return -1;
    }

    public static int LJJZ(Aweme aweme, List list) {
        if (aweme.getAid() != null && list != null && !list.isEmpty()) {
            String aid = aweme.getAid();
            for (int size = list.size() - 1; size > -1; size--) {
                Aweme aweme2 = (Aweme) list.get(size);
                if (aweme2 != null && aid.equals(aweme2.getAid())) {
                    return size;
                }
            }
            if (!TextUtils.isEmpty(aweme.getStoryWrappedAwemeId())) {
                String storyWrappedAwemeId = aweme.getStoryWrappedAwemeId();
                for (int size2 = list.size() - 1; size2 > -1; size2--) {
                    Aweme aweme3 = (Aweme) list.get(size2);
                    if (aweme3 != null && storyWrappedAwemeId.equals(aweme3.getAid())) {
                        return size2;
                    }
                }
            }
        }
        return -1;
    }

    public static Aweme LJ(boolean z, Aweme aweme, Aweme aweme2) {
        StoryGroupStruct storyGroup;
        List<StoryStruct> storyList;
        int i;
        if (aweme != null && aweme2 != null && (storyGroup = aweme.getStoryGroup()) != null && (storyList = storyGroup.getStoryList()) != null && storyList.size() != 0) {
            Iterator<StoryStruct> it = storyList.iterator();
            int i2 = -1;
            while (it.hasNext()) {
                Aweme story = it.next().getStory();
                i2++;
                if (story != null && TextUtils.equals(story.getAid(), aweme2.getAid())) {
                    break;
                }
            }
            if (z) {
                i = i2 + 1;
            } else {
                i = i2 - 1;
            }
            if (i >= 0 && i <= storyList.size() - 1) {
                return storyList.get(i).getStory();
            }
        }
        return null;
    }

    public static boolean LIZIZ(Collection<Aweme> collection, Aweme aweme, List<InterfaceC410620Fwf> list) {
        if (aweme != null && aweme.getAid() != null && collection != null && !collection.isEmpty()) {
            String aid = aweme.getAid();
            Iterator<Aweme> it = collection.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    Aweme next = it.next();
                    if (next != null && aid.equals(next.getAid())) {
                        it.remove();
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete aweme : ");
            sb.append(aid);
            sb.append(", index is ");
            sb.append(i);
            CrashlyticsWrapper.log(6, "DeleteAweme", StringBuilderCache.release(sb));
            if (i >= 0) {
                if (CollectionUtils.isEmpty(list)) {
                    return true;
                }
                for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                    if (interfaceC410620Fwf instanceof InterfaceC1023640cdT) {
                        ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemDeleted(i);
                    }
                }
                return true;
            }
            return false;
        }
        CrashlyticsWrapper.log(6, "DeleteAweme", "aweme is null or items is null, delete failed");
        return true;
    }
}
