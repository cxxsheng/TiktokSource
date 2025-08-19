package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.04IT, reason: invalid class name */
/* loaded from: classes23.dex */
public class C04IT extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ C1115304Hs d;

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C1120104Jo c1120104Jo;
        this.d.LIZIZ();
        C1115304Hs c1115304Hs = this.d;
        if (c1115304Hs.c.LJIIIZ != null) {
            RoomSession roomSession = c1115304Hs.a.LIZLLL;
            if (roomSession != null && roomSession.LJJLI && (c1120104Jo = c1115304Hs.b.LJFF) != null && !c1120104Jo.LIZIZ) {
                c1120104Jo.LIZIZ(true);
                C1115304Hs c1115304Hs2 = this.d;
                c1115304Hs2.getClass();
                EventBus.getDefault().post(new C1127604Ml(c1115304Hs2.a.LIZLLL.LJIIL));
            }
            Activity activity = this.d.c.LJIIIZ;
            boolean z = this.a;
            final int i = this.b;
            final String str = this.c;
            C1228960hyd.LIZ(activity, z, new InterfaceC1126704Mc() { // from class: X.04KL
                @Override // X.InterfaceC1126704Mc
                public final void LIZ(boolean z2) {
                    C04IT c04it = this.LIZ;
                    c04it.d.LJ(i, str);
                }
            });
            return;
        }
        c1115304Hs.LJ(this.b, this.c);
    }

    public C04IT(int i, C1115304Hs c1115304Hs, String str, boolean z) {
        this.d = c1115304Hs;
        this.a = z;
        this.b = i;
        this.c = str;
    }
}
