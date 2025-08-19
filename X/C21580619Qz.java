package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.services.scheduledpublish.ScheduledPublishShowLocationExperiment;
import com.ss.android.ugc.aweme.videoanalyzeentrance.v2.PrivateStatusSettingNewStyleView;
import com.ss.ugc.aweme.TimerInfoStruct;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21580619Qz extends AbstractC547890LUa {
    public static Aweme LIZJ;
    public static FeedParam LIZLLL;
    public static boolean LJ;
    public static Aweme LJFF;
    public static boolean LJI;
    public final boolean LIZIZ;

    public C21580619Qz(boolean z) {
        this.LIZIZ = z;
    }

    @Override // X.AbstractC547890LUa
    public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        return new BaseDetailBottomOperation(managerContext) { // from class: X.19R0
            @Override // X.C0LUY
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d0b5e;
            }

            @Override // X.C0LUY
            public final String getTag() {
                return "PrivateStatusSetting";
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
            public final boolean LJFF() {
                String eventType;
                AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
                Aweme value = this.LJ.f.getValue();
                FeedParam value2 = this.LJ.d.getValue();
                if (value2 != null) {
                    eventType = value2.getEventType();
                } else {
                    eventType = null;
                }
                return anonymousClass1164.LJIIJ(value, eventType);
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
            public final AbstractC550300LbN LIZLLL() {
                Aweme awemeB2;
                VideoControl videoControl;
                TimerInfoStruct timerInfoStruct;
                VideoControl videoControl2;
                boolean zEnableShow = ScheduledPublishShowLocationExperiment.INSTANCE.enableShow();
                Aweme awemeB22 = this.LIZ.b2();
                boolean z = false;
                if (awemeB22 != null && (videoControl2 = awemeB22.getVideoControl()) != null && videoControl2.timerStatus == 0) {
                    z = true;
                }
                if (z && zEnableShow && (awemeB2 = this.LIZ.b2()) != null && (videoControl = awemeB2.getVideoControl()) != null && (timerInfoStruct = videoControl.timerInfo) != null && timerInfoStruct.getPublishTime() != null) {
                    View view = this.LIZIZ;
                    if (view == null) {
                        return null;
                    }
                    return new PrivateStatusSettingNewStyleView(view, this.LIZ);
                }
                View view2 = this.LIZIZ;
                if (view2 == null) {
                    return null;
                }
                return new PrivateStatusSettingNewStyleView(view2, this.LIZ);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(managerContext);
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
            }
        };
    }

    public final boolean LJ(Aweme aweme, FeedParam feedParam) {
        if (AccountProxyService.userService().isMe(aweme.getAuthorUid()) && feedParam.isVideoDiary() && !Intrinsics.areEqual(feedParam.getEventType(), "monthly_diary")) {
            return true;
        }
        return false;
    }

    @Override // X.C0LUZ
    public final boolean LIZ(Aweme aweme, FeedParam param) {
        boolean z;
        VideoControl videoControl;
        TimerInfoStruct timerInfoStruct;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String storyUpload = aweme.getStoryUpload();
        if ((storyUpload != null && storyUpload.length() != 0) || MomentService.INSTANCE.LJJJJ(aweme)) {
            return false;
        }
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && ((C21629519e6.LJIJI(aweme) || C21629519e6.LJJJZ(aweme)) && !CollectionsKt___CollectionsKt.contains(SetsKt__SetsKt.setOf((Object[]) new Integer[]{38, 0, 24}), Integer.valueOf(param.getVideoType())))) {
            return false;
        }
        boolean zEnableShow = ScheduledPublishShowLocationExperiment.INSTANCE.enableShow();
        VideoControl videoControl2 = aweme.getVideoControl();
        if (videoControl2 != null && videoControl2.timerStatus == 0) {
            z = true;
        } else {
            z = false;
        }
        if ((z && C1693080u3D.LIZLLL(aweme) && zEnableShow && (videoControl = aweme.getVideoControl()) != null && (timerInfoStruct = videoControl.timerInfo) != null && timerInfoStruct.getPublishTime() != null) || C1073000dv5.LIZJ(aweme)) {
            return false;
        }
        if (C0LOM.LIZ(param)) {
            if (this.LIZIZ) {
                if (!Intrinsics.areEqual(LIZJ, aweme) || !Intrinsics.areEqual(LIZLLL, param)) {
                    LJ = AnonymousClass1164.LIZIZ.LJIIJ(aweme, param.getEventType());
                    LIZJ = aweme;
                    LIZLLL = param;
                }
                return LJ;
            }
            if (!Intrinsics.areEqual(LJFF, aweme) || !Intrinsics.areEqual((Object) null, param)) {
                LJI = AnonymousClass1164.LIZIZ.LJ(aweme, param.getEventType());
                LJFF = aweme;
                LIZLLL = param;
            }
            if (LJI || LJ(aweme, param)) {
                return true;
            }
            return false;
        }
        if (this.LIZIZ) {
            return AnonymousClass1164.LIZIZ.LJIIJ(aweme, param.getEventType());
        }
        AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
        if (anonymousClass1164.LJ(aweme, param.getEventType()) || LJ(aweme, param) || anonymousClass1164.LJIJ(aweme, param.getEventType())) {
            return true;
        }
        return false;
    }
}
