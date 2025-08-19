package X;

import com.bytedance.android.livesdk.authorize.AuthorizeGuideViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0odd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1485020odd implements InterfaceC808780VhJ {
    public AuthorizeGuideViewModel LIZ;
    public Function0<Unit> LIZIZ;

    @Override // X.InterfaceC808780VhJ
    public void LIZ() {
        LIZJ();
    }

    @Override // X.InterfaceC808780VhJ
    public final void LIZIZ() {
        LIZJ();
    }

    public final void LIZJ() {
        Function0<Unit> function0 = this.LIZIZ;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("releaseCallbackTask");
            function0 = null;
        }
        function0.invoke();
    }

    public AbstractC1485020odd(AuthorizeGuideViewModel authorizeGuideViewModel) {
        this.LIZ = authorizeGuideViewModel;
    }
}
