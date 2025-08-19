package X;

import Y.ACListenerS40S0100000_2;
import com.GlobalProxyLancet;
import com.minigame.merge.miniapp.component.game.GameButton;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.04kY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class RunnableC1228304kY implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ GameButton b;

    @Override // java.lang.Runnable
    public final void run() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b.LIZ, new ACListenerS40S0100000_2(this, 4652));
    }

    public RunnableC1228304kY(GameButton gameButton, Runnable runnable) {
        this.b = gameButton;
        this.a = runnable;
    }
}
