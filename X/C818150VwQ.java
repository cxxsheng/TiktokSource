package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.aweme.fluent.FluentInject;
import com.ss.android.ugc.aweme.feed.experiment.FeedSyncPresenterBindLeakOpt;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.Lazy;

/* renamed from: X.0VwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C818150VwQ extends QPresenter implements QIMust, FluentInject {
    public boolean hasBind;
    public boolean isInit;
    public VideoItemParams videoItemParams;

    @Override // com.bytedance.aweme.fluent.FluentInject
    public void fluentInject() {
    }

    public void mustUnbind() {
    }

    public void observeVM(Fragment fragment) {
    }

    public void onBindSafe(QModel qModel) {
    }

    public void unBindSafe() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        if (this.hasBind) {
            unBindSafe();
            this.hasBind = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        FragmentActivity activity;
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        this.videoItemParams = videoItemParams;
        if (videoItemParams == null || (activity = videoItemParams.feedItemFragment.getActivity()) == null) {
            return;
        }
        Lazy lazy = FeedSyncPresenterBindLeakOpt.LIZ;
        if ((((Boolean) FeedSyncPresenterBindLeakOpt.LIZ.getValue()).booleanValue() && (activity.isFinishing() || activity.isDestroyed())) || C979703lY.LIZ(this.videoItemParams)) {
            return;
        }
        onBindSafe(qModel);
        if (!this.isInit) {
            this.isInit = true;
            fluentInject();
            observeVM(this.videoItemParams.feedItemFragment);
        }
        this.hasBind = true;
    }

    public void mustBind(QModel qModel, QUIManager qUIManager) {
        if (qModel != null) {
            this.videoItemParams = (VideoItemParams) qModel;
        }
    }
}
