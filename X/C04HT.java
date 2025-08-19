package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.04HT, reason: invalid class name */
/* loaded from: classes23.dex */
public class C04HT extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ LivePlayFragment d;

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C1120104Jo c1120104Jo;
        this.d.postSmoothLeavePreContext();
        if (this.d.getActivity() != null) {
            LivePlayFragment livePlayFragment = this.d;
            RoomSession roomSession = livePlayFragment.roomSession;
            if (roomSession != null && roomSession.LJJLI && (c1120104Jo = livePlayFragment.doubleRender) != null && !c1120104Jo.LIZIZ) {
                c1120104Jo.LIZIZ(true);
                this.d.postDoubleSurfaceRenderSmoothLeaveEvent();
            }
            FragmentActivity activity = this.d.getActivity();
            boolean z = this.a;
            final int i = this.b;
            final String str = this.c;
            C1228960hyd.LIZ(activity, z, new InterfaceC1126704Mc() { // from class: X.04KK
                @Override // X.InterfaceC1126704Mc
                public final void LIZ(boolean z2) {
                    C04HT c04ht = this.LIZ;
                    c04ht.d.smoothLeaveAnimateEnd(i, str);
                }
            });
            return;
        }
        this.d.smoothLeaveAnimateEnd(this.b, this.c);
    }

    public C04HT(int i, LivePlayFragment livePlayFragment, String str, boolean z) {
        this.d = livePlayFragment;
        this.a = z;
        this.b = i;
        this.c = str;
    }
}
