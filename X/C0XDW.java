package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0XDW, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0XDW implements ByteXGenericLifecycleObserver {
    public C0XDX a;
    public View b;
    public C0XDY c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        Iterator it = ((ArrayList) KeyboardUtils.LIZ).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next == this) {
                ((ArrayList) KeyboardUtils.LIZ).remove(next);
                break;
            }
        }
        View view = this.b;
        if (view != null && view.getViewTreeObserver() != null && this.b.getViewTreeObserver().isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.getViewTreeObserver(), this.a);
        }
        this.b = null;
        this.a = null;
        this.c = null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0XDX] */
    public C0XDW(LifecycleOwner lifecycleOwner, View view, C0XDY c0xdy) {
        lifecycleOwner.getLifecycle().addObserver(this);
        this.c = c0xdy;
        this.a = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0XDX
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C0XDW c0xdw = this.a;
                if (c0xdw.b != null && c0xdw.c != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(c0xdw.b, new Rect());
                    if (r1.bottom < c0xdw.b.getHeight() * 0.75d) {
                        c0xdw.c.onShow();
                    } else {
                        c0xdw.c.onHide();
                    }
                }
            }
        };
        View rootView = view.getRootView();
        this.b = rootView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(rootView.getViewTreeObserver(), this.a);
    }
}
