package androidx.compose.ui.layout;

import X.AbstractC389240F7v;
import X.C0F3U;
import X.C0F43;
import X.C0FK7;
import X.C388190F3u;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function3;

/* loaded from: classes54.dex */
public final class LayoutElement extends AbstractC389240F7v<C388190F3u> {
    public final Function3<InterfaceC387420F0v, C0F3U, C0F43, InterfaceC387300F0j> LIZIZ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new C388190F3u(this.LIZIZ);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LayoutElement:%s", this.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LayoutElement(Function3<? super InterfaceC387420F0v, ? super C0F3U, ? super C0F43, ? extends InterfaceC387300F0j> function3) {
        this.LIZIZ = function3;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        ((C388190F3u) c0fk7).n = this.LIZIZ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LayoutElement)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((LayoutElement) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
