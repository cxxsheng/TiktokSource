package X;

import Y.ACListenerS50S0200000_38;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.profile.model.FollowingListSecondaryInformationStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10yT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19462610yT extends AbstractC19460410y7<C19463010yX, C19464810yp> {
    public final ImageView LJIIIZ;

    @Override // X.InterfaceC19460510y8
    public final String getTag() {
        return "more_button_block";
    }

    @Override // X.AbstractC19460410y7
    public final void LJ() {
        ImageView imageView = this.LJIIIZ;
        if (imageView != null) {
            imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.TextPrimary));
        }
    }

    @Override // X.AbstractC19460410y7
    public final void LIZIZ(C19463010yX data) {
        boolean z;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        this.LJIIIZ.setVisibility(0);
        ImageView mMoreOptionImageView = this.LJIIIZ;
        Intrinsics.checkNotNullExpressionValue(mMoreOptionImageView, "mMoreOptionImageView");
        C05XK.LIZ(mMoreOptionImageView, UnitUtils.dp2px(26.0d), UnitUtils.dp2px(26.0d), UnitUtils.dp2px(12.0d), UnitUtils.dp2px(16.0d));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIIIZ, new ACListenerS50S0200000_38(data, this, 10));
        User user = data.LIZ;
        Intrinsics.checkNotNullParameter(user, "<this>");
        FollowingListSecondaryInformationStruct followingListSecondaryInfoStruct = user.getFollowingListSecondaryInfoStruct();
        if (followingListSecondaryInfoStruct != null && followingListSecondaryInfoStruct.getInformationPriority() == 16) {
            z = true;
        } else {
            z = false;
        }
        int i = 4;
        if (z) {
            this.LIZ.setVisibility(4);
            return;
        }
        if (data.LIZ.isUserCancelled()) {
            View view = this.LIZ;
            if (!C217000lp.LIZ) {
                i = 8;
            }
            view.setVisibility(i);
            return;
        }
        this.LIZ.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19462610yT(View view, C19464810yp config) {
        super(view, config, 4);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIIIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.n3t);
    }
}
