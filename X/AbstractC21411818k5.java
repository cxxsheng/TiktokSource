package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18k5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21411818k5 extends QPresenter {
    public boolean a;
    public boolean b;

    public void T() {
    }

    public void U(VideoItemParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public void observeVM(Fragment fragment) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        if (this.a) {
            this.a = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        VideoItemParams videoItemParams;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            if (!this.b) {
                this.b = true;
                T();
                observeVM(videoItemParams.feedItemFragment);
            }
            U(videoItemParams);
            this.a = true;
        }
    }
}
