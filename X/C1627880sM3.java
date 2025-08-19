package X;

import android.animation.Animator;
import android.view.View;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconTemplate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sM3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627880sM3 extends AbstractC2271081Do7<IECExternalIconTemplate, InterfaceC2078907yS> {
    public static final C1627880sM3 LIZIZ = new C1627880sM3();

    @Override // X.AbstractC2271081Do7
    public final InterfaceC2078907yS LIZJ(IECExternalIconTemplate iECExternalIconTemplate) {
        final IECExternalIconTemplate source = iECExternalIconTemplate;
        Intrinsics.checkNotNullParameter(source, "source");
        return new InterfaceC2078907yS(source) { // from class: X.0sM6
            public final IECExternalIconTemplate a;
            public final View b;

            @Override // X.InterfaceC2078907yS
            public final View getView() {
                return this.b;
            }

            @Override // X.InterfaceC2078907yS
            public final Animator getEntryAnimation(long j) {
                return this.a.getEntryAnimation(j);
            }

            {
                Intrinsics.checkNotNullParameter(source, "realTemplate");
                this.a = source;
                this.b = source.getView();
            }
        };
    }
}
