package X;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19805912Uk extends View.AccessibilityDelegate {
    public final View.AccessibilityDelegate LIZ;
    public final List<InterfaceC19806112Um> LIZIZ = new ArrayList();
    public boolean LIZJ;

    public C19805912Uk(View.AccessibilityDelegate accessibilityDelegate) {
        this.LIZ = accessibilityDelegate;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEvent(View view, int i) {
        Iterator<InterfaceC19806112Um> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onEvent(i, 0);
        }
        this.LIZJ = true;
        View.AccessibilityDelegate accessibilityDelegate = this.LIZ;
        if (accessibilityDelegate != null) {
            accessibilityDelegate.sendAccessibilityEvent(view, i);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        super.sendAccessibilityEvent(view, i);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.LIZJ) {
            Iterator<InterfaceC19806112Um> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().onEvent(event.getEventType(), event.getContentChangeTypes());
            }
        }
        this.LIZJ = false;
        View.AccessibilityDelegate accessibilityDelegate = this.LIZ;
        if (accessibilityDelegate != null) {
            accessibilityDelegate.sendAccessibilityEventUnchecked(view, event);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        super.sendAccessibilityEventUnchecked(view, event);
    }
}
