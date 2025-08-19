package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wmf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1798140wmf implements InterfaceC487070Iwg {
    public final /* synthetic */ FragmentActivity LIZ;
    public final /* synthetic */ CharSequence LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ byte LIZLLL;
    public final /* synthetic */ InterfaceC1797940wmL LJ;
    public final /* synthetic */ AbsDialog LJFF;
    public final /* synthetic */ C1798260wmr LJI;

    @Override // X.InterfaceC487070Iwg
    public final void onFetched(C0JJ3 c0jj3) {
        String str = c0jj3.LJI;
        if (c0jj3.LJFF && !TextUtils.isEmpty(str)) {
            this.LJI.LIZ.LIZJ(this.LJI.LIZ.LIZLLL(this.LIZ, str, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ));
            BdpPool.postMain(220L, new Runnable() { // from class: X.0wmo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJFF.dismissAllowingStateLoss();
                }
            });
            return;
        }
        final C1798260wmr c1798260wmr = this.LJI;
        AbsDialog absDialog = this.LJFF;
        final FragmentActivity fragmentActivity = this.LIZ;
        byte b = this.LIZLLL;
        InterfaceC1797940wmL interfaceC1797940wmL = this.LJ;
        c1798260wmr.getClass();
        c1798260wmr.LIZIZ = new C1798170wmi(c1798260wmr, absDialog, b, interfaceC1797940wmL, c0jj3);
        C0J9U.LIZIZ(new Runnable() { // from class: X.0wmk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((UserInfoManager) c1798260wmr.LIZ.LJIIJ.getService(UserInfoManager.class)).requestLoginHostClient(fragmentActivity, c1798260wmr.LIZIZ, null, false, null);
            }
        });
    }

    public C1798140wmf(C1798260wmr c1798260wmr, FragmentActivity fragmentActivity, CharSequence charSequence, String str, byte b, InterfaceC1797940wmL interfaceC1797940wmL, AbsDialog absDialog) {
        this.LJI = c1798260wmr;
        this.LIZ = fragmentActivity;
        this.LIZIZ = charSequence;
        this.LIZJ = str;
        this.LIZLLL = b;
        this.LJ = interfaceC1797940wmL;
        this.LJFF = absDialog;
    }
}
