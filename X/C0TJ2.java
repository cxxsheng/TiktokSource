package X;

import com.ss.android.ugc.aweme.search.api.absettings.AISearchPublishCustomCover;
import com.ss.android.ugc.aweme.setting.LvCoverPublishExpr;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.AISearchCoverModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.PublishModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TJ2, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TJ2 {
    public static final boolean LIZ(CreationData creationData) {
        CoverImgModel coverImgModel;
        AISearchCoverModel aiSearchCoverModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        PublishModel publishModel = creationData.getPublishModel();
        if (publishModel == null || (coverImgModel = publishModel.getCoverImgModel()) == null || (aiSearchCoverModel = coverImgModel.getAiSearchCoverModel()) == null || !Intrinsics.areEqual(aiSearchCoverModel.getHasAllResources(), Boolean.TRUE) || !((Boolean) AISearchPublishCustomCover.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String shootWay = creationData.getEditReportModel().getShootWay();
        if (shootWay != null && shootWay.equals("lv_sync") && LvCoverPublishExpr.INSTANCE.enable()) {
            return true;
        }
        return false;
    }

    public static final String LIZJ(AISearchCoverModel aISearchCoverModel) {
        String effectId;
        String aiSearchBackground;
        Intrinsics.checkNotNullParameter(aISearchCoverModel, "<this>");
        if (StringExtKt.isNotNullOrEmpty(aISearchCoverModel.getAiSearchCover()) && (((effectId = aISearchCoverModel.getEffectId()) == null || effectId.length() == 0) && ((aiSearchBackground = aISearchCoverModel.getAiSearchBackground()) == null || aiSearchBackground.length() == 0))) {
            return "CoverWithoutEffect";
        }
        if (StringExtKt.isNotNullOrEmpty(aISearchCoverModel.getAiSearchCover()) && StringExtKt.isNotNullOrEmpty(aISearchCoverModel.getEffectId()) && StringExtKt.isNotNullOrEmpty(aISearchCoverModel.getAiSearchBackground())) {
            return "CoverWithEffect";
        }
        return "CoverError";
    }

    public static final boolean LIZLLL(CreationData creationData) {
        AISearchCoverModel aiSearchCoverModel;
        AISearchCoverModel aiSearchCoverModel2;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        CoverImgModel coverImgModel = creationData.getPublishModel().getCoverImgModel();
        if (coverImgModel == null || (aiSearchCoverModel = coverImgModel.getAiSearchCoverModel()) == null || !Intrinsics.areEqual(aiSearchCoverModel.getHasAllResources(), Boolean.TRUE) || !StringExtKt.isNotNullOrEmpty(creationData.getPublishModel().getCoverImagePath())) {
            return false;
        }
        CoverImgModel coverImgModel2 = creationData.getPublishModel().getCoverImgModel();
        if (coverImgModel2 != null && (aiSearchCoverModel2 = coverImgModel2.getAiSearchCoverModel()) != null && Intrinsics.areEqual(aiSearchCoverModel2.getHasEditCover(), Boolean.TRUE)) {
            return false;
        }
        String coverImagePath = creationData.getPublishModel().getCoverImagePath();
        String str = "";
        if (coverImagePath == null) {
            coverImagePath = "";
        }
        if (!FileUtils.LIZJ(coverImagePath)) {
            return false;
        }
        String coverImagePath2 = creationData.getPublishModel().getCoverImagePath();
        if (coverImagePath2 != null) {
            str = coverImagePath2;
        }
        if (FileUtils.LJIIJ(str) <= 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String shootWay = creationData.getEditReportModel().getShootWay();
        if (shootWay == null || !shootWay.equals("lv_sync") || !Intrinsics.areEqual(creationData.getEditReportModel().isHoldCapcutCover(), Boolean.TRUE) || !StringExtKt.isNotNullOrEmpty(creationData.getPublishModel().getCoverImagePath()) || creationData.getPublishModel().isCoverImageEdited() || !LvCoverPublishExpr.INSTANCE.enable()) {
            return false;
        }
        String coverImagePath = creationData.getPublishModel().getCoverImagePath();
        String str = "";
        if (coverImagePath == null) {
            coverImagePath = "";
        }
        if (!FileUtils.LIZJ(coverImagePath)) {
            return false;
        }
        String coverImagePath2 = creationData.getPublishModel().getCoverImagePath();
        if (coverImagePath2 != null) {
            str = coverImagePath2;
        }
        if (FileUtils.LJIIJ(str) <= 0) {
            return false;
        }
        return true;
    }
}
