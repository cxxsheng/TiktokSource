package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.view.ILivePlayerView;
import com.ss.android.ugc.aweme.live.ILive;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.160T, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C160T {
    public final ViewGroup LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final ILiveService LIZLLL;
    public View LJ;
    public ILivePlayerView LJFF;
    public Function1<? super Long, Unit> LJI;
    public Function1<? super Long, Unit> LJII;
    public Function1<? super Long, Unit> LJIIIIZZ;
    public Room LJIIIZ;
    public final Lazy LJIIJ;

    public final void LIZ() {
        ILivePlayerView iLivePlayerView = this.LJFF;
        if (iLivePlayerView != null) {
            iLivePlayerView.stop(false);
        }
        ILivePlayerView iLivePlayerView2 = this.LJFF;
        if (iLivePlayerView2 != null) {
            iLivePlayerView2.detachParentView();
        }
        this.LIZIZ.setVisibility(8);
        this.LJFF = null;
    }

    public C160T(ViewGroup outBox, View dragView, View closeBtn, ILive liveService) {
        Intrinsics.checkNotNullParameter(outBox, "outBox");
        Intrinsics.checkNotNullParameter(dragView, "dragView");
        Intrinsics.checkNotNullParameter(closeBtn, "closeBtn");
        Intrinsics.checkNotNullParameter(liveService, "liveService");
        this.LIZ = outBox;
        this.LIZIZ = dragView;
        this.LIZJ = closeBtn;
        this.LIZLLL = liveService;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 357));
    }
}
