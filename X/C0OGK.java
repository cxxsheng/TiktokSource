package X;

import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import com.bytedance.android.livesdk.livecommerce.playback.list.repository.PlaybackPromotionListDataSource;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OGK, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OGK extends QStateViewModel<C0OG7> implements C0OGQ {
    public final C620420OEz d;
    public final C0OGQ e;
    public PlaybackPromotionListDataSource.LoadState f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;

    @Override // X.C0OGQ
    public final void LJLLILLLL() {
        this.e.LJLLILLLL();
    }

    @Override // X.C0OGQ
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        return this.e.add(disposable);
    }

    public final void Zk1(C0OGL response) {
        Intrinsics.checkNotNullParameter(response, "response");
        setState(new ALambdaS898S0100000_14(response, 94));
        C2330211G3c.LIZLLL(this, C0OGP.LIZ);
    }

    public final void al1(boolean z, PlaybackPromotionListDataSource.LoadState state) {
        C090S c0ogm;
        Intrinsics.checkNotNullParameter(state, "state");
        this.f = state;
        if (z) {
            c0ogm = new C0OGN(state);
        } else {
            c0ogm = new C0OGM(state);
        }
        C2330211G3c.LIZLLL(this, c0ogm);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OGK(C620420OEz params, C0OG9 disposableScope) {
        super(new C0OG7(null, null));
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.d = params;
        this.e = disposableScope;
        this.f = PlaybackPromotionListDataSource.LoadState.SUCCESS;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS845S0100000_14(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS845S0100000_14(this, 146));
        this.i = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS845S0100000_14(this, 145));
    }
}
