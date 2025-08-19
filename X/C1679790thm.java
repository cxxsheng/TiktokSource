package X;

import Y.AObjectS141S0100000_1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0thm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679790thm implements InterfaceC21590319Us {
    public final VideoItemParams a;

    @Override // X.InterfaceC21590319Us
    public final void LJIJJ() {
        IPlayerManager iPlayerManagerLIZ = LIZ();
        if (iPlayerManagerLIZ != null) {
            iPlayerManagerLIZ.LJIJJ();
        }
    }

    @Override // X.InterfaceC21590319Us
    public final long getCurrentPosition() {
        IPlayerManager iPlayerManagerLIZ = LIZ();
        if (iPlayerManagerLIZ != null) {
            return iPlayerManagerLIZ.getCurrentPosition();
        }
        return 0L;
    }

    public final IPlayerManager LIZ() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        VideoItemParams videoItemParams = this.a;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            return feedPlayerContext.LJIIJ();
        }
        return null;
    }

    public C1679790thm(VideoItemParams videoItemParams) {
        this.a = videoItemParams;
    }

    @Override // X.InterfaceC21590319Us
    public final void seek(float f) {
        IPlayerManager iPlayerManagerLIZ = LIZ();
        if (iPlayerManagerLIZ != null) {
            iPlayerManagerLIZ.seek(f);
        }
    }

    @Override // X.InterfaceC21590319Us
    public final Callable<C1399070mP0> LJ(float f) {
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        IPlayerManager iPlayerManagerLIZ = LIZ();
        if (iPlayerManagerLIZ != null && (iSimPlayerLLIIJLIL = iPlayerManagerLIZ.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
            return videoInfoProvider.LJ(f);
        }
        return null;
    }

    @Override // X.InterfaceC21590319Us
    public final void LJJIL(float f) {
        AbstractC1970207gv abstractC1970207gv;
        Fragment fragment;
        FragmentActivity activity;
        VideoItemParams videoItemParams = this.a;
        Object obj = null;
        if (videoItemParams != null) {
            obj = videoItemParams.mFeedContext;
        }
        if ((obj instanceof BaseListFragmentPanel) && (abstractC1970207gv = (AbstractC1970207gv) obj) != null && (fragment = abstractC1970207gv.getFragment()) != null && (activity = fragment.getActivity()) != null) {
            ((C1679780thl) new ViewModelProvider(activity).get(C1679780thl.class)).l.setValue(Float.valueOf(f));
        }
    }

    @Override // X.InterfaceC21590319Us
    public final void LLILLIZIL(LifecycleOwner owner, Function1<? super Long, Unit> callback) {
        AbstractC1970207gv abstractC1970207gv;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        VideoItemParams videoItemParams = this.a;
        Object obj = null;
        if (videoItemParams != null) {
            obj = videoItemParams.mFeedContext;
        }
        if ((obj instanceof BaseListFragmentPanel) && (abstractC1970207gv = (AbstractC1970207gv) obj) != null && (fragment = abstractC1970207gv.getFragment()) != null) {
            ((QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class)).h.observe(owner, new AObjectS141S0100000_1(callback, 29));
        }
    }

    @Override // X.InterfaceC21590319Us
    public final void LLIZLLLIL(LifecycleOwner owner, Function0<Unit> callback) {
        AbstractC1970207gv abstractC1970207gv;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        VideoItemParams videoItemParams = this.a;
        Object obj = null;
        if (videoItemParams != null) {
            obj = videoItemParams.mFeedContext;
        }
        if ((obj instanceof BaseListFragmentPanel) && (abstractC1970207gv = (AbstractC1970207gv) obj) != null && (fragment = abstractC1970207gv.getFragment()) != null) {
            C1680020ti9 mRenderReady = ((QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class)).b;
            Intrinsics.checkNotNullExpressionValue(mRenderReady, "mRenderReady");
            C979103lS.LIZ(mRenderReady, owner, new AObjectS141S0100000_1(callback, 28));
        }
    }
}
