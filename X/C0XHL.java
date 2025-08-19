package X;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Button;
import android.widget.EditText;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0XHL, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XHL extends AccessibilityDelegateCompat {
    public boolean a;
    public final /* synthetic */ C0BBC b;

    public C0XHL(C0BBC c0bbc) {
        this.b = c0bbc;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final boolean dispatchPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, "event");
        return super.dispatchPopulateAccessibilityEvent(host, event);
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        info.setContentDescription(C1621630sBy.LJJIII(R.string.__res_0x7f11aeb8));
        info.setClassName(Button.class.getName());
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, "event");
        super.onPopulateAccessibilityEvent(host, event);
        if (event.getEventType() == 32768) {
            if (this.a) {
                this.a = false;
                return;
            }
            final C0BBC c0bbc = this.b;
            ViewCompat.isAttachedToWindow(host);
            TimonTransmit.android_view_View_postDelayed(host, new Runnable() { // from class: X.0BBd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a = true;
                    EditText editText = c0bbc.f;
                    if (editText != null) {
                        editText.sendAccessibilityEvent(8);
                    }
                }
            }, 10L);
        }
    }
}
