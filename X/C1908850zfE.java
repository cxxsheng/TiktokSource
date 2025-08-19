package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS868S0100000_37;

/* renamed from: X.0zfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908850zfE implements InterfaceC944803fv {
    public final Map<String, InterfaceC10706040n> LIZ = new LinkedHashMap();

    @Override // X.InterfaceC944803fv
    public final Map<String, InterfaceC10706040n> LIZ() {
        return this.LIZ;
    }

    public C1908850zfE(int i) {
        C1906230zb0.LIZ("DitoSpiViewProvider", new ALambdaS868S0100000_37(this, 110));
    }

    @Override // X.InterfaceC944803fv
    public final BaseDitoModel<?> LIZIZ(DitoViewModel ditoViewModel, C1910320zhb c1910320zhb) {
        return C1908950zfO.LIZ(ditoViewModel, c1910320zhb, this);
    }

    @Override // X.InterfaceC944803fv
    public final BaseDitoView<?> LIZJ(Context context, C1910320zhb c1910320zhb, DitoViewModel ditoViewModel, BaseDitoModel<?> baseDitoModel) {
        return C1908950zfO.LIZIZ(this, context, c1910320zhb, ditoViewModel, baseDitoModel);
    }
}
