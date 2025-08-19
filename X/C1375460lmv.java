package X;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.sticker.transition.ChooseInfoStickerTransition;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import java.util.concurrent.LinkedBlockingQueue;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0lmv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375460lmv implements ByteXGenericLifecycleObserver {
    public FragmentActivity a;
    public final FrameLayout b;
    public final InterfaceC1375540ln3 c;
    public ChooseInfoStickerTransition d;
    public View e;
    public final VideoPublishEditModel f;
    public C1366850lZ2 g;
    public StyleTabLayout h;
    public boolean i;
    public ViewPagerBottomSheetBehavior j;
    public final InterfaceC1366820lYz k;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        C1354650lFM c1354650lFMLIZJ = C1375450lmu.LIZJ(this.a);
        ((LinkedBlockingQueue) c1354650lFMLIZJ.a.LIZJ).clear();
        ((LinkedBlockingQueue) c1354650lFMLIZJ.k).clear();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        this.e = null;
        this.a = null;
    }

    @Subscribe
    public void onEvent(C459680Htb c459680Htb) {
        if (NetUtils.LIZLLL(this.a)) {
            C1354650lFM c1354650lFMLIZJ = C1375450lmu.LIZJ(this.a);
            c1354650lFMLIZJ.l = true;
            c1354650lFMLIZJ.al1();
        } else {
            C1354650lFM c1354650lFMLIZJ2 = C1375450lmu.LIZJ(this.a);
            c1354650lFMLIZJ2.a.getClass();
            c1354650lFMLIZJ2.l = false;
        }
    }

    public C1375460lmv(FragmentActivity fragmentActivity, FrameLayout frameLayout, VideoPublishEditModel videoPublishEditModel, InterfaceC1366820lYz interfaceC1366820lYz, C1375480lmx c1375480lmx) {
        this.k = interfaceC1366820lYz;
        this.a = fragmentActivity;
        this.b = frameLayout;
        this.c = c1375480lmx;
        this.f = videoPublishEditModel;
    }
}
