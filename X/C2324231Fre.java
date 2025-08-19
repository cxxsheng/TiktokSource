package X;

import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.ABUtils;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fre, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324231Fre implements InterfaceC2324001FrH {
    public final InterfaceC2325401FtX LIZ;
    public final Set<AnnieXLynxView> LIZIZ;

    @Override // X.InterfaceC2324001FrH
    public final String LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC2324001FrH
    public final void LIZJ() {
        if (this.LIZ.LJIIL()) {
            this.LIZ.LIZJ(ABUtils.LIZ(), true);
        }
    }

    @Override // X.InterfaceC2324001FrH
    public final void LIZIZ(AnnieXLynxView lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        this.LIZIZ.add(lynxView);
    }

    public C2324231Fre(C2324421Frx listOperator) {
        Intrinsics.checkNotNullParameter(listOperator, "listOperator");
        this.LIZ = listOperator;
        this.LIZIZ = new LinkedHashSet();
    }
}
