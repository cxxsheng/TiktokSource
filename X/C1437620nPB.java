package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nPB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1437620nPB implements InterfaceC1425230n5C {
    public final /* synthetic */ LiveSoundEffectHelper a;
    public final /* synthetic */ Sticker b;

    @Override // X.InterfaceC1425230n5C
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1425230n5C
    public final void LJLJJLL(int i, C1437760nPP c1437760nPP) {
    }

    @Override // X.InterfaceC1425230n5C
    public final void LIZIZ(final Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        List<String> list = LiveEffectContext.LJII;
        sticker.setDownloaded(C1435400nLb.LIZ(this.a.a).LIZIZ().getLiveComposerPresenter().H4(this.b));
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
            final LiveSoundEffectHelper liveSoundEffectHelper = this.a;
            Intrinsics.checkNotNull(schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0nPC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    liveSoundEffectHelper.LIZLLL(sticker, true);
                }
            }));
            return;
        }
        this.a.LIZLLL(sticker, true);
    }

    public C1437620nPB(LiveSoundEffectHelper liveSoundEffectHelper, Sticker sticker) {
        this.a = liveSoundEffectHelper;
        this.b = sticker;
    }
}
