package X;

import Y.ACListenerS48S0100000_11;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0J4X, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J4X {
    public final FrameLayout LIZ;
    public final View LIZIZ;
    public View LIZJ;
    public TextView LIZLLL;
    public ImageView LJ;
    public final BdpAppContext LJFF;
    public final RunnableC490220J4f LJI = new Runnable() { // from class: X.0J4f
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (((MGDataManager) this.a.LJFF.getService(MGDataManager.class)).removeGuide()) {
                ((MoreGameManager) this.a.LJFF.getService(MoreGameManager.class)).refreshBoxGuide(false);
            }
        }
    };
    public final ACListenerS48S0100000_11 LJII = new ACListenerS48S0100000_11(this, 34);
    public final ACListenerS48S0100000_11 LJIIIIZZ = new ACListenerS48S0100000_11(this, 35);

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0J4f] */
    public C0J4X(BdpAppContext bdpAppContext, FrameLayout frameLayout, View view) {
        this.LIZ = frameLayout;
        this.LIZIZ = view;
        this.LJFF = bdpAppContext;
    }
}
