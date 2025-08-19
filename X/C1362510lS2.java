package X;

import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lS2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362510lS2 extends RecyclerView.ViewHolder implements InterfaceC1362530lS4 {
    public final View a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1362510lS2(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
    }

    @Override // X.InterfaceC1362530lS4
    public final void setConfig(C1362470lRy config) {
        InterfaceC1362530lS4 interfaceC1362530lS4;
        Intrinsics.checkNotNullParameter(config, "config");
        KeyEvent.Callback callback = this.a;
        if ((callback instanceof InterfaceC1362530lS4) && (interfaceC1362530lS4 = (InterfaceC1362530lS4) callback) != null) {
            interfaceC1362530lS4.setConfig(config);
        }
    }
}
