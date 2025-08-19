package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Dt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2379009Dt extends QPresenter {
    public VideoItemParams a;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if (qModel != null && (qModel instanceof VideoItemParams)) {
            this.a = (VideoItemParams) qModel;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().view(), new DebounceOnClickListener() { // from class: X.09E1
            {
                super(1500L);
            }

            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                Aweme aweme;
                VideoItemParams videoItemParams = this.a.a;
                if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                    C2379009Dt c2379009Dt = this.a;
                    C2378209Dl.LIZ.onVideoCardClickEvent(aweme, "go_detail");
                    FragmentActivity fragmentActivityActivity = c2379009Dt.getQContext().activity();
                    VideoItemParams videoItemParams2 = c2379009Dt.a;
                    Intrinsics.checkNotNull(videoItemParams2);
                    FragmentActivity context = c2379009Dt.getQContext().activity();
                    Intrinsics.checkNotNullParameter(context, "context");
                    C1701880uHP.LIZ(fragmentActivityActivity, videoItemParams2, false, false, new C09E5());
                }
            }
        });
    }
}
