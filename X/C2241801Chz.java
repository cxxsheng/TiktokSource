package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.floater.panel.StandardFloaterPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Chz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241801Chz implements C15KP, C15EJ {
    public final InterfaceC2241791Chy LIZ;
    public final /* synthetic */ InterfaceC2241791Chy LIZIZ;

    @Override // X.C15EJ
    public final Object LIZ() {
        return this.LIZ;
    }

    @Override // X.C15KP
    public final ViewGroup getContainer() {
        return this.LIZIZ.getContainer();
    }

    public C2241801Chz(InterfaceC2241791Chy interfaceC2241791Chy) {
        this.LIZIZ = interfaceC2241791Chy;
        this.LIZ = interfaceC2241791Chy;
    }

    @Override // X.C15KP
    public final void LJIILIIL(StandardFloaterPanel view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZIZ.LIZ(new C2241811Ci0(view));
    }

    @Override // X.C15KP
    public final boolean LJIILLIIL(InterfaceC2241821Ci1 view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.LIZIZ.LIZIZ(new C2241811Ci0(view));
    }
}
