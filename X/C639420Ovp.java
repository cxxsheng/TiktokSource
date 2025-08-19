package X;

import android.view.MotionEvent;
import com.bytedance.android.livesdk.focus.LiveFocusWidget;
import com.bytedance.android.livesdkapi.focus.IFocusContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ovp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639420Ovp extends C1627510sLS implements IFocusContext {
    public InterfaceC639430Ovq b;
    public boolean c = true;

    @Override // com.bytedance.android.livesdkapi.focus.IFocusContext
    public final boolean isFocusWidgetShow() {
        InterfaceC639430Ovq interfaceC639430Ovq = this.b;
        if (interfaceC639430Ovq != null) {
            return interfaceC639430Ovq.n1();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.focus.IFocusContext
    public final void setEnable(boolean z) {
        this.c = z;
    }

    @Override // com.bytedance.android.livesdkapi.focus.IFocusContext
    public final void SM(InterfaceC639430Ovq focusWidget) {
        Intrinsics.checkNotNullParameter(focusWidget, "focusWidget");
        this.b = focusWidget;
    }

    public final void Zk1(InterfaceC637670Ot0 interfaceC637670Ot0) {
        InterfaceC639430Ovq interfaceC639430Ovq = this.b;
        if (interfaceC639430Ovq instanceof LiveFocusWidget) {
            Intrinsics.checkNotNull(interfaceC639430Ovq, "null cannot be cast to non-null type com.bytedance.android.livesdk.focus.LiveFocusWidget");
            LiveFocusWidget liveFocusWidget = (LiveFocusWidget) interfaceC639430Ovq;
            liveFocusWidget.getClass();
            liveFocusWidget.Ig();
        }
    }

    @Override // com.bytedance.android.livesdkapi.focus.IFocusContext
    public final boolean fe(MotionEvent event) {
        InterfaceC639430Ovq interfaceC639430Ovq;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.b != null && this.c && C634240OnT.LIZ.getValue().booleanValue() && (interfaceC639430Ovq = this.b) != null && interfaceC639430Ovq.G3(event)) {
            InterfaceC639430Ovq interfaceC639430Ovq2 = this.b;
            if (interfaceC639430Ovq2 != null) {
                interfaceC639430Ovq2.fe(event);
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.focus.IFocusContext
    public final boolean onScroll(MotionEvent e1, MotionEvent e2, float f, float f2) {
        InterfaceC639430Ovq interfaceC639430Ovq;
        Intrinsics.checkNotNullParameter(e1, "e1");
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (this.b != null && this.c && C634240OnT.LIZ.getValue().booleanValue() && (interfaceC639430Ovq = this.b) != null && interfaceC639430Ovq.n1()) {
            InterfaceC639430Ovq interfaceC639430Ovq2 = this.b;
            if (interfaceC639430Ovq2 != null) {
                interfaceC639430Ovq2.ta(e1, e2, f2);
            }
            return true;
        }
        return false;
    }
}
