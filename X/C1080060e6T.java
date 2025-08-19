package X;

import android.content.Context;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.school.SchoolCircleBtnType;
import com.ss.android.ugc.aweme.school.api.SchoolConfig;
import com.ss.android.ugc.aweme.school.api.SchoolParams;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.social.SocialData;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e6T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1080060e6T implements InterfaceC1080070e6U {
    public static final C1080060e6T LIZ = new C1080060e6T();

    @Override // X.InterfaceC1080070e6U
    public final String LIZLLL() {
        return BrandService.INSTANCE.getString(SchoolService.INSTANCE.getSchoolConfig().getSchoolCircleShootBtnTitle());
    }

    public static void LJ(String str, Function2 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        SchoolService.INSTANCE.addSchoolDetailParams(str, builder);
    }

    @Override // X.InterfaceC1080070e6U
    public final void LIZ(BaseShortVideoContext baseShortVideoContext, boolean z) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        Boolean bool = null;
        Integer num = null;
        if (SchoolService.INSTANCE.getSchoolConfig().getNeedLocation()) {
            SocialData socialData = baseShortVideoContext.getSocialData();
            if (z) {
                num = 1;
            }
            socialData.setDistributeCircle(num);
            baseShortVideoContext.getSocialData().setFakeDistributeCircle(Boolean.FALSE);
            return;
        }
        baseShortVideoContext.getSocialData().setDistributeCircle(null);
        SocialData socialData2 = baseShortVideoContext.getSocialData();
        if (z) {
            bool = Boolean.TRUE;
        }
        socialData2.setFakeDistributeCircle(bool);
    }

    @Override // X.InterfaceC1080070e6U
    public final boolean LIZJ(SchoolCircleBtnType btnType, VideoPublishEditModel baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "baseShortVideoContext");
        SchoolService schoolService = SchoolService.INSTANCE;
        SchoolConfig schoolConfig = schoolService.getSchoolConfig();
        if (!schoolConfig.isEnabled() || !schoolService.shouldShowSchoolDaily()) {
            return false;
        }
        int i = C0ULX.LIZ[btnType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (!schoolConfig.getEnableCameraPostPageSchoolCircle()) {
                    return false;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else if (!schoolConfig.getEnableCameraEditPageSchoolCircle()) {
            return false;
        }
        return CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"direct_shoot", "school_daily", "campus_circle_button", "school_detail_shoot_button", "school_detail_player_shoot_button"}), baseShortVideoContext.getEditReportModel().getShootWay());
    }

    @Override // X.InterfaceC1080070e6U
    public final void LIZIZ(Context context, SchoolCircleBtnType btnType, Function0<Unit> success, Function0<Unit> fail) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(fail, "fail");
        SchoolService schoolService = SchoolService.INSTANCE;
        if (!schoolService.getSchoolConfig().getPublishBlocked()) {
            success.invoke();
            return;
        }
        if (Intrinsics.areEqual(schoolService.schoolVerifyState().getValue(), Boolean.TRUE)) {
            success.invoke();
            return;
        }
        int i = C0ULX.LIZ[btnType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "video_post_page";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "video_edit_page";
        }
        SchoolParams.Builder builder = new SchoolParams.Builder();
        builder.enterFrom(str);
        builder.enterMethod("publish");
        builder.context(context);
        builder.fromBlock(false);
        builder.btnText("确认并发布");
        builder.needHint(false);
        builder.onSuccess(success);
        builder.onFailed(fail);
        schoolService.openSchoolVerify(builder.build());
    }
}
