package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.live.ILiveDistributeService;
import com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper;
import com.ss.android.ugc.aweme.live.distribute.ILiveDistributeTagView;
import com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerConfig;
import com.ss.android.ugc.aweme.live.distribute.LynxLiveTagView;
import com.ss.android.ugc.aweme.live.distribute.ReplayDistributePlayerConfig;
import com.ss.android.ugc.aweme.live.distribute.player.LiveDistributePlayerHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aV6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941570aV6 implements ILiveDistributeService {
    public static final C941570aV6 LIZ = new C941570aV6();

    @Override // com.ss.android.ugc.aweme.live.ILiveDistributeService
    public final ILiveDistributePlayerHelper provideLivePlayerHelper(LiveDistributePlayerConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new LiveDistributePlayerHelper(config);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveDistributeService
    public final IReplayDistributePlayerHelper provideReplayPlayerHelper(ReplayDistributePlayerConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new C941550aV4(config);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveDistributeService
    public final LynxUI<View> provideTagLynxView(LynxContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LynxLiveTagView(context);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveDistributeService
    public final ILiveDistributeTagView provideSingleTag(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        C941410aUq c941410aUq = new C941410aUq(context, i2);
        c941410aUq.updateTagByScene(i);
        return c941410aUq;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveDistributeService
    public final void updatePaidCountDownText(ILiveDistributeTagView view, boolean z, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.updatePaidStatus(z, z2, j);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveDistributeService
    public final ILiveDistributeTagView provideLiveTagView(Context context, Room room, boolean z, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        C941410aUq c941410aUq = new C941410aUq(context, i);
        c941410aUq.updateLiveTag(room, z);
        return c941410aUq;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveDistributeService
    public final ILiveDistributeTagView provideReplayTagView(Context context, Episode episode, boolean z, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(episode, "episode");
        C941410aUq c941410aUq = new C941410aUq(context, i);
        c941410aUq.updateReplayTag(episode, z);
        return c941410aUq;
    }
}
