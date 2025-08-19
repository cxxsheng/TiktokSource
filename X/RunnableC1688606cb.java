package X;

import android.view.View;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.microom.enhance.NormalRoomMicListWidget;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.06cb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class RunnableC1688606cb implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NormalRoomMicListWidget a;

    public RunnableC1688606cb(NormalRoomMicListWidget normalRoomMicListWidget) {
        this.a = normalRoomMicListWidget;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.a.c;
        if (view != null) {
            LayoutParamExtensionsKt.LJIILL(view, 0);
        }
        View view2 = this.a.d;
        if (view2 != null) {
            view2.setBackgroundDrawable(null);
        }
    }
}
