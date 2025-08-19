package X;

import android.content.Context;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS868S0100000_37;

/* renamed from: X.0zfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908830zfC implements InterfaceC1908820zfB {
    public final Map<String, InterfaceC1906290zb6> LIZ = new LinkedHashMap();

    @Override // X.InterfaceC1908820zfB
    public final Map<String, InterfaceC1906290zb6> LIZ() {
        return this.LIZ;
    }

    public C1908830zfC(int i) {
        C1906240zb1.LIZ("DitoSpiViewProvider", new ALambdaS868S0100000_37(this, 183));
    }

    @Override // X.InterfaceC1908820zfB
    public final BaseDitoModel<?> LIZJ(DitoViewModel ditoViewModel, C1910330zhc c1910330zhc) {
        return C1908930zfM.LIZ(ditoViewModel, c1910330zhc, this);
    }

    @Override // X.InterfaceC1908820zfB
    public final BaseDitoView<?> LIZIZ(Context context, C1910330zhc c1910330zhc, DitoViewModel ditoViewModel, BaseDitoModel<?> baseDitoModel) {
        return C1908930zfM.LIZIZ(this, context, c1910330zhc, ditoViewModel, baseDitoModel);
    }
}
