package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.familiar.friends_story.presenter.StoryFlowFetchPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1025430cgM implements InterfaceC972203kL {
    public Fragment LIZ;
    public LifecycleOwner LIZIZ;
    public Activity LIZJ;
    public InterfaceC986203mb LIZLLL;
    public InterfaceC973003kT LJ;
    public InterfaceC986403md LJFF;
    public StoryFlowFetchPresenter LJI;
    public String LJII;
    public Integer LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public FeedParam LJIIJJI;

    @Override // X.InterfaceC972203kL
    public final void getDataCenter() {
    }

    @Override // X.InterfaceC972203kL
    public final InterfaceC973003kT LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC972203kL
    public final InterfaceC986203mb LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC972203kL
    public final FeedParam LJJIL() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC972203kL
    public final InterfaceC986403md LJLLLL() {
        return this.LJFF;
    }

    @Override // X.InterfaceC972203kL
    public final Activity getActivity() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC972203kL
    public final String getEnterFrom() {
        return this.LJII;
    }

    @Override // X.InterfaceC972203kL
    public final String getEventType() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC972203kL
    public final Fragment getFragment() {
        return this.LIZ;
    }

    @Override // X.InterfaceC972203kL
    public final LifecycleOwner getLifecycleOwner() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC972203kL
    public final Integer getPageType() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC972203kL
    public final <T extends ViewModel> T LIZJ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Fragment fragment = this.LIZ;
        if (fragment != null) {
            return (T) ViewModelProviders.of(fragment).get(clazz);
        }
        return null;
    }
}
