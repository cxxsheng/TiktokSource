package X;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707340uQD {
    public static final /* synthetic */ int LIZJ = 0;
    public C1707360uQF LIZ;
    public C1708530uS8 LIZIZ;

    public final void LIZ() {
        C1708530uS8 c1708530uS8;
        C1708530uS8 c1708530uS82 = this.LIZIZ;
        if (c1708530uS82 != null && c1708530uS82.getVisibility() == 0 && (c1708530uS8 = this.LIZIZ) != null) {
            c1708530uS8.LIZJ(false);
        }
    }

    public final void LIZIZ() {
        C1707360uQF c1707360uQF;
        C1707360uQF c1707360uQF2 = this.LIZ;
        if (c1707360uQF2 != null && c1707360uQF2.getVisibility() == 0 && (c1707360uQF = this.LIZ) != null) {
            c1707360uQF.LIZJ(false);
        }
    }

    public final void LIZJ(SessionInfo sessionInfo, Message curMsg, View itemView, boolean z, Function0 function0) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(curMsg, "curMsg");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (C1731680v3T.LJII(curMsg) && ((Boolean) function0.invoke()).booleanValue()) {
            if (CommonExtKt.LJIJ(curMsg)) {
                if (!curMsg.isSelf() && !curMsg.isDeleted() && !curMsg.isRecalled() && CommonExtKt.LJIJ(curMsg) && !CommonExtKt.LJJJLL(curMsg)) {
                    IMUser singleChatFromUser = sessionInfo.getSingleChatFromUser();
                    if (singleChatFromUser == null || singleChatFromUser.getFollowStatus() != 2 || CommonExtKt.LJIILIIL(curMsg)) {
                        if (!sessionInfo.isThreadRoot() && (sessionInfo instanceof GroupSessionInfo) && Intrinsics.areEqual(((GroupSessionInfo) sessionInfo).getGroupType(), LiveAudienceAvatarConfig.DEFAULT)) {
                            GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                            if (!GroupPFPHelper.LJIIIIZZ(curMsg)) {
                            }
                        }
                        LIZIZ();
                        LIZ();
                    }
                    LIZIZ();
                    if (this.LIZIZ == null) {
                        this.LIZIZ = new C1708530uS8((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k5h), sessionInfo);
                    }
                    C1708530uS8 c1708530uS8 = this.LIZIZ;
                    if (c1708530uS8 != null) {
                        c1708530uS8.g = z;
                        c1708530uS8.a = curMsg;
                        c1708530uS8.LJFF();
                    }
                    C1708530uS8 c1708530uS82 = this.LIZIZ;
                    if (c1708530uS82 != null) {
                        c1708530uS82.LJI();
                    }
                } else {
                    LIZIZ();
                    LIZ();
                }
            } else if (!sessionInfo.isThreadRoot()) {
                if (this.LIZ == null) {
                    this.LIZ = new C1707360uQF((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k4u), sessionInfo);
                }
                C1707360uQF c1707360uQF = this.LIZ;
                if (c1707360uQF != null) {
                    c1707360uQF.a = curMsg;
                    c1707360uQF.LJFF();
                }
                LIZ();
            }
        } else {
            LIZIZ();
            LIZ();
        }
        C1707360uQF c1707360uQF2 = this.LIZ;
        if (c1707360uQF2 != null) {
            View parentView = c1707360uQF2.getParentView();
            if (parentView != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k4v);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if (z) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.im_bg_back_quick_reply_icon_wallpaper);
                }
            } else {
                if (ABIMExperienceOptPart1.LJIILJJIL()) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                        return;
                    }
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(ABIMExperienceOptPart1.LJIIIZ());
                    AhaUtil.Companion.getClass();
                    gradientDrawable.setCornerRadius(C1865690yXc.LIZ(20.0f));
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
                    return;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    return;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.im_bg_back_quick_reply_icon);
            }
        }
    }
}
