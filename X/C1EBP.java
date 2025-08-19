package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.v2.behavior.BottomSheetBehaviorV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1EBP, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EBP implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ BottomSheetBehaviorV2 c;

    @Override // java.lang.Runnable
    public final void run() {
        ViewDragHelper viewDragHelper = this.c.q;
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            ViewCompat.postOnAnimation(this.a, this);
        } else {
            this.c.setStateInternal(this.b);
        }
    }

    public C1EBP(BottomSheetBehaviorV2 bottomSheetBehaviorV2, View view, int i) {
        this.c = bottomSheetBehaviorV2;
        this.a = view;
        this.b = i;
    }
}
