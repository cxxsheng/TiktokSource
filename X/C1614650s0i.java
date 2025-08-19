package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0s0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614650s0i extends AccessibilityDelegateCompat {
    public final View a;
    public final AtomicReference<View> b;
    public boolean c;
    public final RunnableC1614660s0j d;

    public final void LIZ() {
        View view = this.b.get();
        View viewLJII = LiveAccessibilityHelper.LJII(this.a);
        if (!Intrinsics.areEqual(view, viewLJII)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("a11y focus change from ");
            sb.append(view);
            sb.append(" to ");
            sb.append(viewLJII);
            ALogger.i("A11yFocusTracer", StringBuilderCache.release(sb));
            this.b.set(viewLJII);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("a11y focus is still ");
        sb2.append(view);
        ALogger.i("A11yFocusTracer", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0s0j] */
    public C1614650s0i(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.a = root;
        this.b = new AtomicReference<>();
        this.d = new Runnable() { // from class: X.0s0j
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1614650s0i c1614650s0i = this.a;
                if (c1614650s0i.c) {
                    c1614650s0i.LIZ();
                    this.a.c = false;
                }
            }
        };
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getEventType() == 32768) {
            if (!this.c) {
                this.c = true;
                TimonTransmit.android_view_View_post(this.a, this.d);
            } else {
                LIZ();
            }
        }
        return super.onRequestSendAccessibilityEvent(host, child, event);
    }
}
