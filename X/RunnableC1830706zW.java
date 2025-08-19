package X;

import android.view.View;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.thumbprogress.ThumbProcessViewHolder;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.06zW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class RunnableC1830706zW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ThumbProcessViewHolder a;
    public final /* synthetic */ boolean b;

    public RunnableC1830706zW(ThumbProcessViewHolder thumbProcessViewHolder, boolean z) {
        this.a = thumbProcessViewHolder;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = (View) this.a.LJII.getValue();
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view, !this.b);
        }
        View view2 = (View) this.a.LJIIIZ.getValue();
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view2, this.b);
        }
        View view3 = (View) this.a.LJIIJ.getValue();
        if (view3 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view3, this.b);
        }
    }
}
