package X;

import Y.AObjectS525S0100000_48;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.BdpTransferActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1CwW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class RunnableC2250811CwW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ C2250801CwV b;

    @Override // java.lang.Runnable
    public final void run() {
        BdpTransferActivity bdpTransferActivity = this.b.a;
        BdpTransferActivity bdpTransferActivity2 = this.b.a;
        bdpTransferActivity.d = new C496700JTd(bdpTransferActivity2, bdpTransferActivity2.getIntent().getStringExtra("appName"), this.b.a.getIntent().getStringExtra("appIcon"));
        this.b.a.d.setOnClickListener(new AObjectS525S0100000_48(this, 3));
        BdpTransferActivity bdpTransferActivity3 = this.b.a;
        bdpTransferActivity3.e.addView(bdpTransferActivity3.d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this.b.a, this.a);
    }

    public RunnableC2250811CwW(C2250801CwV c2250801CwV, int i) {
        this.b = c2250801CwV;
        this.a = i;
    }
}
