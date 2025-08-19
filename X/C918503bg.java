package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModeAsyncInit;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03bg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C918503bg implements InterfaceC904803Yt, IFeedPauseModeBizModule {
    public final IFeedPauseModeBizModule LIZ;
    public final Context LIZIZ;
    public final IFeedPauseModeBizModule.ModuleName LIZJ;
    public C03XX LIZLLL;
    public InterfaceC904903Yu LJ;
    public View LJFF;
    public boolean LJI;
    public boolean LJII;

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
    public final boolean LIZIZ(VideoItemParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LIZIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
    public final C03XX LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
    public final InterfaceC904903Yu LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC904803Yt
    public final void LJI() {
        this.LJI = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
    public final View createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.createView(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
    public final IFeedPauseModeBizModule.ModuleName name() {
        return this.LIZ.name();
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
    public final IFeedPauseModeBizModule.PositionType position() {
        return this.LIZ.position();
    }

    @Override // X.InterfaceC904803Yt
    public final C03XX LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC904803Yt
    public final InterfaceC904903Yu LJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC904803Yt
    public final boolean LJFF() {
        return this.LJII;
    }

    @Override // X.InterfaceC904803Yt
    public final IFeedPauseModeBizModule.ModuleName getName() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC904803Yt
    public final View getView() {
        return this.LJFF;
    }

    public C918503bg(IFeedPauseModeBizModule module, Context context) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = module;
        this.LIZIZ = context;
        this.LIZJ = module.name();
        this.LJI = false;
        this.LIZLLL = LIZJ();
        this.LJ = LIZLLL();
        if (((Boolean) FeedPauseModeAsyncInit.LIZ.getValue()).booleanValue()) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.03bi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C918503bg c918503bg = this.a;
                    c918503bg.LJFF = c918503bg.createView(c918503bg.LIZIZ);
                }
            });
        } else {
            this.LJFF = createView(context);
        }
    }
}
