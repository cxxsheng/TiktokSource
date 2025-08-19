package X;

import android.animation.Animator;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GamePlatformGiftCombView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0sbv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1637720sbv implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ GamePlatformGiftCombView a;

    public RunnableC1637720sbv(GamePlatformGiftCombView gamePlatformGiftCombView) {
        this.a = gamePlatformGiftCombView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GamePlatformGiftCombView gamePlatformGiftCombView = this.a;
        gamePlatformGiftCombView.c = gamePlatformGiftCombView.k.LIZJ(gamePlatformGiftCombView, gamePlatformGiftCombView.p);
        Animator animator = this.a.c;
        if (animator != null) {
            animator.start();
        }
        InterfaceC1637740sbx interfaceC1637740sbx = this.a.l;
        if (interfaceC1637740sbx != null) {
            interfaceC1637740sbx.LIZIZ();
        }
    }
}
