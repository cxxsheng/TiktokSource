package X;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.flowfeed.view.MixVideoAvatarImageWithVerifyV2;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.UserVerify;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863870Xny extends C0Y2V<InterfaceC863880Xnz> {
    public FrameLayout c;
    public CircleImageView d;
    public MixVideoAvatarImageWithVerifyV2 e;

    @Override // X.C0Y2V
    public final void U() {
        this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n_t_res_0x7f0a5f91);
        this.d = (CircleImageView) getQuery().find(R.id.user_avatar).viewNullable();
    }

    @Override // X.C0Y2V
    public final void T(QModel qModel) {
        Comment comment;
        User user;
        int iLIZIZ;
        int iLIZIZ2;
        Object objLIZLLL;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        InterfaceC863880Xnz interfaceC863880Xnz = (InterfaceC863880Xnz) qModel;
        if (interfaceC863880Xnz != null && (comment = interfaceC863880Xnz.getComment()) != null && (user = comment.getUser()) != null) {
            CircleImageView circleImageView = this.d;
            if (circleImageView != null && (layoutParams2 = circleImageView.getLayoutParams()) != null) {
                iLIZIZ = layoutParams2.width;
            } else {
                iLIZIZ = (int) C850710XIs.LIZIZ(40);
            }
            CircleImageView circleImageView2 = this.d;
            if (circleImageView2 != null && (layoutParams = circleImageView2.getLayoutParams()) != null) {
                iLIZIZ2 = layoutParams.height;
            } else {
                iLIZIZ2 = (int) C850710XIs.LIZIZ(40);
            }
            FrescoHelper.LJI(this.d, user.getAvatarThumb(), iLIZIZ, iLIZIZ2, "AvatarPresenter");
            UserVerify userVerify = new UserVerify(user.getAvatarThumb(), user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), null);
            if (this.e == null) {
                this.e = new MixVideoAvatarImageWithVerifyV2(getView().getContext());
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams3.gravity = 8388693;
                FrameLayout frameLayout = this.c;
                if (frameLayout != null) {
                    frameLayout.addView(this.e, layoutParams3);
                }
            }
            MixVideoAvatarImageWithVerifyV2 mixVideoAvatarImageWithVerifyV2 = this.e;
            if (mixVideoAvatarImageWithVerifyV2 != null) {
                mixVideoAvatarImageWithVerifyV2.setVisibility(0);
                mixVideoAvatarImageWithVerifyV2.setUserData(userVerify, true);
            }
            if (TextUtils.isEmpty(UserNameUtils.LIZLLL(user))) {
                objLIZLLL = C1345890l1E.LIZLLL(getView().getContext(), 0, null, user.getNickname());
                Intrinsics.checkNotNull(objLIZLLL);
            } else {
                objLIZLLL = UserNameUtils.LIZLLL(user);
            }
            CircleImageView circleImageView3 = this.d;
            if (circleImageView3 != null) {
                circleImageView3.setContentDescription(getView().getResources().getString(R.string.__res_0x7f110838, objLIZLLL));
            }
        }
    }
}
