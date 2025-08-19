package X;

import com.relax.relaxframework.ElementAttribute;
import com.relax.relaxframework.RelaxInstance;
import com.relax.relaxframework.RxAttributedElementImpl;
import com.relax.relaxframework.RxElementTagName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0agY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948670agY extends RxAttributedElementImpl {
    public String LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C948670agY() {
        RxElementTagName rxElementTagName = RxElementTagName.RawText;
        RelaxInstance.Companion.getClass();
        super(rxElementTagName, RelaxInstance.currentInstance.getRendererFunction().LJJIIJZLJL());
        this.LIZLLL = "";
    }

    public final void LJIL(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!Intrinsics.areEqual(content, this.LIZLLL)) {
            long j = this.LIZ;
            int value = ElementAttribute.Text.getValue();
            RelaxInstance.Companion.getClass();
            RelaxInstance.currentInstance.getRendererFunction().LJJJJZI(value, j, content);
            this.LIZLLL = content;
        }
    }
}
