package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.game.health.GameHealthService;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.minigame.merge.miniapp.game.health.ui.delegate.AntiRealNameAuthDelegate;
import com.minigame.merge.miniapp.game.health.ui.dialog.AbsCloseBtnDialog;
import com.minigame.merge.miniapp.game.health.util.HealthUtil;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wmQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1797990wmQ {
    public final C1798070wmY LIZ = new C1798070wmY(this);
    public final C1797700wlx LIZIZ = new C1797700wlx(this);
    public final C1797860wmD LIZJ = new AbstractC1797810wm8(this) { // from class: X.0wmD
        {
            super(this);
        }
    };
    public final C1797930wmK LIZLLL = new AbstractC1797810wm8(this) { // from class: X.0wmK
        {
            super(this);
        }
    };
    public final C1798260wmr LJ = new C1798260wmr(this);
    public final C1797710wly LJFF = new C1797710wly(this);
    public final C1798290wmu LJI = new AbstractC1797810wm8(this) { // from class: X.0wmu
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(this);
            Intrinsics.checkNotNullParameter(this, "helper");
        }
    };
    public final AntiRealNameAuthDelegate LJII = new AntiRealNameAuthDelegate(this);
    public final C1798080wmZ LJIIIIZZ = new AbstractC1797810wm8(this) { // from class: X.0wmZ
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(this);
            Intrinsics.checkNotNullParameter(this, "helper");
        }
    };
    public long LJIIIZ;
    public final BdpAppContext LJIIJ;
    public final AntiAddictionMgr LJIIJJI;
    public final HealthUtil LJIIL;
    public WeakReference<? extends AbsDialog> LJIILIIL;

    public final void LIZIZ() {
        AbsDialog absDialog;
        AbsDialog absDialog2;
        WeakReference<? extends AbsDialog> weakReference = this.LJIILIIL;
        if (weakReference != null && (absDialog = weakReference.get()) != null) {
            WeakReference<? extends AbsDialog> weakReference2 = this.LJFF.LIZIZ;
            if (weakReference2 != null && (absDialog2 = weakReference2.get()) != null) {
                absDialog2.dismissAllowingStateLoss();
            }
            absDialog.dismissAllowingStateLoss();
        }
    }

    public final void LIZJ(AbsCloseBtnDialog absCloseBtnDialog) {
        if (absCloseBtnDialog == null) {
            return;
        }
        this.LJIILIIL = new WeakReference<>(absCloseBtnDialog);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0wmu] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0wmZ] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0wmD] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0wmK] */
    public C1797990wmQ(BdpAppContext bdpAppContext) {
        this.LJIIJ = bdpAppContext;
        this.LJIIL = (HealthUtil) bdpAppContext.getService(HealthUtil.class);
        this.LJIIJJI = (AntiAddictionMgr) bdpAppContext.getService(GameHealthService.class);
    }

    public final AbsCloseBtnDialog LIZLLL(FragmentActivity fragmentActivity, String str, CharSequence charSequence, String str2, byte b, InterfaceC1797940wmL interfaceC1797940wmL) {
        C1797700wlx c1797700wlx = this.LIZIZ;
        return c1797700wlx.LIZLLL(fragmentActivity, str, charSequence, str2, b, interfaceC1797940wmL, c1797700wlx.LIZJ().LIZ);
    }

    public final boolean LIZ(final AbsDialog absDialog, FragmentActivity fragmentActivity, C0JJ3 c0jj3, CharSequence charSequence, String str, byte b, InterfaceC1797940wmL interfaceC1797940wmL) {
        C1798260wmr c1798260wmr = this.LJ;
        c1798260wmr.getClass();
        if (c0jj3.LJFF) {
            String str2 = c0jj3.LJI;
            if (!TextUtils.isEmpty(str2)) {
                c1798260wmr.LIZ.LIZJ(c1798260wmr.LIZ.LIZLLL(fragmentActivity, str2, charSequence, str, b, interfaceC1797940wmL));
                BdpPool.postMain(220L, new Runnable() { // from class: X.0wmW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        absDialog.dismissAllowingStateLoss();
                    }
                });
                return true;
            }
            ((HealthUtil) c1798260wmr.LIZ.LJIIJ.getService(HealthUtil.class)).m("mp_anti_addiction_exception", -2, C0JJ4.LIZ(c0jj3).LIZ());
        }
        ((UserInfoManager) c1798260wmr.LIZ.LJIIJ.getService(UserInfoManager.class)).fetchHostClientUserInfo(new C1798140wmf(c1798260wmr, fragmentActivity, charSequence, str, b, interfaceC1797940wmL, absDialog));
        return false;
    }
}
