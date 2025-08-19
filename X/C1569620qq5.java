package X;

import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.ad.container.settings.LandPageCommentTabConfig;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.ab.AdServiceRecordGuidanceAB;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qq5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569620qq5 {
    public static final Aweme LIZ(C1569680qqB delegateModel) {
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        return AwemeService.LJIJI().LJIIJJI(String.valueOf(delegateModel.LIZIZ.getLong("ad_id")));
    }

    public static final boolean LIZLLL(C1569680qqB delegateModel) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        Aweme awemeLIZ = LIZ(delegateModel);
        if (awemeLIZ != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZ)) != null && awemeRawAdLIZIZ.getPlatformTrustPageInfo() != null) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(C1569680qqB delegateModel) {
        AwemeRawAd awemeRawAdLIZIZ;
        StyleTemplate styleTemplate;
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        Aweme awemeLIZ = LIZ(delegateModel);
        if (awemeLIZ != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZ)) != null && (styleTemplate = awemeRawAdLIZIZ.styleTemplate) != null) {
            return AwemeRawAdMigrationUtils.LIZJ(styleTemplate, "1271");
        }
        return false;
    }

    public static final boolean LJ(C1569680qqB delegateModel) {
        boolean z;
        String qponLandLabelUrlV2;
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZ(delegateModel));
        if (awemeRawAdLIZIZ != null && (qponLandLabelUrlV2 = awemeRawAdLIZIZ.getQponLandLabelUrlV2()) != null && qponLandLabelUrlV2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final boolean LJFF(C1569680qqB delegateModel) {
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        Aweme awemeLIZ = LIZ(delegateModel);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZ);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isHardAd() && !CommonAdUtilsKt.LJIIJ(awemeLIZ) && ((C0UQF) AdServiceRecordGuidanceAB.LIZIZ.getValue()).LIZ()) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(C1569680qqB delegateModel) {
        boolean zIsRealAuthor;
        AwemeRawAd awemeRawAdLIZIZ;
        AdConvertCommentModel adConvertCommentModel;
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        Aweme awemeLIZ = LIZ(delegateModel);
        if (((Boolean) LandPageCommentTabConfig.LIZ.getValue()).booleanValue()) {
            zIsRealAuthor = true;
        } else {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZ);
            if (awemeRawAdLIZIZ2 != null) {
                zIsRealAuthor = awemeRawAdLIZIZ2.isRealAuthor();
            } else {
                zIsRealAuthor = false;
            }
        }
        C1569690qqC c1569690qqC = delegateModel.LJIIIIZZ;
        if ((c1569690qqC != null && c1569690qqC.LIZ) || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZ)) == null || (adConvertCommentModel = awemeRawAdLIZIZ.getAdConvertCommentModel()) == null || !adConvertCommentModel.getLandingPageShow() || !zIsRealAuthor) {
            return false;
        }
        return true;
    }
}
