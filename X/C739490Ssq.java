package X;

import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.setting.EnableTakeDownHashTagSticker;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.social.SocialData;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Ssq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739490Ssq {
    public static final boolean LIZIZ(Effect effect) {
        List<String> listEmptyList;
        List<String> listEmptyList2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<String> tags = effect.getTags();
        if (tags != null && tags.isEmpty()) {
            return false;
        }
        if (tags == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = tags;
        }
        if (!listEmptyList.contains("UploadImageSticker")) {
            if (tags == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            } else {
                listEmptyList2 = tags;
            }
            if (!listEmptyList2.contains("searchsticker") && !C739500Ssr.LJIIL(tags) && !C739500Ssr.LJIIIIZZ(tags) && !C739500Ssr.LJIILL(tags)) {
                if (tags != null) {
                    if (!tags.contains("LyricsSticker")) {
                        if (tags != null) {
                            if (!tags.contains("MagnifierSticker") && (tags == null || !tags.contains("quickflash"))) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean LIZ(Effect effect, VideoPublishEditModel publishEditModel, C0S5C c0s5c) {
        String shootWay;
        CommentVideoModel commentVideoModel;
        SocialData socialData;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        CommentVideoModel commentVideoModel2 = publishEditModel.commentVideoModel;
        if ((commentVideoModel2 == null || commentVideoModel2.getType() != 5 || (!C739500Ssr.LJIIJJI(effect) && !C739500Ssr.LJII(effect) && !C739500Ssr.LJIILJJIL(effect) && !C739500Ssr.LJFF(effect) && !C739500Ssr.LJIIIZ(effect) && !C739500Ssr.LJIILLIIL(effect))) && (((!publishEditModel.isStickPointMode() && !publishEditModel.isReaction() && !publishEditModel.isDuet() && (((socialData = publishEditModel.getSocialData()) == null || socialData.getExtraSocialExpressType() != 5) && !publishEditModel.isKtvMode() && publishEditModel.enableLyricSticker())) || !C739500Ssr.LJIIIZ(effect)) && !C739500Ssr.LJ(effect) && ((!C739500Ssr.LJIIJ(effect) || !publishEditModel.isInCoverEditPage()) && !C739500Ssr.LJIILLIIL(effect) && ((!VideoPublishEditModelExt.LJJIL(publishEditModel) || (!C739500Ssr.LJIIIZ(effect) && !C739500Ssr.LIZLLL(effect))) && ((!C739500Ssr.LJIIZILJ(effect) || !CreativeLoginDSLKt.LJIIIIZZ()) && ((!C739500Ssr.LJI(effect) || C739500Ssr.LJIJ(effect)) && ((!VideoPublishEditModelExt.LJJIJIL(publishEditModel) || !C739500Ssr.LJIIJJI(effect)) && ((!C739500Ssr.LJFF(effect) || (C0L8U.LIZ() && !VideoPublishEditModelExt.LJJIL(publishEditModel) && !publishEditModel.isImageEditMode() && !publishEditModel.isShowRedPackSticker && !C2268221DjV.LIZ().getAccountService().isChildrenMode() && !ComplianceServiceProvider.teenModeService().isTeenModeON() && !Intrinsics.areEqual(publishEditModel.getEditReportModel().getShootWay(), "shopping_comment") && !VideoPublishEditModelExt.LJJIJLIJ(publishEditModel) && (shootWay = publishEditModel.getEditReportModel().getShootWay()) != null && !StringsKt__StringsJVMKt.startsWith$default(shootWay, "diary_lite", false, 2, null) && (((commentVideoModel = publishEditModel.commentVideoModel) == null || commentVideoModel.getType() != 5) && !VideoPublishEditModelExt.LJJIZ(publishEditModel)))) && !(C739500Ssr.LJII(effect) & EnableTakeDownHashTagSticker.getEnable()) && (c0s5c == null || !c0s5c.nI0(effect)))))))))) {
            return true;
        }
        return false;
    }
}
