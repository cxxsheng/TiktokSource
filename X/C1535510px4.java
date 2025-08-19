package X;

import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.container.ui.AnnieXFragment;
import com.bytedance.android.anniex.lite.container.AnnieXFlowPageContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0px4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1535510px4 extends AbstractC1535700pxN {
    public final C1535540px7 LIZ;
    public final InterfaceC1535690pxM LIZIZ;
    public C1535730pxQ LIZJ;
    public AnnieXFragment LIZLLL;

    @Override // X.AbstractC1535700pxN
    public final IContainer LIZ() {
        return this.LIZIZ;
    }

    public final AnnieXFragment LIZJ() {
        AnnieXFragment annieXFragment;
        if (this.LIZLLL == null) {
            AnnieXFragment annieXFragment2 = new AnnieXFragment(this.LIZ);
            this.LIZLLL = annieXFragment2;
            InterfaceC1535690pxM container = this.LIZIZ;
            Intrinsics.checkNotNullParameter(container, "container");
            annieXFragment2.e = container;
            container.LJI((InterfaceC1535520px5) annieXFragment2.j.getValue());
            C1535730pxQ c1535730pxQ = this.LIZJ;
            if (c1535730pxQ != null && (annieXFragment = this.LIZLLL) != null) {
                annieXFragment.f = c1535730pxQ;
            }
        }
        AnnieXFragment annieXFragment3 = this.LIZLLL;
        Intrinsics.checkNotNull(annieXFragment3, "null cannot be cast to non-null type com.bytedance.android.anniex.container.ui.AnnieXFragment");
        return annieXFragment3;
    }

    public C1535510px4(C1535540px7 builder) {
        InterfaceC1535690pxM c1535500px3;
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder;
        if (builder.LIZJ.getBoolean("bundle_annie_x_flow", false)) {
            c1535500px3 = new AnnieXFlowPageContainer(builder);
        } else {
            c1535500px3 = new C1535500px3(builder);
        }
        this.LIZIZ = c1535500px3;
        this.LIZJ = builder.LJIIJJI;
    }
}
