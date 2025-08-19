package X;

import com.relax.relaxframework.RxModifierType;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ah0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948950ah0 implements InterfaceC949140ahJ {
    public Function0<? extends ArrayList<InterfaceC949680aiB>> LIZ;

    @Override // X.InterfaceC949680aiB
    public final RxModifierType type() {
        return RxModifierType.Computed;
    }

    @Override // X.InterfaceC949140ahJ
    public final ArrayList<InterfaceC949680aiB> get() {
        Function0<? extends ArrayList<InterfaceC949680aiB>> function0 = this.LIZ;
        if (function0 != null) {
            Intrinsics.checkNotNull(function0);
            return function0.invoke();
        }
        return null;
    }
}
