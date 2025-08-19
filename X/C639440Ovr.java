package X;

import android.view.MotionEvent;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.livesdkapi.focus.IFocusContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ovr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639440Ovr extends PreviewDataContext implements IFocusContext {
    public InterfaceC639430Ovq e;
    public boolean f = true;

    @Override // com.bytedance.android.livesdkapi.focus.IFocusContext
    public final boolean isFocusWidgetShow() {
        InterfaceC639430Ovq interfaceC639430Ovq = this.e;
        if (interfaceC639430Ovq != null) {
            return interfaceC639430Ovq.n1();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.focus.IFocusContext
    public final void setEnable(boolean z) {
        this.f = z;
    }

    @Override // com.bytedance.android.livesdkapi.focus.IFocusContext
    public final void SM(InterfaceC639430Ovq focusWidget) {
        Intrinsics.checkNotNullParameter(focusWidget, "focusWidget");
        this.e = focusWidget;
    }

    @Override // com.bytedance.android.livesdkapi.focus.IFocusContext
    public final boolean fe(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC639430Ovq interfaceC639430Ovq = this.e;
        if (interfaceC639430Ovq != null && this.f && interfaceC639430Ovq.G3(event)) {
            InterfaceC639430Ovq interfaceC639430Ovq2 = this.e;
            if (interfaceC639430Ovq2 != null) {
                interfaceC639430Ovq2.fe(event);
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.focus.IFocusContext
    public final boolean onScroll(MotionEvent e1, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e1, "e1");
        Intrinsics.checkNotNullParameter(e2, "e2");
        InterfaceC639430Ovq interfaceC639430Ovq = this.e;
        if (interfaceC639430Ovq != null && this.f && interfaceC639430Ovq.n1()) {
            InterfaceC639430Ovq interfaceC639430Ovq2 = this.e;
            if (interfaceC639430Ovq2 != null) {
                interfaceC639430Ovq2.ta(e1, e2, f2);
            }
            return true;
        }
        return false;
    }
}
