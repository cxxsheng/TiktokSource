package X;

import android.text.Spanned;
import android.text.method.MovementMethod;
import android.widget.TextView;
import io.noties.markwon.AbstractMarkwonPlugin;

/* renamed from: X.1EsU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299271EsU extends AbstractMarkwonPlugin {
    public final MovementMethod LIZ;

    public C2299271EsU(C2297661Ept c2297661Ept) {
        this.LIZ = c2297661Ept;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configure(InterfaceC2221811Bqq interfaceC2221811Bqq) {
        ((C2299211EsO) ((C2221791Bqo) interfaceC2221811Bqq).LIZJ(C2299211EsO.class)).LIZIZ = true;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void beforeSetText(TextView textView, Spanned spanned) {
        MovementMethod movementMethod = textView.getMovementMethod();
        MovementMethod movementMethod2 = this.LIZ;
        if (movementMethod != movementMethod2) {
            textView.setMovementMethod(movementMethod2);
        }
    }
}
