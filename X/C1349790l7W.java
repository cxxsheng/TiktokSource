package X;

import Y.ACListenerS26S0200000_13;
import Y.AObserverS243S0100000_13;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.WatchLaterInfoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l7W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349790l7W extends AbstractC1079860e69 {
    public final String a;
    public final String b = "watch_later";

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    public C1349790l7W(String str) {
        this.a = str;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.b.observe(fragment, new AObserverS243S0100000_13(this, 3));
        feedItemFragmentVM.e.observe(fragment, new AObserverS243S0100000_13(this, 4));
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Integer numLIZ = getDelegate().LIZ(videoItemParams);
        C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
        if (BottomActionReverseConfig.LIZIZ(videoItemParams.getAweme(), numLIZ, videoItemParams.getEventType(), this.b)) {
            return false;
        }
        WatchLaterInfoStruct watchLaterInfoStruct = videoItemParams.getAweme().watchLaterInfo;
        if (watchLaterInfoStruct != null) {
            str = watchLaterInfoStruct.buttonText;
        } else {
            str = null;
        }
        return StringUtilsKt.isNonNullOrEmpty(str);
    }

    @Override // X.AbstractC1079860e69, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        String str;
        super.onBindSafe(qModel);
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null) {
                Aweme aweme = videoItemParams.getAweme();
                TextView textView = (TextView) getQuery().find(R.id._480_res_0x7f0aca2f).viewNullable();
                if (textView != null) {
                    WatchLaterInfoStruct watchLaterInfoStruct = aweme.watchLaterInfo;
                    if (watchLaterInfoStruct == null || (str = watchLaterInfoStruct.buttonText) == null) {
                        str = "其他未看完的视频";
                    }
                    textView.setText(str);
                }
                getQuery().clickListener(new ACListenerS26S0200000_13(this, aweme, 21));
                tryShowModule(videoItemParams);
            }
        }
    }
}
