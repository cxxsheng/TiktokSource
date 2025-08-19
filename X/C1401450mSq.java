package X;

import Y.ACListenerS66S0100000_29;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mSq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401450mSq extends MomentSyncPresenter {
    public final InterfaceC1403230mVi n;
    public View o;
    public C1401370mSi p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1401450mSq(InterfaceC1403230mVi unionContext) {
        super(0);
        Intrinsics.checkNotNullParameter(unionContext, "unionContext");
        this.n = unionContext;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        View view = this.o;
        if ((view instanceof ImageView) && (imageView = (ImageView) view) != null) {
            imageView.setImageResource(R.drawable.__res_0x7f081d67);
            C1072340du1.LJ(imageView, 0);
            C1072340du1.LIZ(imageView, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.mnz);
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS66S0100000_29(this, 11));
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void T(VideoItemParams videoItemParams) {
        Fragment fragment;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.T(videoItemParams);
        if ((!hasBind() || this.p == null) && (fragment = videoItemParams.fragment) != null && (activity = fragment.getActivity()) != null) {
            this.p = C1401330mSe.LIZ(activity);
        }
    }
}
