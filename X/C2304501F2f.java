package X;

import com.bytedance.android.bst.impl.pipeline.Pipeline;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* renamed from: X.1F2f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304501F2f extends C1F2X {
    public final /* synthetic */ C2304511F2g LIZ;

    @Override // X.C1F2X
    public final void LIZ() {
        final Pipeline pipeline = this.LIZ.LIZJ;
        final ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(this, 26);
        if (pipeline.LJIJJ) {
            aLambdaS881S0100000_50.invoke();
        } else {
            pipeline.LIZ(new C1F2X() { // from class: X.1F2e
                @Override // X.C1F2X
                public final void LJII() {
                    aLambdaS881S0100000_50.invoke();
                    pipeline.LJJIIJ.LIZ.remove(this);
                }
            });
        }
    }

    public C2304501F2f(C2304511F2g c2304511F2g) {
        this.LIZ = c2304511F2g;
    }
}
