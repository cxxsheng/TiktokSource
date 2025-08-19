package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.bytedance.oscar.channel.CmdManager;
import com.bytedance.oscar.logger.LLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0XeQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC857950XeQ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Ref.ObjectRef a;
    public final /* synthetic */ View b;

    public RunnableC857950XeQ(View view, Ref.ObjectRef objectRef) {
        this.a = objectRef;
        this.b = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ViewTreeObserver viewTreeObserver;
        View view = (View) this.a.element;
        if (view != null) {
            CmdManager.LJJI.getClass();
            CmdManager.LJJ(view);
            return;
        }
        View view2 = this.b;
        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalFocusChangeListener(new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: X.0XeW
                @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
                public final void onGlobalFocusChanged(View view3, View view4) {
                    if (view4 != null) {
                        CmdManager.LJJI.getClass();
                        CmdManager.LJJ(view4);
                    }
                    ViewTreeObserver viewTreeObserver2 = this.a.b.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        viewTreeObserver2.removeOnGlobalFocusChangeListener(this);
                    }
                }
            });
        }
        LLog.LIZIZ("CmdManager", "wait until onGlobalFocusChanged callback", new Object[0]);
    }
}
