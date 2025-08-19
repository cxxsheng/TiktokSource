package X;

import Y.ACListenerS34S0200000_21;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XmL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862860XmL extends SearchBasePresenter {
    public FrameLayout i;
    public CircleImageView j;
    public Comment k;

    public final void c0(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.i = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_t_res_0x7f0a5f91);
        CircleImageView circleImageView = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_avatar);
        C1044620dBJ.LJJJLZIJ(DimensUtilKt.LIZIZ(40), DimensUtilKt.LIZIZ(40), circleImageView);
        this.j = circleImageView;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        boolean z;
        User user;
        Comment comment;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C389501Wo.LIZ) {
            c0(getView());
        }
        List<Comment> list = model.n;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        UrlModel avatarThumb = null;
        if (!z) {
            List<Comment> list2 = model.n;
            if (list2 != null) {
                comment = list2.get(0);
            } else {
                comment = null;
            }
            this.k = comment;
        }
        try {
            int iLIZIZ = DimensUtilKt.LIZIZ(40);
            CircleImageView circleImageView = this.j;
            Comment comment2 = this.k;
            if (comment2 != null && (user = comment2.getUser()) != null) {
                avatarThumb = user.getAvatarThumb();
            }
            FrescoHelper.LJI(circleImageView, avatarThumb, iLIZIZ, iLIZIZ, "AvatarPresenter");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.sin35.sin36", "biavv", "java/lang/Exception", ProfileManager.VERSION);
        }
        CircleImageView circleImageView2 = this.j;
        if (circleImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(circleImageView2, new ACListenerS34S0200000_21(model, this, 5));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        c0(view);
    }
}
