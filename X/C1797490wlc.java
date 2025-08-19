package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput.VerifyInputDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wlc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1797490wlc extends C1797280wlH {
    public final /* synthetic */ VerifyInputDialog a;
    public final /* synthetic */ FragmentActivity b;
    public final /* synthetic */ String c;

    @Override // X.C1797280wlH, X.InterfaceC1797330wlM
    public final void onHide() {
        this.a.fadeOut();
    }

    @Override // X.C1797280wlH
    public final void onDialogShow(boolean z) {
        if (z) {
            this.a.show(this.b);
            if ("after_auth".equals(this.c)) {
                BdpPool.postMain(100L, new Runnable() { // from class: X.0wld
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.a.showToast(C496360JRv.LJIJJLI(R.string.__res_0x7f1157fd).toString());
                    }
                });
                return;
            }
            return;
        }
        this.a.fadeIn();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1797490wlc(VerifyInputDialog verifyInputDialog, FragmentActivity fragmentActivity, VerifyInputDialog verifyInputDialog2, FragmentActivity fragmentActivity2, String str) {
        int i = C0JJS.LJ;
        this.a = verifyInputDialog2;
        this.b = fragmentActivity2;
        this.c = str;
        super(verifyInputDialog, fragmentActivity, i);
    }
}
