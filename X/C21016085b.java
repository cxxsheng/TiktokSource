package X;

import Y.AObjectS144S0100000_4;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.085b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21016085b extends AbsLVFeedPresenter {
    public String b;
    public final AObjectS144S0100000_4 c = new AObjectS144S0100000_4(this, 184);
    public final AObjectS144S0100000_4 d = new AObjectS144S0100000_4(this, 183);

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String eventType;
        QLiveData<Pair<String, Boolean>> currentResolution;
        super.onUnBind();
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        InterfaceC23475091q interfaceC23475091qLIZ = C2202108dE.LIZ(fragmentActivityActivity, eventType);
        if (interfaceC23475091qLIZ != null && (currentResolution = interfaceC23475091qLIZ.getCurrentResolution()) != null) {
            currentResolution.removeObserver(this.c);
        }
        ((QPlayVM) ViewModelProviders.of(this.videoItemParams.fragment).get(QPlayVM.class)).s.removeObserver(this.d);
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Pair<String, Boolean>> currentResolution;
        super.observeVM(fragment);
        if (fragment != null) {
            QPlayVM qPlayVM = (QPlayVM) ViewModelProviders.of(this.videoItemParams.fragment).get(QPlayVM.class);
            InterfaceC23475091q interfaceC23475091qLIZ = C2202108dE.LIZ(getQContext().activity(), this.videoItemParams.getEventType());
            if (interfaceC23475091qLIZ != null && (currentResolution = interfaceC23475091qLIZ.getCurrentResolution()) != null) {
                currentResolution.observe(fragment, this.c);
            }
            qPlayVM.s.observe(fragment, this.d);
        }
    }
}
