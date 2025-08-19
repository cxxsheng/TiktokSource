package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.listen.v2.presenter.video.ListenAwemeBaseVideoPresenter;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YTN, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YTN extends ListenAwemeBaseVideoPresenter {
    public ViewTreeObserverOnPreDrawListenerC540960L3j o;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.video.ListenAwemeBaseVideoPresenter, com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        View view;
        ViewTreeObserver viewTreeObserver;
        super.onUnBind();
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.k;
        if (videoSurfaceHolderImpl != null && (view = videoSurfaceHolderImpl.getView()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this.o);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YTN(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.video.ListenAwemeBaseVideoPresenter
    public final void d0(ViewGroup container) {
        View view;
        C20140813kZ c20140813kZ;
        Aweme aweme;
        Video video;
        Aweme aweme2;
        Video video2;
        int height;
        View view2;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(container, "container");
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.k;
        if (videoSurfaceHolderImpl != null && (view2 = videoSurfaceHolderImpl.getView()) != null && (layoutParams = view2.getLayoutParams()) != null) {
            layoutParams.width = -1;
            layoutParams.height = -1;
        }
        VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.k;
        if (videoSurfaceHolderImpl2 != null && (view = videoSurfaceHolderImpl2.getView()) != null && (c20140813kZ = this.b) != null && (aweme = c20140813kZ.getAweme()) != null && (video = aweme.getVideo()) != null) {
            int width = video.getWidth();
            C20140813kZ c20140813kZ2 = this.b;
            if (c20140813kZ2 != null && (aweme2 = c20140813kZ2.getAweme()) != null && (video2 = aweme2.getVideo()) != null && width < (height = video2.getHeight()) && width / height < 0.75f) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC540960L3j viewTreeObserverOnPreDrawListenerC540960L3j = new ViewTreeObserverOnPreDrawListenerC540960L3j(view, width, height);
                this.o = viewTreeObserverOnPreDrawListenerC540960L3j;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, viewTreeObserverOnPreDrawListenerC540960L3j);
            }
        }
    }
}
